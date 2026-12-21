package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Checklist
import androidx.compose.material.icons.outlined.ColorLens
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Landscape
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.PlayCircleOutline
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material.icons.outlined.Speed
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CharacterProfile
import com.example.data.PaletteSwatch
import com.example.data.PreProdCheck
import com.example.data.ScenarioKit
import com.example.ui.components.PromptCodeCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.SoftClayCard
import com.example.ui.components.StudioPillBadge
import com.example.ui.components.copyTextToClipboard
import com.example.ui.components.shareText
import com.example.ui.theme.CoralFox
import com.example.ui.theme.LavenderStar
import com.example.ui.theme.MintTurtle
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SunnyYellowBright

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    characters: List<CharacterProfile>,
    palette: List<PaletteSwatch>,
    checklist: List<PreProdCheck>,
    checklistMap: Map<String, Boolean>,
    doneClipsCount: Int,
    totalClipsCount: Int,
    selectedCharacterId: String?,
    onOpenCharacter: (String) -> Unit,
    onCloseCharacter: () -> Unit,
    onOpenPilotEpisode: () -> Unit,
    onToggleChecklist: (String, Boolean) -> Unit,
    onNotify: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val progressRatio by animateFloatAsState(
        targetValue = if (totalClipsCount == 0) 0f else doneClipsCount.toFloat() / totalClipsCount,
        animationSpec = spring(),
        label = "season_progress"
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("home_screen"),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            HeroStudioBanner(
                doneClipsCount = doneClipsCount,
                totalClipsCount = totalClipsCount,
                progressRatio = progressRatio,
                onOpenPilotEpisode = onOpenPilotEpisode
            )
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    title = "Elenco Principal",
                    subtitle = "Toque para abrir o model sheet de 3 vistas",
                    icon = Icons.Outlined.Groups,
                    iconTint = CoralFox
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(end = 4.dp)
                ) {
                    items(characters, key = { it.id }) { character ->
                        CharacterCard(
                            character = character,
                            onClick = { onOpenCharacter(character.id) }
                        )
                    }
                }
            }
        }

        item {
            ArtDirectionCard(palette = palette)
        }

        item {
            ScenarioKitsCard()
        }

        item {
            val doneChecks = checklist.count { checklistMap[it.id] == true }
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    title = "Pré-Produção",
                    subtitle = "Checklist de consistência antes de escalar",
                    icon = Icons.Outlined.Checklist,
                    iconTint = MintTurtle,
                    trailing = {
                        StudioPillBadge(
                            text = "$doneChecks/${checklist.size}",
                            containerColor = MintTurtle.copy(alpha = 0.14f),
                            contentColor = MintTurtle
                        )
                    }
                )
                SoftClayCard {
                    Column(modifier = Modifier.padding(vertical = 6.dp)) {
                        checklist.forEachIndexed { index, item ->
                            val checked = checklistMap[item.id] == true
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("checklist_item_${item.id}")
                                    .clickable { onToggleChecklist(item.id, checked) }
                                    .padding(horizontal = 16.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(
                                    imageVector = if (checked) Icons.Outlined.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                                    contentDescription = if (checked) "Concluído" else "Pendente",
                                    tint = if (checked) MintTurtle else MaterialTheme.colorScheme.outline,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(24.dp)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = item.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = if (checked) {
                                            MaterialTheme.colorScheme.onSurfaceVariant
                                        } else {
                                            MaterialTheme.colorScheme.onSurface
                                        }
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = item.subtitle,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            if (index < checklist.lastIndex) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp)
                                        .height(1.dp)
                                        .background(MaterialTheme.colorScheme.outlineVariant)
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    val activeCharacter = characters.find { it.id == selectedCharacterId }
    if (activeCharacter != null) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = onCloseCharacter,
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
        ) {
            CharacterSheetContent(
                character = activeCharacter,
                onCopyPrompt = {
                    copyTextToClipboard(
                        context = context,
                        label = "Model Sheet ${activeCharacter.name}",
                        text = activeCharacter.modelSheetPrompt
                    )
                    onNotify("Prompt do model sheet de ${activeCharacter.name} copiado!")
                },
                onSharePrompt = {
                    shareText(
                        context = context,
                        subject = "Model Sheet 3 Vistas · ${activeCharacter.name}",
                        text = activeCharacter.modelSheetPrompt
                    )
                }
            )
        }
    }
}

@Composable
private fun HeroStudioBanner(
    doneClipsCount: Int,
    totalClipsCount: Int,
    progressRatio: Float,
    onOpenPilotEpisode: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        tonalElevation = 2.dp,
        shadowElevation = 4.dp
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(id = R.drawable.img_hero_vale),
                contentDescription = "Léo, Nina e Tico no Vale dos Blocos",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(258.dp)
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(258.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0x55122236),
                                Color(0x22122236),
                                Color(0xDD111F30)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(258.dp)
                    .padding(18.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    StudioPillBadge(
                        text = "Temporada 1 · 2–5 anos",
                        containerColor = Color.White.copy(alpha = 0.88f),
                        contentColor = Color(0xFF15344E)
                    )
                    StudioPillBadge(
                        text = "$doneClipsCount/$totalClipsCount clipes",
                        containerColor = SunnyYellowBright,
                        contentColor = Color(0xFF4A3100)
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Mundo dos Pequeninos",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White
                    )
                    Text(
                        text = "Animação musical 3D tátil · Clay, feltro e madeira pastel",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.92f)
                    )
                    LinearProgressIndicator(
                        progress = { progressRatio },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                            .clip(RoundedCornerShape(50)),
                        color = SunnyYellowBright,
                        trackColor = Color.White.copy(alpha = 0.28f)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Piloto: A Dança das Cores",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.92f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Button(
                            onClick = onOpenPilotEpisode,
                            modifier = Modifier.testTag("open_pilot_button"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SunnyYellowBright,
                                contentColor = Color(0xFF3E2900)
                            ),
                            shape = RoundedCornerShape(50),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.PlayCircleOutline,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Abrir Ep. 01",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CharacterCard(
    character: CharacterProfile,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .width(168.dp)
            .testTag("character_card_${character.id}")
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp,
        shadowElevation = 2.dp,
        border = BorderStroke(1.5.dp, character.accentColor.copy(alpha = 0.30f))
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.05f)
                    .background(character.containerColor)
            ) {
                Image(
                    painter = painterResource(id = character.imageRes),
                    contentDescription = "${character.name}, ${character.species}",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                StudioPillBadge(
                    text = "3 vistas",
                    containerColor = Color.White.copy(alpha = 0.90f),
                    contentColor = character.accentColor,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                )
            }
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = character.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = character.species,
                    style = MaterialTheme.typography.labelMedium,
                    color = character.accentColor
                )
                Spacer(modifier = Modifier.height(2.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Ver model sheet",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                        contentDescription = null,
                        tint = character.accentColor,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ArtDirectionCard(palette: List<PaletteSwatch>) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader(
            title = "Direção de Arte & Som",
            subtitle = "Identidade fixa para consistência em todos os vídeos",
            icon = Icons.Outlined.ColorLens,
            iconTint = LavenderStar
        )
        SoftClayCard {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "Animação 3D infantil tátil (clay, feltro e soft toy iluminado), bordas arredondadas, lã, madeira e silicone fosco — sem reflexos duros.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    palette.forEach { swatch ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(5.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(swatch.color)
                            )
                            Text(
                                text = swatch.name.substringBefore(" "),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1
                            )
                            Text(
                                text = swatch.hex,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = FontWeight.Normal
                            )
                        }
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StudioPillBadge(
                        text = "105–118 BPM",
                        containerColor = SkyBlue.copy(alpha = 0.14f),
                        contentColor = SkyBlue,
                        icon = Icons.Outlined.Speed
                    )
                    StudioPillBadge(
                        text = "Xilofone • Marimba • Palmas",
                        containerColor = CoralFox.copy(alpha = 0.14f),
                        contentColor = CoralFox,
                        icon = Icons.Outlined.MusicNote,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                }
            }
        }
    }
}

