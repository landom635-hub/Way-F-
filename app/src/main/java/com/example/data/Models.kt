package com.example.data

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color

enum class ScenarioKit(val label: String, val shortLabel: String, val description: String) {
    VALE_DOS_BLOCOS(
        label = "Vale dos Blocos",
        shortLabel = "Vale",
        description = "Blocos de madeira arredondados, colinas de feltro pastel, luz matinal dourada e arco-íris de espuma."
    ),
    BOSQUINHO_MAGICO(
        label = "Bosquinho Mágico",
        shortLabel = "Bosquinho",
        description = "Árvores de feltro fofo, pomar de pano, ponte de madeira e lagoa das pedras coloridas."
    ),
    CASINHA_QUARTO(
        label = "Casinha / Quarto",
        shortLabel = "Casinha",
        description = "Casinha de espuma, quarto dos blocos, praça das almofadas e jardim das estrelas à noite."
    )
}

enum class TargetAiTool(
    val displayName: String,
    val shortName: String,
    val durationHint: String
) {
    GOOGLE_FLOW("Google Flow · Veo 3.1 Lite", "Veo 3.1 (8s)", "Até 8 s · 720p · áudio nativo"),
    SEEDANCE("Dreamina · Seedance 2.0", "Seedance (12–15s)", "12–15 s · dança e ritmo"),
    PIKA("Pika AI", "Pika AI", "Curto · 3D estilizado & lip-sync"),
    RUNWAY("Runway Gen-3", "Runway Gen-3", "Image-to-video · câmera fina"),
    LTX("LTX Studio", "LTX Studio", "Storyboard e linha do tempo")
}

enum class AspectRatioOption(val label: String, val code: String) {
    LANDSCAPE("16:9 YouTube", "16:9"),
    PORTRAIT("9:16 Shorts", "9:16")
}

data class CharacterProfile(
    val id: String,
    val name: String,
    val species: String,
    val role: String,
    val summary: String,
    val accessoryLock: String,
    val movementStyle: String,
    val hexPalette: List<String>,
    val accentColor: Color,
    val containerColor: Color,
    @DrawableRes val imageRes: Int,
    val modelSheetPrompt: String
)

data class ClipPlan(
    val episodeNumber: Int,
    val clipNumber: Int,
    val durationSeconds: Int,
    val flowDurationSeconds: Int,
    val narrativeRole: String,
    val visualHook: String,
    val cameraDirection: String,
    val actionSummary: String,
    val beatTimeline: List<String>,
    val seedancePrompt: String,
    val googleFlowPrompt: String
) {
    val clipKey: String get() = "ep${episodeNumber}_c${clipNumber}"
}

data class Episode(
    val number: Int,
    val title: String,
    val centralLearning: String,
    val protagonist: String,
    val settingName: String,
    val scenarioKit: ScenarioKit,
    val musicalHook: String,
    val bpm: Int,
    val accentColor: Color,
    val containerColor: Color,
    val clips: List<ClipPlan>
)

data class AiToolGuide(
    val id: String,
    val name: String,
    val freeQuota: String,
    val strength: String,
    val limitation: String,
    val badge: String,
    val renewsCredits: Boolean,
    val noWatermark: Boolean,
    val isReal3dPipeline: Boolean,
    val accentColor: Color
)

data class PaletteSwatch(
    val name: String,
    val hex: String,
    val color: Color,
    val usage: String
)

data class PreProdCheck(
    val id: String,
    val title: String,
    val subtitle: String,
    val isDefaultDone: Boolean = false
)

data class SavedPromptItem(
    val id: Long,
    val title: String,
    val toolLabel: String,
    val aspectRatio: String,
    val content: String,
    val createdAt: Long
)

data class PipelineStep(
    val stepNumber: Int,
    val toolName: String,
    val quota: String,
    val description: String,
    val tip: String
)
