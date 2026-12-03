package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.Tournament
import com.example.model.TournamentStatus
import com.example.ui.components.DlxCustomFormatBadge
import com.example.ui.components.DlxEmptyState
import com.example.ui.components.DlxGoldDivider
import com.example.ui.components.DlxMetricTile
import com.example.ui.components.DlxSectionHeader
import com.example.ui.components.DlxStatusBadge
import com.example.ui.components.formatInr
import com.example.ui.theme.DlxGold
import com.example.ui.theme.DlxGoldBright
import com.example.ui.theme.DlxGoldContainer
import com.example.ui.theme.DlxOnGold
import com.example.ui.theme.DlxOutline
import com.example.ui.theme.DlxOutlineGold
import com.example.ui.theme.DlxSurface
import com.example.ui.theme.DlxSurfaceElevated
import com.example.ui.theme.DlxTextMuted
import com.example.ui.theme.DlxTextSecondary

@Composable
fun TournamentDetailScreen(
    tournament: Tournament?,
    onNavigateBack: () -> Unit,
    onOpenScoreboard: () -> Unit,
    onOpenResults: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        if (tournament == null) {
            Column(
                modifier = Modifier
                    .widthIn(max = 840.dp)
                    .fillMaxSize()
                    .padding(16.dp),
            ) {
                IconButton(onClick = onNavigateBack, modifier = Modifier.testTag("detail_back_button")) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(id = R.string.cd_back),
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                DlxEmptyState(
                    icon = Icons.Filled.Lock,
                    title = "Tournament Unavailable",
                    message = "This tournament record is not currently loaded. Return to Events or restore demo content.",
                )
            }
            return
        }

        LazyColumn(
            modifier = Modifier
                .widthIn(max = 840.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    IconButton(
                        onClick = onNavigateBack,
                        modifier = Modifier.testTag("detail_back_button"),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(id = R.string.cd_back),
                            tint = DlxGoldBright,
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Tournament Details",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                }
            }

            item {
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
                            DlxStatusBadge(status = tournament.status)
                            if (tournament.isCustomFormat) {
                                DlxCustomFormatBadge(label = "DLX CUSTOM FORMAT")
                            }
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = tournament.title,
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${tournament.gameMode.label} • ${tournament.tournamentDate}",
                            style = MaterialTheme.typography.labelLarge,
                            color = DlxGoldBright,
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = tournament.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = DlxTextSecondary,
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            DlxMetricTile(
                                label = "PRIZE POOL",
                                value = formatInr(tournament.prizePoolInr),
                                modifier = Modifier.weight(1f),
                            )
                            DlxMetricTile(
                                label = "ENTRY FEE",
                                value = formatInr(tournament.entryFeeInr),
                                accentColor = DlxTextSecondary,
                                modifier = Modifier.weight(1f),
                            )
                            DlxMetricTile(
                                label = "TEAMS",
                                value = "${tournament.registeredTeams}/${tournament.maxTeams}",
                                accentColor = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f),
                            )
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        Surface(
                            color = DlxSurfaceElevated,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, DlxOutline),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = "REGISTRATION STATUS",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = DlxTextMuted,
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = tournament.registrationStatus,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = DlxGoldBright,
                                    fontWeight = FontWeight.SemiBold,
                                )
                                Text(
                                    text = "Window: ${tournament.registrationWindow}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = DlxTextMuted,
                                )
                            }
                        }

                        if (tournament.status == TournamentStatus.ONGOING) {
                            Spacer(modifier = Modifier.height(14.dp))
                            Button(
                                onClick = onOpenScoreboard,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = DlxGold,
                                    contentColor = DlxOnGold,
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("detail_open_scoreboard_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Leaderboard,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Open Live Champion Rush Scoreboard")
                            }
                        } else if (tournament.status == TournamentStatus.COMPLETED) {
                            Spacer(modifier = Modifier.height(14.dp))
                            Button(
                                onClick = onOpenResults,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = DlxGold,
                                    contentColor = DlxOnGold,
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("detail_open_results_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.EmojiEvents,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("View Official Results & Champion")
                            }
                        }
                    }
                }
            }

            item {
                DlxSectionHeader(
                    title = "Scoring Format",
                    subtitle = tournament.scoringFormatName,
                )
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DlxSurfaceElevated),
                    border = BorderStroke(1.dp, DlxOutline),
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "Note: DLX Champion Rush is an independent DLX custom community format (not an official Garena or FFWS rulebook). Room ID & Password remain strictly private to authorized admins and verified squad captains.",
                            style = MaterialTheme.typography.bodySmall,
                            color = DlxTextSecondary,
                        )
                    }
                }
            }

            item {
                DlxSectionHeader(
                    title = "Match Schedule",
                    subtitle = "Planned stages & timings (IST)",
                )
            }

            itemsIndexed(tournament.schedule) { index, stage ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DlxSurface),
                    border = BorderStroke(1.dp, DlxOutline),
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Surface(
                            color = DlxGoldContainer,
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.size(36.dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Filled.Schedule,
                                    contentDescription = null,
                                    tint = DlxGoldBright,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "${index + 1}. ${stage.stageName}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = stage.dateAndTime,
                                style = MaterialTheme.typography.labelMedium,
                                color = DlxGold,
                            )
                            Text(
                                text = stage.detail,
                                style = MaterialTheme.typography.bodySmall,
                                color = DlxTextMuted,
                            )
                        }
                    }
                }
            }

            item {
                DlxSectionHeader(
                    title = "Tournament Rules",
                    subtitle = "Fair play & eligibility guidelines",
                )
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DlxSurface),
                    border = BorderStroke(1.dp, DlxOutline),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        tournament.rules.forEachIndexed { idx, rule ->
                            if (idx > 0) DlxGoldDivider()
                            Row(verticalAlignment = Alignment.Top) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = null,
                                    tint = DlxGold,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(16.dp),
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = rule,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = DlxTextSecondary,
                                )
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}
