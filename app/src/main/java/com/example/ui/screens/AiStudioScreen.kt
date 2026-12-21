package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.MovieCreation
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Save
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.AspectRatioOption
import com.example.data.SavedPromptItem
import com.example.data.ScenarioKit
import com.example.data.TargetAiTool
import com.example.ui.AiFormState
import com.example.ui.AiMode
import com.example.ui.AiUiState
import com.example.ui.components.SectionHeader
import com.example.ui.components.SoftClayCard
import com.example.ui.components.StudioPillBadge
import com.example.ui.components.copyTextToClipboard
import com.example.ui.components.shareText
import com.example.ui.theme.CoralFox
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LavenderStar
import com.example.ui.theme.MintTurtle
import com.example.ui.theme.SkyBlue

@Composable
fun AiStudioScreen(
    formState: AiFormState,
    aiUiState: AiUiState,
    savedPrompts: List<SavedPromptItem>,
    onModeChange: (AiMode) -> Unit,
    onSourceTextChange: (String) -> Unit,
    onThemeIdeaChange: (String) -> Unit,
    onProtagonistChange: (String) -> Unit,
    onScenarioKitChange: (ScenarioKit) -> Unit,
    onTargetToolChange: (TargetAiTool) -> Unit,
    onAspectRatioChange: (AspectRatioOption) -> Unit,
    onToggleNativeAudio: (Boolean) -> Unit,
    onToggleNoSubtitles: (Boolean) -> Unit,
    onToggleModelSheetReminder: (Boolean) -> Unit,
    onLoadPreset: (Int, Int) -> Unit,
    onGenerate: () -> Unit,
    onSaveOutput: (String, String) -> Unit,
    onDeleteSaved: (Long) -> Unit,
    onNotify: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val isLoadingOrStreaming = aiUiState is AiUiState.Loading || aiUiState is AiUiState.Streaming

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("ai_studio_screen"),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Estúdio IA · Mundo dos Pequeninos",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Adapte clipes para Google Flow (8 s), Seedance 2.0 ou crie novos episódios musicais.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = formState.mode == AiMode.ADAPT_PROMPT,
                    onClick = { onModeChange(AiMode.ADAPT_PROMPT) },
                    label = { Text("Adaptar Prompt") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Tune,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    modifier = Modifier.testTag("ai_mode_adapt")
                )
                FilterChip(
                    selected = formState.mode == AiMode.CREATE_EPISODE,
                    onClick = { onModeChange(AiMode.CREATE_EPISODE) },
                    label = { Text("Criar Episódio") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.MovieCreation,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    modifier = Modifier.testTag("ai_mode_episode")
                )
            }
        }

        item {
            SoftClayCard {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    if (formState.mode == AiMode.ADAPT_PROMPT) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "Atalhos rápidos do piloto",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                item {
                                    FilterChip(
                                        selected = false,
                                        onClick = { onLoadPreset(1, 1) },
                                        label = { Text("Ep. 01 · Clipe 01") }
                                    )
                                }
                                item {
                                    FilterChip(
                                        selected = false,
                                        onClick = { onLoadPreset(1, 2) },
                                        label = { Text("Ep. 01 · Bolhas") }
                                    )
                                }
                                item {
                                    FilterChip(
                                        selected = false,
                                        onClick = { onLoadPreset(2, 1) },
                                        label = { Text("Ep. 02 · Contar 1–5") }
                                    )
                                }
                                item {
                                    FilterChip(
                                        selected = false,
                                        onClick = { onLoadPreset(10, 1) },
                                        label = { Text("Ep. 10 · Boa Noite") }
                                    )
                                }
                            }
                        }

                        OutlinedTextField(
                            value = formState.sourceText,
                            onValueChange = onSourceTextChange,
                            label = { Text("Ideia ou prompt base do clipe") },
                            placeholder = { Text("Cole aqui a cena para adaptar...") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("ai_source_input"),
                            minLines = 3,
                            maxLines = 6,
                            shape = RoundedCornerShape(16.dp)
                        )
                    } else {
                        OutlinedTextField(
                            value = formState.themeIdea,
                            onValueChange = onThemeIdeaChange,
                            label = { Text("Tema educativo do novo episódio") },
                            placeholder = { Text("Ex.: Aprender a compartilhar brinquedos, dias da semana...") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("ai_theme_input"),
                            minLines = 2,
                            shape = RoundedCornerShape(16.dp)
                        )

                        Text(
                            text = "Protagonista(s)",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        val protagonists = listOf(
                            "Trio (Léo, Nina e Tico)",
                            "Léo (Coelho Azul)",
                            "Nina (Raposa Coral)",
                            "Tico (Tartaruga Verde)"
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(protagonists) { choice ->
                                FilterChip(
                                    selected = formState.protagonistChoice == choice,
                                    onClick = { onProtagonistChange(choice) },
                                    label = { Text(choice.substringBefore(" (")) }
                                )
                            }
                        }

                        Text(
                            text = "Kit de cenário modular",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(ScenarioKit.entries) { kit ->
                                FilterChip(
                                    selected = formState.scenarioKit == kit,
                                    onClick = { onScenarioKitChange(kit) },
                                    label = { Text(kit.label) }
                                )
                            }
                        }
                    }

                    Text(
                        text = "Ferramenta alvo",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(TargetAiTool.entries) { tool ->
                            FilterChip(
                                selected = formState.targetTool == tool,
                                onClick = { onTargetToolChange(tool) },
                                label = { Text(tool.shortName) },
                                modifier = Modifier.testTag("ai_tool_${tool.name.lowercase()}")
                            )
                        }
                    }

                    if (formState.mode == AiMode.ADAPT_PROMPT) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            AspectRatioOption.entries.forEach { ratio ->
                                FilterChip(
                                    selected = formState.aspectRatio == ratio,
                                    onClick = { onAspectRatioChange(ratio) },
                                    label = { Text(ratio.label) }
                                )
                            }
                        }

                        ToggleSettingRow(
                            title = "Áudio nativo & xilofone",
                            subtitle = "Inclui direção musical e fala curta em PT-BR",
                            checked = formState.includeNativeAudio,
                            onCheckedChange = onToggleNativeAudio
                        )
                        ToggleSettingRow(
                            title = "Sem legendas densas",
                            subtitle = "Seguro para Shorts e público 2–5 anos",
                            checked = formState.noSubtitles,
                            onCheckedChange = onToggleNoSubtitles
                        )
                        ToggleSettingRow(
                            title = "Lembrete de Model Sheet 3 vistas",
                            subtitle = "Mantém colete, cachecol e casco consistentes",
                            checked = formState.includeModelSheetReminder,
                            onCheckedChange = onToggleModelSheetReminder
                        )
                    }

                    Button(
                        onClick = onGenerate,
                        enabled = !isLoadingOrStreaming,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("ai_generate_button"),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = LavenderStar
                        )
                    ) {
                        if (aiUiState is AiUiState.Loading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                strokeWidth = 2.5.dp,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Criando com IA...")
                        } else {
                            Icon(
                                imageVector = Icons.Outlined.AutoAwesome,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (formState.mode == AiMode.ADAPT_PROMPT) {
                                    "Adaptar para ${formState.targetTool.shortName}"
                                } else {
                                    "Gerar Episódio (4 clipes)"
                                },
                                style = MaterialTheme.typography.titleSmall
                            )
                        }
                    }
                }
            }
        }

        when (aiUiState) {
            is AiUiState.Idle -> {
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.AutoAwesome,
                                contentDescription = null,
                                tint = SkyBlue
                            )
                            Text(
                                text = "O Estúdio IA mantém automaticamente o estilo clay/felt, a paleta pastel e o figurino de Léo, Nina e Tico.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
            is AiUiState.Loading -> {
                item {
                    SoftClayCard {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(22.dp),
                                color = LavenderStar,
                                strokeWidth = 2.5.dp
                            )
                            Text(
                                text = "Montando linha do tempo e prompt 3D...",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
            is AiUiState.Streaming -> {
                item {
                    AiResultCard(
                        title = "Gerando ao vivo...",
                        content = aiUiState.text,
                        isStreaming = true,
                        onCopy = {},
                        onShare = {},
                        onSave = null
                    )
                }
            }
            is AiUiState.Success -> {
                item {
                    AiResultCard(
                        title = "Pronto para copiar!",
                        content = aiUiState.text,
                        isStreaming = false,
                        onCopy = {
                            copyTextToClipboard(context, aiUiState.titleSuggestion, aiUiState.text)
                            onNotify("Resultado copiado!")
                        },
                        onShare = {
                            shareText(context, aiUiState.titleSuggestion, aiUiState.text)
                        },
                        onSave = {
                            onSaveOutput(aiUiState.titleSuggestion, aiUiState.text)
                        }
                    )
                }
            }
            is AiUiState.Error -> {
                item {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.errorContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.35f))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.ErrorOutline,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.error
                                )
                                Text(
                                    text = "Não foi possível gerar",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onErrorContainer
                                )
                            }
                            Text(
                                text = aiUiState.message,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )
                            FilledTonalButton(
                                onClick = onGenerate,
                                modifier = Modifier.testTag("ai_retry_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Refresh,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Tentar novamente")
                            }
                        }
                    }
                }
            }
        }

        item {
            SectionHeader(
                title = "Biblioteca Salva",
                subtitle = "Seus prompts adaptados ficam salvos no aparelho",
                icon = Icons.Outlined.BookmarkBorder,
                iconTint = CoralFox,
                trailing = {
                    StudioPillBadge(
                        text = "${savedPrompts.size}",
                        containerColor = CoralFox.copy(alpha = 0.14f),
                        contentColor = CoralFox
                    )
                }
            )
        }

        if (savedPrompts.isEmpty()) {
            item {
                SoftClayCard {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.BookmarkBorder,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(32.dp)
                        )
                        Text(
                            text = "Nenhum prompt salvo ainda",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Adapte uma cena acima e toque em Salvar para montar seu caderno de produção.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        } else {
            items(savedPrompts, key = { it.id }) { item ->
                SavedPromptCard(
                    item = item,
                    onCopy = {
                        copyTextToClipboard(context, item.title, item.content)
                        onNotify("Prompt salvo copiado!")
                    },
                    onShare = {
                        shareText(context, item.title, item.content)
                    },
                    onDelete = { onDeleteSaved(item.id) }
                )
            }
        }
    }
}

