package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.ChampionRushConfig
import com.example.model.TeamStanding
import com.example.ui.DlxUiState
import com.example.ui.components.DlxCustomFormatBadge
import com.example.ui.components.DlxDemoBanner
import com.example.ui.components.DlxEmptyState
import com.example.ui.components.DlxGoldDivider
import com.example.ui.components.DlxSectionHeader
import com.example.ui.theme.DlxCrimsonContainer
import com.example.ui.theme.DlxCrimsonLive
import com.example.ui.theme.DlxEmerald
import com.example.ui.theme.DlxEmeraldContainer
import com.example.ui.theme.DlxGold
import com.example.ui.theme.DlxGoldBright
import com.example.ui.theme.DlxGoldContainer
import com.example.ui.theme.DlxOutline
import com.example.ui.theme.DlxOutlineGold
import com.example.ui.theme.DlxSurface
import com.example.ui.theme.DlxSurfaceElevated
import com.example.ui.theme.DlxTextMuted
import com.example.ui.theme.DlxTextSecondary

@Composable
fun LiveScoreboardScreen(
    uiState: DlxUiState,
    onToggleDemoData: (Boolean) -> Unit,
    onToggleTeamExpanded: (String) -> Unit,
    onSelectMatchNumber: (Int?) -> Unit,
    onToggleRulesExpanded: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 880.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                DlxDemoBanner(
                    isDemoVisible = uiState.showDemoData,
                    onToggleDemoData = onToggleDemoData,
                )
            }

            item {
                ChampionRushHeaderCard(
                    config = uiState.championRushConfig,
                    standings = uiState.standings,
                    showRulesExpanded = uiState.showScoringRulesExpanded,
                    onToggleRules = onToggleRulesExpanded,
                )
            }

            if (uiState.standings.isEmpty()) {
                item {
                    DlxEmptyState(
                        icon = Icons.Filled.Leaderboard,
                        title = "No Live Standings Available",
                        message = "Demo scoreboard records are cleared. Restore demo data or wait for Phase 5 match publishing.",
                        actionLabel = "Restore Demo Data",
                        onActionClick = { onToggleDemoData(true) },
                    )
                }
            } else {
                item {
                    DlxSectionHeader(
                        title = "Standings",
                        subtitle = "Tap any squad to inspect match-by-match points",
                    )
                }

                item {
                    val matchCount = uiState.standings.firstOrNull()?.matchesPlayed ?: 0
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        FilterChip(
                            selected = uiState.selectedMatchNumber == null,
                            onClick = { onSelectMatchNumber(null) },
                            label = { Text("Cumulative (5 Matches)") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = DlxGoldContainer,
                                selectedLabelColor = DlxGoldBright,
                                containerColor = DlxSurface,
                                labelColor = DlxTextSecondary,
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = uiState.selectedMatchNumber == null,
                                borderColor = DlxOutline,
                                selectedBorderColor = DlxGold,
                            ),
                            modifier = Modifier.testTag("scoreboard_filter_overall"),
                        )
                        for (m in 1..matchCount) {
                            val selected = uiState.selectedMatchNumber == m
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectMatchNumber(m) },
                                label = { Text("Match $m") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = DlxGoldContainer,
                                    selectedLabelColor = DlxGoldBright,
                                    containerColor = DlxSurface,
                                    labelColor = DlxTextSecondary,
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = selected,
                                    borderColor = DlxOutline,
                                    selectedBorderColor = DlxGold,
                                ),
                                modifier = Modifier.testTag("scoreboard_filter_match_$m"),
                            )
                        }
                    }
                }

                item {
                    StandingsColumnHeader(isSingleMatch = uiState.selectedMatchNumber != null)
                }

                val displayList = if (uiState.selectedMatchNumber == null) {
                    uiState.standings
                } else {
                    val mNum = uiState.selectedMatchNumber
                    uiState.standings.sortedBy { team ->
                        team.matchHistory.firstOrNull { it.matchNumber == mNum }?.placement ?: 99
                    }
                }

                items(displayList, key = { it.teamId }) { team ->
                    TeamStandingRowCard(
                        team = team,
                        selectedMatchNumber = uiState.selectedMatchNumber,
                        targetPoints = uiState.championRushConfig.targetPoints,
                        isExpanded = uiState.expandedTeamId == team.teamId,
                        onToggleExpand = { onToggleTeamExpanded(team.teamId) },
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun ChampionRushHeaderCard(
    config: ChampionRushConfig,
    standings: List<TeamStanding>,
    showRulesExpanded: Boolean,
    onToggleRules: () -> Unit,
) {
    val eligibleCount = standings.count { it.isChampionRushEligible }
    val leader = standings.firstOrNull()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DlxSurface),
        border = BorderStroke(1.dp, DlxOutlineGold),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                DlxCustomFormatBadge(label = "DLX CUSTOM FORMAT")
                Surface(
                    color = DlxCrimsonContainer,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, DlxCrimsonLive.copy(alpha = 0.5f)),
                ) {
                    Text(
                        text = "LIVE • MATCH 5/${config.maxMatches}",
                        style = MaterialTheme.typography.labelSmall,
                        color = DlxCrimsonLive,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "DLX Champion Rush Cup — S4",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Target: ${config.targetPoints} Cumulative Pts + Booyah! • $eligibleCount Squads Rush Eligible",
                style = MaterialTheme.typography.bodyMedium,
                color = DlxGoldBright,
            )
            if (leader != null) {
                Spacer(modifier = Modifier.height(10.dp))
                val progress = (leader.totalPoints.toFloat() / config.targetPoints.toFloat()).coerceIn(0f, 1f)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = "Leader: ${leader.teamName} (${leader.totalPoints} pts)",
                        style = MaterialTheme.typography.labelMedium,
                        color = DlxTextSecondary,
                    )
                    Text(
                        text = "${config.targetPoints} PT TARGET",
                        style = MaterialTheme.typography.labelSmall,
                        color = DlxGold,
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    color = DlxGold,
                    trackColor = DlxSurfaceElevated,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            TextButton(
                onClick = onToggleRules,
                modifier = Modifier.testTag("toggle_champion_rush_rules"),
            ) {
                Text(
                    text = if (showRulesExpanded) "Hide DLX Custom Scoring & Tie-Breaks" else "View DLX Custom Scoring & Tie-Breaks",
                    color = DlxGold,
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = if (showRulesExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                    contentDescription = null,
                    tint = DlxGold,
                )
            }

            AnimatedVisibility(visible = showRulesExpanded) {
                Surface(
                    color = DlxSurfaceElevated,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, DlxOutline),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = "Independent DLX Custom Format (Not an official Garena / FFWS rulebook)",
                            style = MaterialTheme.typography.labelMedium,
                            color = DlxGoldBright,
                        )
                        Text(
                            text = "• Kill Points: ${config.killPointsPerKill} pt per kill",
                            style = MaterialTheme.typography.bodySmall,
                            color = DlxTextSecondary,
                        )
                        Text(
                            text = "• Placement Points: #1=12, #2=9, #3=8, #4=7, #5=6, #6=5, #7=4, #8=3, #9=2, #10=1, #11-12=0",
                            style = MaterialTheme.typography.bodySmall,
                            color = DlxTextSecondary,
                        )
                        Text(
                            text = "• Win Condition: ${config.winCondition}",
                            style = MaterialTheme.typography.bodySmall,
                            color = DlxTextSecondary,
                        )
                        Text(
                            text = "• Fallback: ${config.fallbackRule}",
                            style = MaterialTheme.typography.bodySmall,
                            color = DlxTextSecondary,
                        )
                        Text(
                            text = "• Tie-Breaks: ${config.tieBreakOrder}",
                            style = MaterialTheme.typography.bodySmall,
                            color = DlxTextMuted,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StandingsColumnHeader(isSingleMatch: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = "#",
            style = MaterialTheme.typography.labelSmall,
            color = DlxTextMuted,
            modifier = Modifier.width(28.dp),
        )
        Text(
            text = "SQUAD",
            style = MaterialTheme.typography.labelSmall,
            color = DlxTextMuted,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = if (isSingleMatch) "RANK" else "BOOYAH",
            style = MaterialTheme.typography.labelSmall,
            color = DlxTextMuted,
            modifier = Modifier.width(54.dp),
        )
        Text(
            text = "KILLS",
            style = MaterialTheme.typography.labelSmall,
            color = DlxTextMuted,
            modifier = Modifier.width(44.dp),
        )
        Text(
            text = "PLACE",
            style = MaterialTheme.typography.labelSmall,
            color = DlxTextMuted,
            modifier = Modifier.width(46.dp),
        )
        Text(
            text = "TOTAL",
            style = MaterialTheme.typography.labelSmall,
            color = DlxGold,
            modifier = Modifier.width(46.dp),
        )
    }
}

@Composable
private fun TeamStandingRowCard(
    team: TeamStanding,
    selectedMatchNumber: Int?,
    targetPoints: Int,
    isExpanded: Boolean,
    onToggleExpand: () -> Unit,
) {
    val matchEntry = selectedMatchNumber?.let { num ->
        team.matchHistory.firstOrNull { it.matchNumber == num }
    }

    val rankLabel = if (matchEntry != null) "#${matchEntry.placement}" else "#${team.rank}"
    val midStat = if (matchEntry != null) "#${matchEntry.placement}" else "${team.booyahs}"
    val killsStat = if (matchEntry != null) "${matchEntry.kills}" else "${team.totalKills}"
    val placeStat = if (matchEntry != null) "${matchEntry.placementPoints}" else "${team.totalPlacementPoints}"
    val totalStat = if (matchEntry != null) "${matchEntry.totalPoints}" else "${team.totalPoints}"

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onToggleExpand)
            .testTag("standing_row_${team.teamId}"),
        colors = CardDefaults.cardColors(
            containerColor = if (team.isChampionRushEligible) DlxSurfaceElevated else DlxSurface,
        ),
        border = BorderStroke(
            width = 1.dp,
            color = if (team.isChampionRushEligible) DlxOutlineGold else DlxOutline,
        ),
    ) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = rankLabel,
                    style = MaterialTheme.typography.labelMedium,
                    color = when {
                        team.rank == 1 && matchEntry == null -> DlxGoldBright
                        team.rank <= 3 && matchEntry == null -> DlxGold
                        else -> DlxTextSecondary
                    },
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.width(28.dp),
                )
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = team.teamName,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false),
                        )
                        if (team.isChampionRushEligible && matchEntry == null) {
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.Filled.LocalFireDepartment,
                                contentDescription = "Champion Rush Eligible",
                                tint = DlxGoldBright,
                                modifier = Modifier.size(16.dp),
                            )
                        }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "[${team.teamTag}]",
                            style = MaterialTheme.typography.labelSmall,
                            color = DlxTextMuted,
                        )
                        if (team.isChampionRushEligible && matchEntry == null) {
                            Spacer(modifier = Modifier.width(6.dp))
                            Surface(
                                color = DlxEmeraldContainer,
                                shape = RoundedCornerShape(4.dp),
                            ) {
                                Text(
                                    text = "RUSH ELIGIBLE (${targetPoints}+)",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = DlxEmerald,
                                    modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp),
                                )
                            }
                        }
                    }
                }
                Text(
                    text = midStat,
                    style = MaterialTheme.typography.labelMedium,
                    color = if (team.booyahs > 0 && matchEntry == null) DlxGoldBright else DlxTextSecondary,
                    modifier = Modifier.width(54.dp),
                )
                Text(
                    text = killsStat,
                    style = MaterialTheme.typography.labelMedium,
                    color = DlxTextSecondary,
                    modifier = Modifier.width(44.dp),
                )
                Text(
                    text = placeStat,
                    style = MaterialTheme.typography.labelMedium,
                    color = DlxTextSecondary,
                    modifier = Modifier.width(46.dp),
                )
                Text(
                    text = totalStat,
                    style = MaterialTheme.typography.labelMedium,
                    color = DlxGoldBright,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.width(46.dp),
                )
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(modifier = Modifier.padding(top = 10.dp)) {
                    DlxGoldDivider()
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Match-by-Match Breakdown (${team.matchesPlayed} Matches • Best Rank #${team.bestPlacement})",
                        style = MaterialTheme.typography.labelSmall,
                        color = DlxGold,
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    team.matchHistory.forEach { perf ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 3.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "M${perf.matchNumber} • ${perf.mapName}",
                                style = MaterialTheme.typography.bodySmall,
                                color = DlxTextSecondary,
                                modifier = Modifier.weight(1f),
                            )
                            Text(
                                text = if (perf.isBooyah) "BOOYAH (#1)" else "Rank #${perf.placement}",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (perf.isBooyah) DlxGoldBright else DlxTextMuted,
                                modifier = Modifier.width(92.dp),
                            )
                            Text(
                                text = "${perf.kills}K + ${perf.placementPoints}P = ${perf.totalPoints} pts",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White,
                            )
                        }
                    }
                }
            }
        }
    }
}
