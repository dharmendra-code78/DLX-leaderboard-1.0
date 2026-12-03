package com.example.ui.screens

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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.Tournament
import com.example.ui.DlxUiState
import com.example.ui.TournamentFilter
import com.example.ui.components.DlxCustomFormatBadge
import com.example.ui.components.DlxDemoBanner
import com.example.ui.components.DlxEmptyState
import com.example.ui.components.DlxGoldDivider
import com.example.ui.components.DlxMetricTile
import com.example.ui.components.DlxSectionHeader
import com.example.ui.components.DlxStatusBadge
import com.example.ui.components.formatInr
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
fun TournamentsScreen(
    uiState: DlxUiState,
    onSelectFilter: (TournamentFilter) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onToggleDemoData: (Boolean) -> Unit,
    onOpenTournamentDetail: (String) -> Unit,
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
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item {
                DlxDemoBanner(
                    isDemoVisible = uiState.showDemoData,
                    onToggleDemoData = onToggleDemoData,
                )
            }

            item {
                DlxSectionHeader(
                    title = "DLX Tournaments",
                    subtitle = "Upcoming, live & completed Free Fire India events",
                )
            }

            item {
                OutlinedTextField(
                    value = uiState.tournamentSearchQuery,
                    onValueChange = onSearchQueryChange,
                    placeholder = { Text("Search tournament name or mode...") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = "Search tournaments",
                            tint = DlxGold,
                        )
                    },
                    trailingIcon = {
                        if (uiState.tournamentSearchQuery.isNotEmpty()) {
                            IconButton(onClick = { onSearchQueryChange("") }) {
                                Icon(
                                    imageVector = Icons.Outlined.Close,
                                    contentDescription = "Clear search",
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = DlxGold,
                        unfocusedBorderColor = DlxOutline,
                        focusedContainerColor = DlxSurface,
                        unfocusedContainerColor = DlxSurface,
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("tournament_search_input"),
                )
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    TournamentFilter.entries.forEach { filter ->
                        val selected = uiState.selectedTournamentFilter == filter
                        FilterChip(
                            selected = selected,
                            onClick = { onSelectFilter(filter) },
                            label = { Text(filter.label) },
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
                            modifier = Modifier.testTag("filter_${filter.name.lowercase()}"),
                        )
                    }
                }
            }

            if (uiState.filteredTournaments.isEmpty()) {
                item {
                    DlxEmptyState(
                        icon = Icons.Filled.SportsEsports,
                        title = if (uiState.showDemoData) "No Matching Tournaments" else "No Tournaments Loaded",
                        message = if (uiState.showDemoData) {
                            "Try clearing your search or switching the status filter."
                        } else {
                            "Demo content is cleared. Restore demo events or connect your cloud database in Phase 2–4."
                        },
                        actionLabel = if (!uiState.showDemoData) "Restore Demo Data" else null,
                        onActionClick = if (!uiState.showDemoData) {
                            { onToggleDemoData(true) }
                        } else null,
                    )
                }
            } else {
                items(uiState.filteredTournaments, key = { it.id }) { tournament ->
                    TournamentListCard(
                        tournament = tournament,
                        onClick = { onOpenTournamentDetail(tournament.id) },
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
private fun TournamentListCard(
    tournament: Tournament,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("tournament_card_${tournament.id}"),
        colors = CardDefaults.cardColors(containerColor = DlxSurface),
        border = BorderStroke(
            width = 1.dp,
            color = if (tournament.status.name == "ONGOING") DlxOutlineGold else DlxOutline,
        ),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                DlxStatusBadge(status = tournament.status)
                if (tournament.isCustomFormat) {
                    DlxCustomFormatBadge(label = "DLX CUSTOM")
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = tournament.title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = tournament.gameMode.label,
                style = MaterialTheme.typography.labelLarge,
                color = DlxGoldBright,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = tournament.description,
                style = MaterialTheme.typography.bodyMedium,
                color = DlxTextSecondary,
            )
            Spacer(modifier = Modifier.height(12.dp))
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
                    label = "ENTRY",
                    value = formatInr(tournament.entryFeeInr),
                    accentColor = DlxTextSecondary,
                    modifier = Modifier.weight(1f),
                )
                DlxMetricTile(
                    label = "SLOTS",
                    value = "${tournament.registeredTeams}/${tournament.maxTeams}",
                    accentColor = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f),
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            DlxGoldDivider()
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f),
                ) {
                    Icon(
                        imageVector = Icons.Filled.CalendarToday,
                        contentDescription = null,
                        tint = DlxTextMuted,
                        modifier = Modifier.size(14.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = tournament.tournamentDate,
                        style = MaterialTheme.typography.bodySmall,
                        color = DlxTextMuted,
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Details",
                        style = MaterialTheme.typography.labelLarge,
                        color = DlxGold,
                        fontWeight = FontWeight.Bold,
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = DlxGold,
                        modifier = Modifier.size(16.dp),
                    )
                }
            }
        }
    }
}
