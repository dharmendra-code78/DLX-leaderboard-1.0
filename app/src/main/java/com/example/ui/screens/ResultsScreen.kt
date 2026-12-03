package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.CompletedTournamentResult
import com.example.ui.DlxUiState
import com.example.ui.components.DlxCustomFormatBadge
import com.example.ui.components.DlxDemoBanner
import com.example.ui.components.DlxEmptyState
import com.example.ui.components.DlxGoldDivider
import com.example.ui.components.DlxMetricTile
import com.example.ui.components.DlxSectionHeader
import com.example.ui.components.formatInr
import com.example.ui.theme.DlxGold
import com.example.ui.theme.DlxGoldBright
import com.example.ui.theme.DlxGoldContainer
import com.example.ui.theme.DlxObsidian
import com.example.ui.theme.DlxOutline
import com.example.ui.theme.DlxOutlineGold
import com.example.ui.theme.DlxSurface
import com.example.ui.theme.DlxSurfaceElevated
import com.example.ui.theme.DlxTextMuted
import com.example.ui.theme.DlxTextSecondary

@Composable
fun ResultsScreen(
    uiState: DlxUiState,
    onToggleDemoData: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 840.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                DlxDemoBanner(
                    isDemoVisible = uiState.showDemoData,
                    onToggleDemoData = onToggleDemoData,
                )
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = DlxSurface),
                    border = BorderStroke(1.dp, DlxOutlineGold),
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_dlx_champion_trophy),
                            contentDescription = stringResource(id = R.string.cd_champion_trophy),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp),
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp)
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            DlxObsidian.copy(alpha = 0.25f),
                                            DlxObsidian.copy(alpha = 0.92f),
                                        ),
                                    ),
                                ),
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(16.dp),
                        ) {
                            Text(
                                text = "HALL OF CHAMPIONS",
                                style = MaterialTheme.typography.labelSmall,
                                color = DlxGoldBright,
                                fontWeight = FontWeight.Bold,
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Verified Tournament Results",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            Text(
                                text = "Official podium rankings, Booyah counts & tournament MVPs",
                                style = MaterialTheme.typography.bodySmall,
                                color = DlxTextSecondary,
                            )
                        }
                    }
                }
            }

            item {
                DlxSectionHeader(
                    title = "Completed Events",
                    subtitle = "Published public rankings",
                )
            }

            if (uiState.results.isEmpty()) {
                item {
                    DlxEmptyState(
                        icon = Icons.Filled.EmojiEvents,
                        title = "No Completed Results",
                        message = "Demo tournament results are cleared. Restore sample history or publish verified results in Phase 5.",
                        actionLabel = "Restore Demo Data",
                        onActionClick = { onToggleDemoData(true) },
                    )
                }
            } else {
                items(uiState.results, key = { it.id }) { result ->
                    CompletedResultCard(result = result)
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun CompletedResultCard(result: CompletedTournamentResult) {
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
                Text(
                    text = result.completedDate,
                    style = MaterialTheme.typography.labelMedium,
                    color = DlxTextMuted,
                )
                DlxCustomFormatBadge(label = "DEMO RESULT")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = result.tournamentTitle,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = "${result.modeLabel} • Prize Pool ${formatInr(result.prizePoolInr)}",
                style = MaterialTheme.typography.bodySmall,
                color = DlxGoldBright,
            )
            Spacer(modifier = Modifier.height(14.dp))

            // Champion highlight box
            Surface(
                color = DlxGoldContainer,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, DlxGold.copy(alpha = 0.6f)),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = Icons.Filled.EmojiEvents,
                        contentDescription = "Champion",
                        tint = DlxGoldBright,
                        modifier = Modifier.size(30.dp),
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "CHAMPION • [${result.championTag}]",
                            style = MaterialTheme.typography.labelSmall,
                            color = DlxGoldBright,
                        )
                        Text(
                            text = result.championTeam,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "${result.championPoints} PTS",
                            style = MaterialTheme.typography.titleSmall,
                            color = DlxGoldBright,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = "${result.championBooyahs} Booyahs",
                            style = MaterialTheme.typography.labelSmall,
                            color = DlxTextSecondary,
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                DlxMetricTile(
                    label = "#2 RUNNER-UP",
                    value = "${result.runnerUpTeam} (${result.runnerUpPoints} pts)",
                    accentColor = DlxTextSecondary,
                    modifier = Modifier.weight(1f),
                )
                DlxMetricTile(
                    label = "#3 THIRD PLACE",
                    value = "${result.thirdPlaceTeam} (${result.thirdPlacePoints} pts)",
                    accentColor = DlxTextSecondary,
                    modifier = Modifier.weight(1f),
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
            DlxGoldDivider()
            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = Icons.Filled.MilitaryTech,
                    contentDescription = "Tournament MVP",
                    tint = DlxGold,
                    modifier = Modifier.size(20.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "MVP: ${result.mvpIgn} [${result.mvpTeamTag}] • ${result.mvpKills} Eliminations",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Surface(
                color = DlxSurfaceElevated,
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = result.formatNote,
                    style = MaterialTheme.typography.bodySmall,
                    color = DlxTextMuted,
                    modifier = Modifier.padding(10.dp),
                )
            }
        }
    }
}
