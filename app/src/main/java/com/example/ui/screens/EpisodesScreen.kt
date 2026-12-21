package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material.icons.outlined.Save
import androidx.compose.material.icons.outlined.Speed
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.ClipPlan
import com.example.data.ClipProgressEntity
import com.example.data.Episode
import com.example.data.ScenarioKit
import com.example.ui.components.PromptCodeCard
import com.example.ui.components.SoftClayCard
import com.example.ui.components.StudioPillBadge
import com.example.ui.components.copyTextToClipboard
import com.example.ui.components.shareText
import com.example.ui.theme.MintTurtle
import com.example.ui.theme.SkyBlue

@Composable
fun EpisodesScreen(
    episodes: List<Episode>,
    clipProgressMap: Map<String, ClipProgressEntity>,
    selectedKit: ScenarioKit?,
    onSelectKit: (ScenarioKit?) -> Unit,
    onOpenEpisode: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val filtered = remember(episodes, selectedKit) {
        if (selectedKit == null) episodes else episodes.filter { it.scenarioKit == selectedKit }
    }
    val totalClips = episodes.sumOf { it.clips.size }
    val doneClips = episodes.sumOf { ep ->
        ep.clips.count { clipProgressMap[it.clipKey]?.isDone == true }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("episodes_screen"),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "1ª Temporada · 10 Episódios",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "$doneClips de $totalClips clipes prontos (4 clipes de 12–15 s por episódio)",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = selectedKit == null,
                        onClick = { onSelectKit(null) },
                        label = { Text("Todos (${episodes.size})") },
                        modifier = Modifier.testTag("filter_kit_all"),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    )
                }
                items(ScenarioKit.entries) { kit ->
                    val count = episodes.count { it.scenarioKit == kit }
                    FilterChip(
                        selected = selectedKit == kit,
                        onClick = { onSelectKit(if (selectedKit == kit) null else kit) },
                        label = { Text("${kit.shortLabel} ($count)") },
                        modifier = Modifier.testTag("filter_kit_${kit.name.lowercase()}"),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    )
                }
            }
        }

        items(filtered, key = { it.number }) { episode ->
            val completedInEpisode = episode.clips.count { clipProgressMap[it.clipKey]?.isDone == true }
            EpisodeSummaryCard(
                episode = episode,
                completedCount = completedInEpisode,
                onClick = { onOpenEpisode(episode.number) }
            )
        }
    }
}

