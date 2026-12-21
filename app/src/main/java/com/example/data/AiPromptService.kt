package com.example.data

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout

private const val TAG = "AiPromptService"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

private const val STUDIO_SYSTEM_INSTRUCTION = """
Você é o diretor criativo e assistente de produção do canal infantil "Mundo dos Pequeninos" (YouTube, 2–5 anos).
Direção de arte fixa:
- Estilo: Animação 3D infantil tátil (clay/felt e soft toy iluminado), bordas arredondadas, texturas de lã, madeira e silicone fosco, sem reflexos duros.
- Paleta: Azul-céu pastel, amarelo-sol, coral suave, verde-menta e violeta claro.
- Som e ritmo: BPM 105–118, percussão leve (xilofone, palmas, marimba), vocais infantis claros.
- Elenco fixo (nunca altere figurinos nem proporções):
  * Léo (coelho azul pequeno): orelhas longas, colete amarelo de feltro com botão de estrela em madeira.
  * Nina (raposa coral): expressiva, cachecol tricotado listrado em verde-menta e creme.
  * Tico (tartaruga verde): casco em mosaico de blocos de madeira fosca coloridos.
Responda em português claro, organizado e objetivo, mantendo o prompt final de geração de vídeo em inglês (pronto para copiar e colar na ferramenta alvo).
"""

class AiPromptService {

    private fun createModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            systemInstruction = content { text(STUDIO_SYSTEM_INSTRUCTION) },
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            }
        )

    private val primaryModel by lazy {
        // gemini-4-hydrogen requires ThinkingLevel.LOW or higher (MINIMAL throws HTTP 400).
        createModel(modelName = "gemini-4-hydrogen", level = ThinkingLevel.LOW)
    }

    private val fallbackModel by lazy {
        createModel(modelName = "gemini-3.5-flash-lite", level = ThinkingLevel.MINIMAL)
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primaryModel) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallbackModel) }
    }

    suspend fun streamAdaptedPrompt(
        sourceText: String,
        targetTool: TargetAiTool,
        aspectRatio: AspectRatioOption,
        includeNativeAudio: Boolean,
        noSubtitles: Boolean,
        includeModelSheetReminder: Boolean,
        onChunk: (String) -> Unit
    ): String = runWithFallback { model ->
        val prompt = buildString {
            appendLine("Adapte o clipe/ideia abaixo para gerar vídeo na ferramenta: ${targetTool.displayName} (${targetTool.durationHint}).")
            appendLine("Proporção desejada: ${aspectRatio.label} (${aspectRatio.code}).")
            appendLine("Áudio nativo e música: ${if (includeNativeAudio) "SIM, incluir direção de xilofone/marimba/palmas e fala curta em português no prompt" else "NÃO, focar apenas em visual e ritmo de movimento"}.")
            appendLine("Legendas/texto na tela: ${if (noSubtitles) "Sem legendas densas; apenas logo arredondado opcional no topo" else "Pode sugerir frase curta segura para crianças"}.")
            appendLine("Lembrete de model sheet 3 vistas: ${if (includeModelSheetReminder) "Incluir dica de consistência" else "Omitir lembrete"}.")
            appendLine()
            appendLine("Conteúdo base:")
            appendLine(sourceText)
            appendLine()
            appendLine("Estruture a resposta exatamente nestas seções curtas:")
            appendLine("1. Linha do Tempo (segundo a segundo)")
            appendLine("2. Prompt Pronto em Inglês (para copiar e colar)")
            appendLine("3. Direção Musical e Câmera")
            if (includeModelSheetReminder) {
                appendLine("4. Dica de Consistência (próximo encaixe)")
            }
        }
        val buffer = StringBuilder()
        model.generateContentStream(prompt).collect { chunk ->
            val delta = chunk.text
            if (!delta.isNullOrEmpty()) {
                buffer.append(delta)
                onChunk(buffer.toString())
            }
        }
        buffer.toString()
    }

    suspend fun streamNewEpisodePlan(
        themeIdea: String,
        protagonistChoice: String,
        scenarioKit: ScenarioKit,
        targetTool: TargetAiTool,
        onChunk: (String) -> Unit
    ): String = runWithFallback { model ->
        val prompt = buildString {
            appendLine("Crie um episódio educativo musical completo de 45–60 s (4 clipes) para a série \"Mundo dos Pequeninos\" (2–5 anos).")
            appendLine("Tema/ideia: $themeIdea")
            appendLine("Protagonista(s): $protagonistChoice")
            appendLine("Kit de cenário modular: ${scenarioKit.label} (${scenarioKit.description})")
            appendLine("Ferramenta principal: ${targetTool.displayName} (${targetTool.durationHint})")
            appendLine()
            appendLine("Inclua:")
            appendLine("- Título cativante do episódio e aprendizado central")
            appendLine("- Refrão / Gancho Musical (105–118 BPM, rimas fáceis para 2–5 anos)")
            appendLine("- Estrutura dos 4 clipes (Clipe 01 Abertura, Clipe 02 Lição/Repetição, Clipe 03 Interação física, Clipe 04 Fechamento em loop)")
            appendLine("- Prompt pronto em inglês para o Clipe 01 otimizado para ${targetTool.displayName}")
        }
        val buffer = StringBuilder()
        model.generateContentStream(prompt).collect { chunk ->
            val delta = chunk.text
            if (!delta.isNullOrEmpty()) {
                buffer.append(delta)
                onChunk(buffer.toString())
            }
        }
        buffer.toString()
    }
}
