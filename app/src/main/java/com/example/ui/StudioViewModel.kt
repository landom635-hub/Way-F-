package com.example.ui

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AiPromptService
import com.example.data.AspectRatioOption
import com.example.data.ClipPlan
import com.example.data.ClipProgressEntity
import com.example.data.Episode
import com.example.data.SavedPromptItem
import com.example.data.ScenarioKit
import com.example.data.SeedData
import com.example.data.StudioDatabase
import com.example.data.StudioRepository
import com.example.data.TargetAiTool
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private const val TAG = "StudioViewModel"

enum class StudioTab(val route: String) {
    HOME("home"),
    EPISODES("episodes"),
    AI_STUDIO("ai_studio"),
    TOOLS("tools")
}

enum class AiMode {
    ADAPT_PROMPT,
    CREATE_EPISODE
}

enum class ToolFilter {
    ALL,
    RENEWS_CREDITS,
    REAL_3D_PIPELINE
}

sealed interface AiUiState {
    data object Idle : AiUiState
    data object Loading : AiUiState
    data class Streaming(val text: String) : AiUiState
    data class Success(val text: String, val titleSuggestion: String) : AiUiState
    data class Error(val message: String) : AiUiState
}

data class AiFormState(
    val mode: AiMode = AiMode.ADAPT_PROMPT,
    val sourceText: String = SeedData.episodes.first().clips.first().seedancePrompt,
    val sourceTitle: String = "Ep. 01 · Clipe 01 (A Dança das Cores)",
    val themeIdea: String = "",
    val protagonistChoice: String = "Trio (Léo, Nina e Tico)",
    val scenarioKit: ScenarioKit = ScenarioKit.VALE_DOS_BLOCOS,
    val targetTool: TargetAiTool = TargetAiTool.GOOGLE_FLOW,
    val aspectRatio: AspectRatioOption = AspectRatioOption.LANDSCAPE,
    val includeNativeAudio: Boolean = true,
    val noSubtitles: Boolean = true,
    val includeModelSheetReminder: Boolean = true
)

class StudioViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = StudioRepository(
        StudioDatabase.getInstance(application).studioDao()
    )
    private val aiPromptService = AiPromptService()

    val characters = SeedData.characters
    val episodes = SeedData.episodes
    val officialPalette = SeedData.officialPalette
    val freeAiTools = SeedData.freeAiTools
    val blenderPipelineSteps = SeedData.blenderPipelineSteps
    val checklistItems = SeedData.preProductionChecklist

    val clipProgressMap: StateFlow<Map<String, ClipProgressEntity>> =
        repository.clipProgressMap.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyMap()
        )

    val savedPrompts: StateFlow<List<SavedPromptItem>> =
        repository.savedPrompts.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    val checklistMap: StateFlow<Map<String, Boolean>> =
        repository.checklistMap.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyMap()
        )

    private val _selectedTab = MutableStateFlow(StudioTab.HOME)
    val selectedTab: StateFlow<StudioTab> = _selectedTab.asStateFlow()

    private val _selectedEpisodeNumber = MutableStateFlow<Int?>(null)
    val selectedEpisodeNumber: StateFlow<Int?> = _selectedEpisodeNumber.asStateFlow()

    private val _selectedCharacterId = MutableStateFlow<String?>(null)
    val selectedCharacterId: StateFlow<String?> = _selectedCharacterId.asStateFlow()

    private val _selectedScenarioFilter = MutableStateFlow<ScenarioKit?>(null)
    val selectedScenarioFilter: StateFlow<ScenarioKit?> = _selectedScenarioFilter.asStateFlow()

    private val _selectedToolFilter = MutableStateFlow(ToolFilter.ALL)
    val selectedToolFilter: StateFlow<ToolFilter> = _selectedToolFilter.asStateFlow()

    private val _aiFormState = MutableStateFlow(AiFormState())
    val aiFormState: StateFlow<AiFormState> = _aiFormState.asStateFlow()

    private val _aiUiState = MutableStateFlow<AiUiState>(AiUiState.Idle)
    val aiUiState: StateFlow<AiUiState> = _aiUiState.asStateFlow()

    private val _snackbarEvents = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val snackbarEvents: SharedFlow<String> = _snackbarEvents.asSharedFlow()

    private var activeAiJob: Job? = null

    fun selectTab(tab: StudioTab) {
        _selectedTab.value = tab
        if (tab != StudioTab.EPISODES) {
            _selectedEpisodeNumber.value = null
        }
    }

    fun openEpisode(episodeNumber: Int) {
        _selectedTab.value = StudioTab.EPISODES
        _selectedEpisodeNumber.value = episodeNumber
    }

    fun closeEpisodeDetail() {
        _selectedEpisodeNumber.value = null
    }

    fun openCharacter(characterId: String) {
        _selectedCharacterId.value = characterId
    }

    fun closeCharacter() {
        _selectedCharacterId.value = null
    }

    fun setScenarioFilter(kit: ScenarioKit?) {
        _selectedScenarioFilter.value = kit
    }

    fun setToolFilter(filter: ToolFilter) {
        _selectedToolFilter.value = filter
    }

    fun toggleClipDone(clipKey: String, currentlyDone: Boolean) {
        viewModelScope.launch {
            repository.toggleClipDone(clipKey, currentlyDone)
            _snackbarEvents.tryEmit(
                if (!currentlyDone) "Clipe marcado como pronto!" else "Clipe reaberto."
            )
        }
    }

    fun saveClipNote(clipKey: String, note: String) {
        viewModelScope.launch {
            repository.saveClipNote(clipKey, note)
            _snackbarEvents.tryEmit("Anotação salva no clipe.")
        }
    }

    fun toggleChecklist(itemId: String, currentlyChecked: Boolean) {
        viewModelScope.launch {
            repository.toggleChecklist(itemId, currentlyChecked)
        }
    }

    fun updateAiMode(mode: AiMode) {
        _aiFormState.update { it.copy(mode = mode) }
    }

    fun updateSourceText(text: String) {
        _aiFormState.update { it.copy(sourceText = text) }
    }

    fun updateThemeIdea(text: String) {
        _aiFormState.update { it.copy(themeIdea = text) }
    }

    fun updateProtagonist(choice: String) {
        _aiFormState.update { it.copy(protagonistChoice = choice) }
    }

    fun updateScenarioKit(kit: ScenarioKit) {
        _aiFormState.update { it.copy(scenarioKit = kit) }
    }

    fun updateTargetTool(tool: TargetAiTool) {
        _aiFormState.update { it.copy(targetTool = tool) }
    }

    fun updateAspectRatio(ratio: AspectRatioOption) {
        _aiFormState.update { it.copy(aspectRatio = ratio) }
    }

    fun updateIncludeNativeAudio(enabled: Boolean) {
        _aiFormState.update { it.copy(includeNativeAudio = enabled) }
    }

    fun updateNoSubtitles(enabled: Boolean) {
        _aiFormState.update { it.copy(noSubtitles = enabled) }
    }

    fun updateIncludeModelSheetReminder(enabled: Boolean) {
        _aiFormState.update { it.copy(includeModelSheetReminder = enabled) }
    }

    fun openAiAdapterWithClip(episode: Episode, clip: ClipPlan) {
        val label = "Ep. ${episode.number.toString().padStart(2, '0')} · Clipe ${clip.clipNumber.toString().padStart(2, '0')} (${episode.title})"
        _aiFormState.update {
            it.copy(
                mode = AiMode.ADAPT_PROMPT,
                sourceTitle = label,
                sourceText = "${clip.actionSummary}\n\nRefrão: ${episode.musicalHook}\n\nPrompt base: ${clip.seedancePrompt}",
                scenarioKit = episode.scenarioKit,
                targetTool = TargetAiTool.GOOGLE_FLOW
            )
        }
        _selectedEpisodeNumber.value = null
        _selectedTab.value = StudioTab.AI_STUDIO
        _snackbarEvents.tryEmit("Clipe carregado no Estúdio IA!")
    }

    fun loadPresetClip(episodeNumber: Int, clipNumber: Int) {
        val episode = episodes.find { it.number == episodeNumber } ?: return
        val clip = episode.clips.find { it.clipNumber == clipNumber } ?: return
        _aiFormState.update {
            it.copy(
                mode = AiMode.ADAPT_PROMPT,
                sourceTitle = "Ep. ${episode.number.toString().padStart(2, '0')} · Clipe ${clip.clipNumber.toString().padStart(2, '0')} (${episode.title})",
                sourceText = clip.seedancePrompt
            )
        }
    }

    fun generateAiOutput() {
        val form = _aiFormState.value
        if (form.mode == AiMode.ADAPT_PROMPT && form.sourceText.isBlank()) {
            _aiUiState.value = AiUiState.Error("Digite ou carregue uma cena/prompt antes de adaptar.")
            return
        }
        if (form.mode == AiMode.CREATE_EPISODE && form.themeIdea.isBlank()) {
            _aiUiState.value = AiUiState.Error("Escreva um tema educativo para criar o episódio.")
            return
        }

        activeAiJob?.cancel()
        activeAiJob = viewModelScope.launch {
            _aiUiState.value = AiUiState.Loading
            try {
                val result = if (form.mode == AiMode.ADAPT_PROMPT) {
                    aiPromptService.streamAdaptedPrompt(
                        sourceText = form.sourceText,
                        targetTool = form.targetTool,
                        aspectRatio = form.aspectRatio,
                        includeNativeAudio = form.includeNativeAudio,
                        noSubtitles = form.noSubtitles,
                        includeModelSheetReminder = form.includeModelSheetReminder,
                        onChunk = { accumulated ->
                            _aiUiState.value = AiUiState.Streaming(accumulated)
                        }
                    )
                } else {
                    aiPromptService.streamNewEpisodePlan(
                        themeIdea = form.themeIdea,
                        protagonistChoice = form.protagonistChoice,
                        scenarioKit = form.scenarioKit,
                        targetTool = form.targetTool,
                        onChunk = { accumulated ->
                            _aiUiState.value = AiUiState.Streaming(accumulated)
                        }
                    )
                }

                if (result.isNotBlank()) {
                    val suggestion = if (form.mode == AiMode.ADAPT_PROMPT) {
                        "${form.sourceTitle} · ${form.targetTool.shortName}"
                    } else {
                        "Novo Ep.: ${form.themeIdea.take(36)}"
                    }
                    _aiUiState.value = AiUiState.Success(result, suggestion)
                } else {
                    _aiUiState.value = AiUiState.Error("A IA retornou uma resposta vazia. Tente novamente.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI generation timed out", e)
                _aiUiState.value = AiUiState.Error("A geração demorou demais. Verifique a conexão e tente novamente.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Firebase AI generation failed", e)
                _aiUiState.value = AiUiState.Error(
                    e.localizedMessage ?: "Não foi possível gerar com a IA agora. Tente novamente."
                )
            }
        }
    }

    fun saveGeneratedPrompt(title: String, content: String) {
        val form = _aiFormState.value
        viewModelScope.launch {
            repository.savePrompt(
                title = title.ifBlank { "Prompt Mundo dos Pequeninos" },
                toolLabel = form.targetTool.shortName,
                aspectRatio = form.aspectRatio.code,
                content = content
            )
            _snackbarEvents.tryEmit("Prompt salvo na sua biblioteca!")
        }
    }

    fun deleteSavedPrompt(id: Long) {
        viewModelScope.launch {
            repository.deletePrompt(id)
            _snackbarEvents.tryEmit("Prompt removido.")
        }
    }

    fun notifyMessage(message: String) {
        _snackbarEvents.tryEmit(message)
    }
}