@Composable
private fun ToggleSettingRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

@Composable
private fun AiResultCard(
    title: String,
    content: String,
    isStreaming: Boolean,
    onCopy: () -> Unit,
    onShare: () -> Unit,
    onSave: (() -> Unit)?
) {
    SoftClayCard(
        containerColor = MaterialTheme.colorScheme.surface,
        borderColor = LavenderStar.copy(alpha = 0.45f)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                StudioPillBadge(
                    text = title,
                    containerColor = if (isStreaming) LavenderStar.copy(alpha = 0.14f) else MintTurtle.copy(alpha = 0.14f),
                    contentColor = if (isStreaming) LavenderStar else MintTurtle,
                    icon = Icons.Outlined.AutoAwesome
                )
                if (!isStreaming) {
                    Row {
                        IconButton(
                            onClick = onCopy,
                            modifier = Modifier.testTag("ai_result_copy_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ContentCopy,
                                contentDescription = "Copiar resultado",
                                modifier = Modifier.size(20.dp),
                                tint = LavenderStar
                            )
                        }
                        IconButton(
                            onClick = onShare,
                            modifier = Modifier.testTag("ai_result_share_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Share,
                                contentDescription = "Compartilhar resultado",
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(MaterialTheme.colorScheme.surfaceContainerLow)
                    .padding(12.dp)
            ) {
                Text(
                    text = content,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontFamily = JetBrainsMonoFontFamily,
                        lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            if (onSave != null && !isStreaming) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    FilledTonalButton(
                        onClick = onSave,
                        modifier = Modifier.testTag("ai_save_button"),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = MintTurtle.copy(alpha = 0.16f),
                            contentColor = MintTurtle
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Save,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Salvar na Biblioteca")
                    }
                }
            }
        }
    }
}

@Composable
private fun SavedPromptCard(
    item: SavedPromptItem,
    onCopy: () -> Unit,
    onShare: () -> Unit,
    onDelete: () -> Unit
) {
    SoftClayCard {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        StudioPillBadge(
                            text = item.toolLabel,
                            containerColor = SkyBlue.copy(alpha = 0.12f),
                            contentColor = SkyBlue
                        )
                        StudioPillBadge(
                            text = item.aspectRatio,
                            containerColor = MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Row {
                    IconButton(onClick = onCopy) {
                        Icon(
                            imageVector = Icons.Outlined.ContentCopy,
                            contentDescription = "Copiar",
                            modifier = Modifier.size(20.dp),
                            tint = SkyBlue
                        )
                    }
                    IconButton(onClick = onShare) {
                        Icon(
                            imageVector = Icons.Outlined.Share,
                            contentDescription = "Compartilhar",
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    IconButton(onClick = onDelete) {
                        Icon(
                            imageVector = Icons.Outlined.DeleteOutline,
                            contentDescription = "Excluir prompt salvo",
                            modifier = Modifier.size(20.dp),
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
            Text(
                text = item.content,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 4
            )
        }
    }
}
