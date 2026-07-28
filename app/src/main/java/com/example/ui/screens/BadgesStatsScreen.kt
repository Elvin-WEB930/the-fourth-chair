package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Chair
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.repository.EpisodeProvider
import com.example.ui.viewmodel.UiState

data class JourneyBadge(
    val title: String,
    val description: String,
    val iconEmoji: String,
    val isUnlocked: Boolean,
    val requiredText: String
)

@Composable
fun BadgesStatsScreen(state: UiState) {
    val scrollState = rememberScrollState()

    val completedCount = state.completedIds.size
    val totalEpisodes = 100
    val overallPercentage = ((completedCount.toFloat() / totalEpisodes) * 100).toInt()
    val journalCount = state.journalEntries.size
    val quietMinutes = state.totalQuietSeconds / 60

    var selectedSeasonId by remember { mutableIntStateOf(1) }

    val badges = listOf(
        JourneyBadge(
            title = "First Seat",
            description = "Took your place in the Fourth Chair for the first time.",
            iconEmoji = "🪑",
            isUnlocked = quietMinutes > 0 || completedCount > 0,
            requiredText = "Sit in the Fourth Chair once"
        ),
        JourneyBadge(
            title = "Room Without Walls",
            description = "Completed Episode 2 & discovered your inner room.",
            iconEmoji = "🌌",
            isUnlocked = state.completedIds.contains(2),
            requiredText = "Complete Episode 2"
        ),
        JourneyBadge(
            title = "Mirror That Never Lies",
            description = "Logged 3 honest reflection notes in your journal.",
            iconEmoji = "🪞",
            isUnlocked = journalCount >= 3,
            requiredText = "Log 3 journal entries"
        ),
        JourneyBadge(
            title = "Season One Traveler",
            description = "Completed all 12 episodes of Discovering Personal Space.",
            iconEmoji = "🌿",
            isUnlocked = (1..12).all { state.completedIds.contains(it) },
            requiredText = "Complete Season 1 (Ep 1–12)"
        ),
        JourneyBadge(
            title = "Bridge Builder",
            description = "Reached 25 completed stories on your journey.",
            iconEmoji = "🌉",
            isUnlocked = completedCount >= 25,
            requiredText = "Read 25 episodes"
        ),
        JourneyBadge(
            title = "Legacy Tree",
            description = "Spent 30+ minutes in peaceful stillness.",
            iconEmoji = "🌳",
            isUnlocked = quietMinutes >= 30,
            requiredText = "Reach 30 minutes of stillness"
        ),
        JourneyBadge(
            title = "Master of 100 Stories",
            description = "Journeyed through all 100 episodes across 9 seasons.",
            iconEmoji = "🏛️",
            isUnlocked = completedCount >= 100,
            requiredText = "Complete all 100 episodes"
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState)
            .padding(horizontal = 20.dp, vertical = 16.dp)
            .testTag("journey_dashboard_screen")
    ) {
        Text(
            text = "JOURNEY DASHBOARD",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            letterSpacing = 1.2.sp
        )

        Text(
            text = "9 Seasons Growth & Insights",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(16.dp))

        // STATS SUMMARY ROW
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard(
                title = "Completion",
                value = "$completedCount / $totalEpisodes",
                subtext = "$overallPercentage% Journey",
                icon = Icons.Default.Book,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.weight(1f)
            )

            StatCard(
                title = "Reflections",
                value = "$journalCount Notes",
                subtext = "Journal Hub",
                icon = Icons.Default.EditNote,
                color = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.weight(1f)
            )

            StatCard(
                title = "Stillness",
                value = "${quietMinutes}m Total",
                subtext = "Fourth Chair",
                icon = Icons.Default.Chair,
                color = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ANIMATED VISUAL GROWTH TREE
        GrowthTreeCard(
            completedCount = completedCount,
            totalEpisodes = totalEpisodes
        )

        Spacer(modifier = Modifier.height(20.dp))

        // NATIVE 9-SEASON PROGRESS BAR CHART
        SeasonProgressChartCard(
            seasons = state.seasons,
            completedIds = state.completedIds,
            selectedSeasonId = selectedSeasonId,
            onSelectSeason = { selectedSeasonId = it }
        )

        Spacer(modifier = Modifier.height(20.dp))

        // GROWTH OVER TIME CURVE CHART
        GrowthOverTimeChartCard(
            completedCount = completedCount,
            quietMinutes = quietMinutes,
            journalCount = journalCount
        )

        Spacer(modifier = Modifier.height(24.dp))

        // SEASON BY SEASON PROGRESS BREAKDOWN
        Text(
            text = "SEASON BREAKDOWN",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(10.dp))

        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                state.seasons.forEach { season ->
                    val seasonEps = EpisodeProvider.getEpisodesForSeason(season.id)
                    val completedInSeason = seasonEps.count { state.completedIds.contains(it.id) }
                    val totalInSeason = seasonEps.size
                    val isSelected = season.id == selectedSeasonId

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
                                else Color.Transparent
                            )
                            .clickable { selectedSeasonId = season.id }
                            .padding(horizontal = 8.dp, vertical = 8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(
                                    color = if (completedInSeason == totalInSeason) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.surfaceVariant,
                                    shape = CircleShape,
                                    modifier = Modifier.size(24.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = "${season.id}",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = if (completedInSeason == totalInSeason) MaterialTheme.colorScheme.onPrimary
                                            else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.width(10.dp))

                                Text(
                                    text = "Season ${season.id}: ${season.title}",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Text(
                                text = "$completedInSeason / $totalInSeason",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        val progressVal = if (totalInSeason > 0) completedInSeason.toFloat() / totalInSeason else 0f
                        LinearProgressIndicator(
                            progress = { progressVal },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(CircleShape),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // UNLOCKABLE BADGES SECTION
        Text(
            text = "UNLOCKABLE BADGES",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(10.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            badges.forEach { badge ->
                BadgeRow(badge = badge)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun SeasonProgressChartCard(
    seasons: List<com.example.data.model.Season>,
    completedIds: Set<Int>,
    selectedSeasonId: Int,
    onSelectSeason: (Int) -> Unit
) {
    val primaryColor = MaterialTheme.colorScheme.primary
    val primaryContainer = MaterialTheme.colorScheme.primaryContainer
    val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
    val onSurface = MaterialTheme.colorScheme.onSurface

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.TrendingUp,
                        contentDescription = null,
                        tint = primaryColor,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "9-SEASON PROGRESS CHART",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        letterSpacing = 0.5.sp
                    )
                }

                Text(
                    text = "Tap Season Bar",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Canvas Bar Chart for 9 Seasons
            val seasonData = remember(seasons, completedIds) {
                seasons.map { season ->
                    val seasonEps = EpisodeProvider.getEpisodesForSeason(season.id)
                    val completed = seasonEps.count { completedIds.contains(it.id) }
                    val total = seasonEps.size.coerceAtLeast(1)
                    val ratio = completed.toFloat() / total.toFloat()
                    Triple(season.id, ratio, "$completed/$total")
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .padding(vertical = 8.dp)
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val canvasWidth = size.width
                    val canvasHeight = size.height
                    val barCount = seasonData.size.coerceAtLeast(1)
                    val spacing = 16.dp.toPx()
                    val totalSpacing = spacing * (barCount + 1)
                    val barWidth = ((canvasWidth - totalSpacing) / barCount).coerceAtLeast(12.dp.toPx())

                    seasonData.forEachIndexed { index, (seasonId, ratio, _) ->
                        val left = spacing + index * (barWidth + spacing)
                        val barHeight = (canvasHeight - 24.dp.toPx()) * ratio
                        val top = canvasHeight - 24.dp.toPx() - barHeight
                        val isSelected = seasonId == selectedSeasonId

                        // Background Track
                        drawRoundRect(
                            color = primaryContainer.copy(alpha = 0.5f),
                            topLeft = Offset(left, 0f),
                            size = Size(barWidth, canvasHeight - 24.dp.toPx()),
                            cornerRadius = CornerRadius(8.dp.toPx())
                        )

                        // Progress Fill
                        if (ratio > 0f) {
                            drawRoundRect(
                                color = if (isSelected) primaryColor else primaryColor.copy(alpha = 0.75f),
                                topLeft = Offset(left, top),
                                size = Size(barWidth, barHeight.coerceAtLeast(6.dp.toPx())),
                                cornerRadius = CornerRadius(8.dp.toPx())
                            )
                        }

                        // Selection Ring / Indicator
                        if (isSelected) {
                            drawRoundRect(
                                color = primaryColor,
                                topLeft = Offset(left - 2.dp.toPx(), -2.dp.toPx()),
                                size = Size(barWidth + 4.dp.toPx(), canvasHeight - 20.dp.toPx()),
                                cornerRadius = CornerRadius(10.dp.toPx()),
                                style = Stroke(width = 2.dp.toPx())
                            )
                        }
                    }
                }

                // Click overlay triggers per season column
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.Bottom
                ) {
                    seasonData.forEach { (seasonId, _, progressText) ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxSize()
                                .clickable { onSelectSeason(seasonId) }
                        ) {
                            Spacer(modifier = Modifier.weight(1f))
                            Text(
                                text = "S$seasonId",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (seasonId == selectedSeasonId) FontWeight.Bold else FontWeight.Normal,
                                color = if (seasonId == selectedSeasonId) primaryColor else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Highlight Details for Selected Season
            val currentSelectedSeason = seasons.find { it.id == selectedSeasonId }
            if (currentSelectedSeason != null) {
                val eps = EpisodeProvider.getEpisodesForSeason(selectedSeasonId)
                val completed = eps.count { completedIds.contains(it.id) }

                Surface(
                    color = primaryContainer.copy(alpha = 0.4f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "SEASON $selectedSeasonId: ${currentSelectedSeason.title}",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = primaryColor
                            )
                            Text(
                                text = currentSelectedSeason.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1
                            )
                        }
                        Surface(
                            color = primaryColor,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = "$completed / ${eps.size} Done",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GrowthOverTimeChartCard(
    completedCount: Int,
    quietMinutes: Int,
    journalCount: Int
) {
    val primaryColor = MaterialTheme.colorScheme.primary
    val secondaryColor = MaterialTheme.colorScheme.secondary

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.ShowChart,
                        contentDescription = null,
                        tint = primaryColor,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "GROWTH CURVE OVER TIME",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = primaryColor,
                        letterSpacing = 0.5.sp
                    )
                }

                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "Momentum Index",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Smooth Growth Curve Canvas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height

                    // Simulate milestone data points based on completed stories and quiet time
                    val baseFactor = (completedCount.toFloat() / 100f).coerceIn(0.1f, 1.0f)
                    val p1 = Offset(0f, h * 0.85f)
                    val p2 = Offset(w * 0.25f, h * (0.80f - 0.20f * baseFactor))
                    val p3 = Offset(w * 0.50f, h * (0.65f - 0.30f * baseFactor))
                    val p4 = Offset(w * 0.75f, h * (0.45f - 0.35f * baseFactor))
                    val p5 = Offset(w, h * (0.30f - 0.25f * baseFactor))

                    val path = Path().apply {
                        moveTo(p1.x, p1.y)
                        cubicTo(w * 0.12f, h * 0.82f, w * 0.18f, p2.y, p2.x, p2.y)
                        cubicTo(w * 0.35f, p2.y, w * 0.42f, p3.y, p3.x, p3.y)
                        cubicTo(w * 0.62f, p3.y, w * 0.68f, p4.y, p4.x, p4.y)
                        cubicTo(w * 0.88f, p4.y, w * 0.92f, p5.y, p5.x, p5.y)
                    }

                    val fillPath = Path().apply {
                        addPath(path)
                        lineTo(w, h)
                        lineTo(0f, h)
                        close()
                    }

                    // Gradient fill under curve
                    drawPath(
                        path = fillPath,
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                primaryColor.copy(alpha = 0.35f),
                                primaryColor.copy(alpha = 0.0f)
                            )
                        )
                    )

                    // Curve stroke
                    drawPath(
                        path = path,
                        color = primaryColor,
                        style = Stroke(width = 3.dp.toPx())
                    )

                    // Data point circles
                    listOf(p1, p2, p3, p4, p5).forEach { point ->
                        drawCircle(
                            color = primaryColor,
                            radius = 4.dp.toPx(),
                            center = point
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Start",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Season 1-3",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Season 4-6",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Season 7-9",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun StatCard(
    title: String,
    value: String,
    subtext: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = color,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = subtext,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun BadgeRow(badge: JourneyBadge) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = if (badge.isUnlocked) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        ),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = if (badge.isUnlocked) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.size(46.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = badge.iconEmoji,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = badge.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (badge.isUnlocked) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (badge.isUnlocked) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Unlocked",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = badge.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                if (!badge.isUnlocked) {
                    Text(
                        text = "🔒 Requirement: ${badge.requiredText}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun GrowthTreeCard(
    completedCount: Int,
    totalEpisodes: Int = 100
) {
    val primaryColor = MaterialTheme.colorScheme.primary
    val secondaryColor = MaterialTheme.colorScheme.secondary
    val tertiaryColor = MaterialTheme.colorScheme.tertiary
    val containerColor = MaterialTheme.colorScheme.surface

    val progressFraction = (completedCount.toFloat() / totalEpisodes.toFloat()).coerceIn(0.05f, 1.0f)
    val animatedProgress by animateFloatAsState(
        targetValue = progressFraction,
        animationSpec = tween(durationMillis = 1400)
    )

    val bloomCount = (completedCount / 5).coerceIn(0, 20)

    val (stageTitle, stageSubtitle) = when {
        completedCount < 10 -> "Stage 1: Seedling of Quietude" to "Your journey begins. Small roots taking hold in quiet reflection."
        completedCount < 30 -> "Stage 2: Sprouting Sapling" to "Young branches extending into new reflections across Seasons 1 & 2."
        completedCount < 60 -> "Stage 3: Flourishing Tree" to "A strong trunk with spreading leafy branches. Your inner room grows resilient."
        completedCount < 90 -> "Stage 4: Blooming Canopy" to "Vibrant blossoms opening across 9 seasons. Deep wisdom taking root."
        else -> "Stage 5: Master Legacy Arbor" to "Full radiant bloom! All 100 episodes integrated into your personal space."
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = containerColor),
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = primaryColor,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "VISUAL GROWTH TREE",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = primaryColor,
                        letterSpacing = 0.8.sp
                    )
                }

                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = "🌸 $bloomCount / 20 Blooms",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = stageTitle,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = stageSubtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(14.dp))

            // ANIMATED CANVAS TREE GRAPHIC
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                primaryColor.copy(alpha = 0.08f),
                                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height

                    // 1. Soil Mound Base
                    val groundPath = Path().apply {
                        moveTo(0f, h)
                        quadraticTo(w * 0.5f, h - 35.dp.toPx(), w, h)
                        lineTo(w, h)
                        close()
                    }
                    drawPath(
                        path = groundPath,
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF4E342E).copy(alpha = 0.65f),
                                Color(0xFF3E2723).copy(alpha = 0.85f)
                            )
                        )
                    )

                    // Fresh Grass Layer atop soil
                    val grassPath = Path().apply {
                        moveTo(0f, h)
                        quadraticTo(w * 0.5f, h - 38.dp.toPx(), w, h)
                        lineTo(w, h)
                        close()
                    }
                    drawPath(
                        path = grassPath,
                        color = Color(0xFF66BB6A).copy(alpha = 0.6f)
                    )

                    // 2. Main Trunk
                    val trunkHeight = (h * 0.55f) * animatedProgress.coerceIn(0.15f, 1f)
                    val trunkBaseX = w * 0.5f
                    val trunkBaseY = h - 22.dp.toPx()
                    val trunkTopY = trunkBaseY - trunkHeight

                    val trunkPath = Path().apply {
                        moveTo(trunkBaseX - 14.dp.toPx() * animatedProgress.coerceAtLeast(0.5f), trunkBaseY)
                        quadraticTo(
                            trunkBaseX - 6.dp.toPx(),
                            trunkBaseY - trunkHeight * 0.5f,
                            trunkBaseX - 4.dp.toPx(),
                            trunkTopY
                        )
                        lineTo(trunkBaseX + 4.dp.toPx(), trunkTopY)
                        quadraticTo(
                            trunkBaseX + 6.dp.toPx(),
                            trunkBaseY - trunkHeight * 0.5f,
                            trunkBaseX + 14.dp.toPx() * animatedProgress.coerceAtLeast(0.5f),
                            trunkBaseY
                        )
                        close()
                    }

                    drawPath(
                        path = trunkPath,
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF795548),
                                Color(0xFF4E342E)
                            )
                        )
                    )

                    // 3. Main Branches (6 Branches defined relative to trunk)
                    val branchProgress = (animatedProgress * 1.2f).coerceIn(0f, 1f)
                    if (branchProgress > 0.1f) {
                        val branchTips = mutableListOf<Offset>()

                        val branchDefs = listOf(
                            // (startRatio, angleDeg, lengthDp, endOffsetX, endOffsetY)
                            Triple(0.4f, -40f, 45.dp.toPx() * branchProgress), // Bottom Left
                            Triple(0.45f, 40f, 45.dp.toPx() * branchProgress), // Bottom Right
                            Triple(0.7f, -55f, 55.dp.toPx() * branchProgress), // Middle Left
                            Triple(0.75f, 55f, 55.dp.toPx() * branchProgress), // Middle Right
                            Triple(0.9f, -30f, 40.dp.toPx() * branchProgress), // Top Left
                            Triple(0.95f, 30f, 40.dp.toPx() * branchProgress)  // Top Right
                        )

                        branchDefs.forEachIndexed { idx, (startRatio, angle, length) ->
                            val startY = trunkBaseY - (trunkHeight * startRatio)
                            val startX = trunkBaseX
                            val rad = Math.toRadians(angle.toDouble())
                            val endX = startX + (Math.sin(rad) * length).toFloat()
                            val endY = startY - (Math.cos(rad) * length).toFloat()

                            val bPath = Path().apply {
                                moveTo(startX, startY)
                                quadraticTo(
                                    startX + (endX - startX) * 0.5f + (if (idx % 2 == 0) -8.dp.toPx() else 8.dp.toPx()),
                                    startY + (endY - startY) * 0.5f,
                                    endX, endY
                                )
                            }

                            drawPath(
                                path = bPath,
                                color = Color(0xFF5D4037),
                                style = Stroke(width = (5.dp.toPx() * (1f - startRatio * 0.4f)).coerceAtLeast(2.dp.toPx()))
                            )

                            branchTips.add(Offset(endX, endY))
                        }

                        // 4. Foliage Clusters at Branch Tips & Canopy Top
                        val foliageRadius = 24.dp.toPx() * animatedProgress
                        if (foliageRadius > 4.dp.toPx()) {
                            // Top Canopy Center
                            drawCircle(
                                brush = Brush.radialGradient(
                                    colors = listOf(
                                        Color(0xFF81C784),
                                        Color(0xFF388E3C)
                                    )
                                ),
                                radius = foliageRadius * 1.3f,
                                center = Offset(trunkBaseX, trunkTopY - 12.dp.toPx())
                            )

                            // Branch Tip Foliage
                            branchTips.forEachIndexed { i, tip ->
                                val leafColor = if (i % 2 == 0) Color(0xFF66BB6A) else Color(0xFF43A047)
                                drawCircle(
                                    color = leafColor.copy(alpha = 0.85f),
                                    radius = foliageRadius * (0.8f + (i % 3) * 0.15f),
                                    center = tip
                                )
                            }
                        }

                        // 5. Blooming Petals / Flowers
                        val petalColor = Color(0xFFEC407A) // Vibrant Rose Pink
                        val centerColor = Color(0xFFFFD54F) // Golden Center

                        for (i in 0 until bloomCount) {
                            val tipIndex = i % branchTips.size
                            val baseTip = branchTips[tipIndex]
                            val offsetFactorX = (i / branchTips.size) * 14.dp.toPx() * (if (i % 2 == 0) 1 else -1)
                            val offsetFactorY = (i / branchTips.size) * 10.dp.toPx() * -1
                            val bloomCenter = Offset(baseTip.x + offsetFactorX, baseTip.y + offsetFactorY)

                            val petalRadius = 5.dp.toPx()
                            // 5 Petals
                            for (p in 0 until 5) {
                                val angleRad = Math.toRadians((p * 72).toDouble())
                                val px = bloomCenter.x + (Math.cos(angleRad) * petalRadius * 1.2f).toFloat()
                                val py = bloomCenter.y + (Math.sin(angleRad) * petalRadius * 1.2f).toFloat()
                                drawCircle(
                                    color = petalColor,
                                    radius = petalRadius,
                                    center = Offset(px, py)
                                )
                            }
                            // Flower Center
                            drawCircle(
                                color = centerColor,
                                radius = 3.dp.toPx(),
                                center = bloomCenter
                            )
                        }

                        // 6. Floating Golden Sparkle Particles for higher stages (>30 completed)
                        if (completedCount >= 20) {
                            val sparkleCount = (completedCount / 5).coerceAtMost(15)
                            for (s in 0 until sparkleCount) {
                                val sx = trunkBaseX + (Math.sin(s * 1.4) * (w * 0.38f)).toFloat()
                                val sy = (trunkTopY - 30.dp.toPx()) + (Math.cos(s * 2.1) * (h * 0.25f)).toFloat()
                                drawCircle(
                                    color = Color(0xFFFFD700).copy(alpha = 0.75f),
                                    radius = (2.dp.toPx() + (s % 3).dp.toPx()),
                                    center = Offset(sx, sy)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // BOTTOM MILESTONE INDICATOR FOOTER
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Rooted in Stillness",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Text(
                    text = "$completedCount / $totalEpisodes Stories Integrated",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = primaryColor
                )
            }
        }
    }
}