@Composable
private fun ScenarioKitsCard() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader(
            title = "3 Kits de Cenário",
            subtitle = "Reutilize para renderizar os 10 episódios sem perder estilo",
            icon = Icons.Outlined.Landscape,
            iconTint = SkyBlue
        )
        SoftClayCard {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                val kits = listOf(
                    Triple(ScenarioKit.VALE_DOS_BLOCOS, SkyBlue, "Ep. 01, 06"),
                    Triple(ScenarioKit.BOSQUINHO_MAGICO, MintTurtle, "Ep. 02, 03, 07, 08"),
                    Triple(ScenarioKit.CASINHA_QUARTO, LavenderStar, "Ep. 04, 05, 09, 10")
                )
                kits.forEach { (kit, color, epRange) ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = color.copy(alpha = 0.10f)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = kit.label,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                StudioPillBadge(
                                    text = epRange,
                                    containerColor = color.copy(alpha = 0.18f),
                                    contentColor = color
                                )
                            }
                            Text(
                                text = kit.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CharacterSheetContent(
    character: CharacterProfile,
    onCopyPrompt: () -> Unit,
    onSharePrompt: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(start = 20.dp, end = 20.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Image(
                painter = painterResource(id = character.imageRes),
                contentDescription = character.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(92.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .background(character.containerColor)
            )
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = character.name,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                StudioPillBadge(
                    text = "${character.species} · ${character.role}",
                    containerColor = character.accentColor.copy(alpha = 0.14f),
                    contentColor = character.accentColor
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    character.hexPalette.forEach { hex ->
                        StudioPillBadge(
                            text = hex,
                            containerColor = MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        Text(
            text = character.summary,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )

        Surface(
            shape = RoundedCornerShape(18.dp),
            color = character.containerColor.copy(alpha = 0.65f)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Lock,
                    contentDescription = null,
                    tint = character.accentColor,
                    modifier = Modifier.size(20.dp)
                )
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "Trava visual de figurino",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = character.accessoryLock,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Movimento: ${character.movementStyle}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        PromptCodeCard(
            label = "Model Sheet · 3 vistas",
            promptText = character.modelSheetPrompt,
            accentColor = character.accentColor,
            testTagPrefix = "model_sheet_${character.id}",
            onCopy = onCopyPrompt,
            onShare = onSharePrompt
        )
    }
}
