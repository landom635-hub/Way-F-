package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.VideoLibrary
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.firebase.configureAppCheck
import com.example.ui.StudioTab
import com.example.ui.StudioViewModel
import com.example.ui.screens.AiStudioScreen
import com.example.ui.screens.EpisodeDetailScreen
import com.example.ui.screens.EpisodesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ToolsScreen
import com.example.ui.theme.MundoDosPequeninosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configure App Check with launch intent before Compose UI, ViewModels, or Firebase AI calls.
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        setContent {
            MundoDosPequeninosTheme {
                MundoDosPequeninosApp()
            }
        }
    }
}

private data class NavDestination(
    val tab: StudioTab,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val StudioDestinations = listOf(
    NavDestination(
        tab = StudioTab.HOME,
        labelRes = R.string.nav_home,
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home
    ),
    NavDestination(
        tab = StudioTab.EPISODES,
        labelRes = R.string.nav_episodes,
        selectedIcon = Icons.Filled.VideoLibrary,
        unselectedIcon = Icons.Outlined.VideoLibrary
    ),
    NavDestination(
        tab = StudioTab.AI_STUDIO,
        labelRes = R.string.nav_ai_studio,
        selectedIcon = Icons.Filled.AutoAwesome,
        unselectedIcon = Icons.Outlined.AutoAwesome
    ),
    NavDestination(
        tab = StudioTab.TOOLS,
        labelRes = R.string.nav_tools,
        selectedIcon = Icons.Filled.Build,
        unselectedIcon = Icons.Outlined.Build
    )
)

@Composable
private fun MundoDosPequeninosApp(
    viewModel: StudioViewModel = viewModel()
) {
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val selectedEpisodeNumber by viewModel.selectedEpisodeNumber.collectAsStateWithLifecycle()
    val selectedCharacterId by viewModel.selectedCharacterId.collectAsStateWithLifecycle()
    val selectedScenarioFilter by viewModel.selectedScenarioFilter.collectAsStateWithLifecycle()
    val selectedToolFilter by viewModel.selectedToolFilter.collectAsStateWithLifecycle()
    val clipProgressMap by viewModel.clipProgressMap.collectAsStateWithLifecycle()
    val checklistMap by viewModel.checklistMap.collectAsStateWithLifecycle()
    val savedPrompts by viewModel.savedPrompts.collectAsStateWithLifecycle()
    val aiFormState by viewModel.aiFormState.collectAsStateWithLifecycle()
    val aiUiState by viewModel.aiUiState.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(viewModel) {
        viewModel.snackbarEvents.collect { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    val totalClipsCount = remember(viewModel.episodes) {
        viewModel.episodes.sumOf { it.clips.size }
    }
    val doneClipsCount = remember(viewModel.episodes, clipProgressMap) {
        viewModel.episodes.sumOf { ep ->
            ep.clips.count { clipProgressMap[it.clipKey]?.isDone == true }
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (!useNavRail) {
                    NavigationBar(
                        modifier = Modifier.testTag("bottom_navigation_bar"),
                        containerColor = MaterialTheme.colorScheme.surface,
                        windowInsets = WindowInsets.navigationBars
                    ) {
                        StudioDestinations.forEach { destination ->
                            val isSelected = selectedTab == destination.tab
                            val label = stringResource(id = destination.labelRes)
                            NavigationBarItem(
                                selected = isSelected,
                                onClick = { viewModel.selectTab(destination.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (isSelected) destination.selectedIcon else destination.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(text = label, maxLines = 1) },
                                modifier = Modifier.testTag("nav_${destination.tab.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavRail) {
                    NavigationRail(
                        modifier = Modifier
                            .fillMaxHeight()
                            .windowInsetsPadding(WindowInsets.navigationBars)
                            .testTag("navigation_rail"),
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        StudioDestinations.forEach { destination ->
                            val isSelected = selectedTab == destination.tab
                            val label = stringResource(id = destination.labelRes)
                            NavigationRailItem(
                                selected = isSelected,
                                onClick = { viewModel.selectTab(destination.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (isSelected) destination.selectedIcon else destination.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(text = label, maxLines = 1) },
                                modifier = Modifier.testTag("rail_${destination.tab.route}")
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    val contentModifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 840.dp)

                    val activeEpisode = viewModel.episodes.find { it.number == selectedEpisodeNumber }

                    Crossfade(
                        targetState = Pair(selectedTab, activeEpisode?.number),
                        label = "studio_content_transition"
                    ) { (tab, epNum) ->
                        when {
                            tab == StudioTab.EPISODES && epNum != null -> {
                                val ep = viewModel.episodes.first { it.number == epNum }
                                EpisodeDetailScreen(
                                    episode = ep,
                                    clipProgressMap = clipProgressMap,
                                    onBack = viewModel::closeEpisodeDetail,
                                    onToggleClipDone = viewModel::toggleClipDone,
                                    onSaveClipNote = viewModel::saveClipNote,
                                    onAdaptClipWithAi = viewModel::openAiAdapterWithClip,
                                    onNotify = viewModel::notifyMessage,
                                    modifier = contentModifier
                                )
                            }
                            tab == StudioTab.HOME -> {
                                HomeScreen(
                                    characters = viewModel.characters,
                                    palette = viewModel.officialPalette,
                                    checklist = viewModel.checklistItems,
                                    checklistMap = checklistMap,
                                    doneClipsCount = doneClipsCount,
                                    totalClipsCount = totalClipsCount,
                                    selectedCharacterId = selectedCharacterId,
                                    onOpenCharacter = viewModel::openCharacter,
                                    onCloseCharacter = viewModel::closeCharacter,
                                    onOpenPilotEpisode = { viewModel.openEpisode(1) },
                                    onToggleChecklist = viewModel::toggleChecklist,
                                    onNotify = viewModel::notifyMessage,
                                    modifier = contentModifier
                                )
                            }
                            tab == StudioTab.EPISODES -> {
                                EpisodesScreen(
                                    episodes = viewModel.episodes,
                                    clipProgressMap = clipProgressMap,
                                    selectedKit = selectedScenarioFilter,
                                    onSelectKit = viewModel::setScenarioFilter,
                                    onOpenEpisode = viewModel::openEpisode,
                                    modifier = contentModifier
                                )
                            }
                            tab == StudioTab.AI_STUDIO -> {
                                AiStudioScreen(
                                    formState = aiFormState,
                                    aiUiState = aiUiState,
                                    savedPrompts = savedPrompts,
                                    onModeChange = viewModel::updateAiMode,
                                    onSourceTextChange = viewModel::updateSourceText,
                                    onThemeIdeaChange = viewModel::updateThemeIdea,
                                    onProtagonistChange = viewModel::updateProtagonist,
                                    onScenarioKitChange = viewModel::updateScenarioKit,
                                    onTargetToolChange = viewModel::updateTargetTool,
                                    onAspectRatioChange = viewModel::updateAspectRatio,
                                    onToggleNativeAudio = viewModel::updateIncludeNativeAudio,
                                    onToggleNoSubtitles = viewModel::updateNoSubtitles,
                                    onToggleModelSheetReminder = viewModel::updateIncludeModelSheetReminder,
                                    onLoadPreset = viewModel::loadPresetClip,
                                    onGenerate = viewModel::generateAiOutput,
                                    onSaveOutput = viewModel::saveGeneratedPrompt,
                                    onDeleteSaved = viewModel::deleteSavedPrompt,
                                    onNotify = viewModel::notifyMessage,
                                    modifier = contentModifier
                                )
                            }
                            tab == StudioTab.TOOLS -> {
                                ToolsScreen(
                                    tools = viewModel.freeAiTools,
                                    pipelineSteps = viewModel.blenderPipelineSteps,
                                    selectedFilter = selectedToolFilter,
                                    onSelectFilter = viewModel::setToolFilter,
                                    modifier = contentModifier
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
