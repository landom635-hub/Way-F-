package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AiToolGuide
import com.example.data.PipelineStep
import com.example.ui.ToolFilter
import com.example.ui.components.SectionHeader
import com.example.ui.components.SoftClayCard
import com.example.ui.components.StudioPillBadge
import com.example.ui.theme.MintTurtle
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SunnyYellow

@Composable
fun ToolsScreen(
    tools: List<AiToolGuide>,
    pipelineSteps: List<PipelineStep>,
    selectedFilter: ToolFilter,
    onSelectFilter: (ToolFilter) -> Unit,
    modifier: Modifier = Modifier
) {
    val filteredTools = remember(tools, selectedFilter) {
        when (selectedFilter) {
            ToolFilter.ALL -> tools
            ToolFilter.RENEWS_CREDITS -> tools.filter { it.renewsCredits }
            ToolFilter.REAL_3D_PIPELINE -> tools.filter { it.isReal3dPipeline }
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("tools_screen"),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Apps & IAs 3D Grátis",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Compare créditos gratuitos, pontos fortes e limites para produzir sem gastar.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = selectedFilter == ToolFilter.ALL,
                        onClick = { onSelectFilter(ToolFilter.ALL) },
                        label = { Text("Todas (${tools.size})") },
                        modifier = Modifier.testTag("tool_filter_all")
                    )
                }
                item {
                    FilterChip(
                        selected = selectedFilter == ToolFilter.RENEWS_CREDITS,
                        onClick = { onSelectFilter(ToolFilter.RENEWS_CREDITS) },
                        label = { Text("Créditos Renovam") },
                        modifier = Modifier.testTag("tool_filter_renews")
                    )
                }
                item {
                    FilterChip(
                        selected = selectedFilter == ToolFilter.REAL_3D_PIPELINE,
                        onClick = { onSelectFilter(ToolFilter.REAL_3D_PIPELINE) },
                        label = { Text("Fluxo 3D Real") },
                        modifier = Modifier.testTag("tool_filter_3d")
                    )
                }
            }
        }

        item {
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = SunnyYellow.copy(alpha = 0.14f),
                border = BorderStroke(1.dp, SunnyYellow.copy(alpha = 0.35f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Lightbulb,
                        contentDescription = null,
                        tint = SunnyYellow,
                        modifier = Modifier.size(22.dp)
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "Dica prática para começar hoje",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Use o Google Flow (Veo 3.1) para gerar clipes diários sem travar em créditos únicos e guarde o Dreamina (Seedance 2.0) para testar dança e ritmo.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        items(filteredTools, key = { it.id }) { tool ->
            ToolGuideCard(tool = tool)
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    title = "Fluxo 3D Sem Marca d'Água",
                    subtitle = "100% grátis com consistência exata para o YouTube",
                    icon = Icons.Outlined.Layers,
                    iconTint = MintTurtle
                )
                SoftClayCard(
                    containerColor = MintTurtle.copy(alpha = 0.08f),
                    borderColor = MintTurtle.copy(alpha = 0.30f)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        pipelineSteps.forEach { step ->
                            Row(
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(MintTurtle),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = step.stepNumber.toString(),
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.surface,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = step.toolName,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        StudioPillBadge(
                                            text = step.quota,
                                            containerColor = MintTurtle.copy(alpha = 0.16f),
                                            contentColor = MintTurtle
                                        )
                                    }
                                    Text(
                                        text = step.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = step.tip,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MintTurtle
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ToolGuideCard(tool: AiToolGuide) {
    SoftClayCard(
        borderColor = tool.accentColor.copy(alpha = 0.25f)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = tool.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
                StudioPillBadge(
                    text = tool.badge,
                    containerColor = tool.accentColor.copy(alpha = 0.14f),
                    contentColor = tool.accentColor
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                StudioPillBadge(
                    text = tool.freeQuota,
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = MaterialTheme.colorScheme.onSurface
                )
                if (tool.noWatermark) {
                    StudioPillBadge(
                        text = "Sem marca",
                        containerColor = MintTurtle.copy(alpha = 0.16f),
                        contentColor = MintTurtle,
                        icon = Icons.Outlined.Verified
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.AutoAwesome,
                    contentDescription = null,
                    tint = SkyBlue,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .size(16.dp)
                )
                Text(
                    text = tool.strength,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .size(16.dp)
                )
                Text(
                    text = "Limite grátis: ${tool.limitation}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