@Composable
private fun EpisodeSummaryCard(
    episode: Episode,
    completedCount: Int,
    onClick: () -> Unit
) {
    val allDone = completedCount == episode.clips.size
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("episode_card_${episode.number}")
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp,
        shadowElevation = 2.dp,
        border = BorderStroke(
            width = 1.dp,
            color = if (allDone) MintTurtle.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(episode.containerColor),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = episode.number.toString().padStart(2, '0'),
                        style = MaterialTheme.typography.titleLarge,
                        color = episode.accentColor,
                        fontWeight = FontWeight.Bold
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = episode.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${episode.centralLearning} · ${episode.settingName}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                StudioPillBadge(
                    text = "$completedCount/${episode.clips.size}",
                    containerColor = if (allDone) MintTurtle.copy(alpha = 0.16f) else episode.containerColor,
                    contentColor = if (allDone) MintTurtle else episode.accentColor
                )
            }

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.MusicNote,
                        contentDescription = null,
                        tint = episode.accentColor,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = episode.musicalHook,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    StudioPillBadge(
                        text = episode.scenarioKit.shortLabel,
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    StudioPillBadge(
                        text = "${episode.bpm} BPM",
                        containerColor = SkyBlue.copy(alpha = 0.12f),
                        contentColor = SkyBlue,
                        icon = Icons.Outlined.Speed
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Ver 4 clipes",
                        style = MaterialTheme.typography.labelMedium,
                        color = episode.accentColor
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                        contentDescription = null,
                        tint = episode.accentColor,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun EpisodeDetailScreen(
    episode: Episode,
    clipProgressMap: Map<String, ClipProgressEntity>,
    onBack: () -> Unit,
    onToggleClipDone: (String, Boolean) -> Unit,
    onSaveClipNote: (String, String) -> Unit,
    onAdaptClipWithAi: (Episode, ClipPlan) -> Unit,
    onNotify: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val doneCount = episode.clips.count { clipProgressMap[it.clipKey]?.isDone == true }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("episode_detail_screen"),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("episode_detail_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = "Voltar para episódios"
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Episódio ${episode.number.toString().padStart(2, '0')}",
                        style = MaterialTheme.typography.labelMedium,
                        color = episode.accentColor
                    )
                    Text(
                        text = episode.title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                StudioPillBadge(
                    text = "$doneCount/4",
                    containerColor = if (doneCount == 4) MintTurtle.copy(alpha = 0.16f) else episode.containerColor,
                    contentColor = if (doneCount == 4) MintTurtle else episode.accentColor
                )
            }
        }

        item {
            SoftClayCard(
                containerColor = episode.containerColor.copy(alpha = 0.55f),
                borderColor = episode.accentColor.copy(alpha = 0.25f)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Refrão / Gancho Musical",
                        style = MaterialTheme.typography.labelMedium,
                        color = episode.accentColor
                    )
                    Text(
                        text = episode.musicalHook,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        StudioPillBadge(
                            text = episode.protagonist,
                            containerColor = Color.White.copy(alpha = 0.85f),
                            contentColor = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f, fill = false)
                        )
                        StudioPillBadge(
                            text = "${episode.bpm} BPM",
                            containerColor = Color.White.copy(alpha = 0.85f),
                            contentColor = episode.accentColor
                        )
                    }
                    Text(
                        text = "Aprendizado: ${episode.centralLearning} · Cenário: ${episode.settingName} (${episode.scenarioKit.label})",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        items(episode.clips, key = { it.clipKey }) { clip ->
            val progress = clipProgressMap[clip.clipKey]
            ClipProductionCard(
                episode = episode,
                clip = clip,
                isDone = progress?.isDone == true,
                savedNote = progress?.note.orEmpty(),
                onToggleDone = { onToggleClipDone(clip.clipKey, progress?.isDone == true) },
                onSaveNote = { note -> onSaveClipNote(clip.clipKey, note) },
                onCopy = { label, text ->
                    copyTextToClipboard(context, label, text)
                    onNotify("Prompt de $label copiado!")
                },
                onShare = { label, text ->
                    shareText(context, label, text)
                },
                onAdaptWithAi = { onAdaptClipWithAi(episode, clip) }
            )
        }
    }
}

@Composable
private fun ClipProductionCard(
    episode: Episode,
    clip: ClipPlan,
    isDone: Boolean,
    savedNote: String,
    onToggleDone: () -> Unit,
    onSaveNote: (String) -> Unit,
    onCopy: (String, String) -> Unit,
    onShare: (String, String) -> Unit,
    onAdaptWithAi: () -> Unit
) {
    var selectedPromptTab by remember(clip.clipKey) { mutableIntStateOf(0) } // 0 = Google Flow, 1 = Seedance
    var showNoteEditor by remember(clip.clipKey) { mutableStateOf(false) }
    var noteDraft by remember(clip.clipKey, savedNote) { mutableStateOf(savedNote) }

    SoftClayCard(
        borderColor = if (isDone) MintTurtle.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outlineVariant
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(if (isDone) MintTurtle.copy(alpha = 0.16f) else episode.containerColor),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "C${clip.clipNumber}",
                        style = MaterialTheme.typography.titleSmall,
                        color = if (isDone) MintTurtle else episode.accentColor,
                        fontWeight = FontWeight.Bold
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Clipe 0${clip.clipNumber} · ${clip.narrativeRole}",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Seedance ${clip.durationSeconds} s · Flow ${clip.flowDurationSeconds} s",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(
                    onClick = onToggleDone,
                    modifier = Modifier.testTag("toggle_clip_${clip.clipKey}")
                ) {
                    Icon(
                        imageVector = if (isDone) Icons.Outlined.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                        contentDescription = if (isDone) "Marcar clipe como pendente" else "Marcar clipe como pronto",
                        tint = if (isDone) MintTurtle else MaterialTheme.colorScheme.outline,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = clip.visualHook,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Videocam,
                        contentDescription = null,
                        tint = SkyBlue,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(16.dp)
                    )
                    Text(
                        text = clip.cameraDirection,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text(
                        text = "Ritmo adaptado (8 s · Google Flow)",
                        style = MaterialTheme.typography.labelSmall,
                        color = SkyBlue
                    )
                    clip.beatTimeline.forEach { beat ->
                        Text(
                            text = "• $beat",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = selectedPromptTab == 0,
                    onClick = { selectedPromptTab = 0 },
                    label = { Text("Google Flow (8s)") },
                    modifier = Modifier.testTag("tab_flow_${clip.clipKey}")
                )
                FilterChip(
                    selected = selectedPromptTab == 1,
                    onClick = { selectedPromptTab = 1 },
                    label = { Text("Seedance (${clip.durationSeconds}s)") },
                    modifier = Modifier.testTag("tab_seedance_${clip.clipKey}")
                )
            }

            val isFlow = selectedPromptTab == 0
            val activeLabel = if (isFlow) "Google Flow · Veo 3.1 Lite" else "Dreamina · Seedance 2.0"
            val activePrompt = if (isFlow) clip.googleFlowPrompt else clip.seedancePrompt

            PromptCodeCard(
                label = activeLabel,
                promptText = activePrompt,
                accentColor = if (isFlow) SkyBlue else episode.accentColor,
                testTagPrefix = "clip_${clip.clipKey}",
                onCopy = { onCopy("Ep.${episode.number} C${clip.clipNumber} ($activeLabel)", activePrompt) },
                onShare = { onShare("Ep.${episode.number} ${episode.title} - Clipe 0${clip.clipNumber}", activePrompt) },
                onAdaptWithAi = onAdaptWithAi
            )

            OutlinedButton(
                onClick = { showNoteEditor = !showNoteEditor },
                modifier = Modifier.testTag("note_toggle_${clip.clipKey}"),
                shape = RoundedCornerShape(50),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            ) {
                Icon(
                    imageVector = Icons.Outlined.EditNote,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (savedNote.isNotBlank()) "Editar anotação" else "Adicionar anotação",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            AnimatedVisibility(visible = showNoteEditor) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = noteDraft,
                        onValueChange = { noteDraft = it },
                        label = { Text("Anotação de produção (ex.: start frame, take)") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("note_input_${clip.clipKey}"),
                        minLines = 2
                    )
                    OutlinedButton(
                        onClick = {
                            onSaveNote(noteDraft)
                            showNoteEditor = false
                        },
                        modifier = Modifier.testTag("note_save_${clip.clipKey}"),
                        shape = RoundedCornerShape(50)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Save,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Salvar anotação")
                    }
                }
            }

            if (savedNote.isNotBlank() && !showNoteEditor) {
                Text(
                    text = "Nota: $savedNote",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
