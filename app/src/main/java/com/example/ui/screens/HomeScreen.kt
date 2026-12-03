package com.example.ui.screens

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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.PushPin
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.Announcement
import com.example.model.Tournament
import com.example.ui.DlxUiState
import com.example.ui.components.DlxCustomFormatBadge
import com.example.ui.components.DlxDemoBanner
import com.example.ui.components.DlxEmptyState
import com.example.ui.components.DlxMetricTile
import com.example.ui.components.DlxSectionHeader
import com.example.ui.components.DlxStatusBadge
import com.example.ui.components.formatInr
import com.example.ui.theme.DlxGold
import com.example.ui.theme.DlxGoldBright
import com.example.ui.theme.DlxGoldContainer
import com.example.ui.theme.DlxObsidian
import com.example.ui.theme.DlxOnGold
import com.example.ui.theme.DlxOutline
import com.example.ui.theme.DlxOutlineGold
import com.example.ui.theme.DlxSurface
import com.example.ui.theme.DlxSurfaceElevated
import com.example.ui.theme.DlxTextMuted
import com.example.ui.theme.DlxTextSecondary

@Composable
fun HomeScreen(
    uiState: DlxUiState,
    onToggleDemoData: (Boolean) -> Unit,
    onNavigateToTournaments: () -> Unit,
    onNavigateToTournamentDetail: (String) -> Unit,
    onNavigateToScoreboard: () -> Unit,
    onNavigateToResults: () -> Unit,
    onNavigateToHub: () -> Unit,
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
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            item {
                DlxDemoBanner(
                    isDemoVisible = uiState.showDemoData,
                    onToggleDemoData = onToggleDemoData,
                )
            }

            item {
                DlxHeroCard(
                    onExploreEvents = onNavigateToTournaments,
                    onOpenLiveScoreboard = onNavigateToScoreboard,
                )
            }

            item {
                QuickActionGrid(
                    onOpenEvents = onNavigateToTournaments,
                    onOpenLive = onNavigateToScoreboard,
                    onOpenResults = onNavigateToResults,
                    onOpenHub = onNavigateToHub,
                )
            }

            item {
                DlxSectionHeader(
                    title = "Featured Tournament",
                    subtitle = "Free Fire India • Live Competitive Action",
                    actionLabel = "All Events",
                    onActionClick = onNavigateToTournaments,
                    actionTestTag = "home_all_events_button",
                )
            }

            val featured = uiState.featuredTournament
            if (featured != null) {
                item {
                    FeaturedTournamentCard(
                        tournament = featured,
                        onOpenDetails = { onNavigateToTournamentDetail(featured.id) },
                        onOpenScoreboard = onNavigateToScoreboard,
                    )
                }
            } else {
                item {
                    DlxEmptyState(
                        icon = Icons.Filled.SportsEsports,
                        title = "No Demo Tournaments Displayed",
                        message = "Demo data is currently hidden. Restore sample tournaments or connect the Phase 2 backend to publish live events.",
                        actionLabel = "Restore Demo Data",
                        onActionClick = { onToggleDemoData(true) },
                    )
                }
            }

            item {
                DlxSectionHeader(
                    title = "Announcements",
                    subtitle = "Official DLX notices & format updates",
                )
            }

            if (uiState.announcements.isEmpty()) {
                item {
                    DlxEmptyState(
                        icon = Icons.Outlined.Campaign,
                        title = "No Announcements",
                        message = "Public announcements published by DLX Admins will appear here.",
                    )
                }
            } else {
                items(uiState.announcements, key = { it.id }) { announcement ->
                    AnnouncementCard(announcement = announcement)
                }
            }

            item {
                PhaseRoadmapCard(onOpenHub = onNavigateToHub)
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun DlxHeroCard(
    onExploreEvents: () -> Unit,
    onOpenLiveScoreboard: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = DlxSurface),
        border = BorderStroke(1.dp, DlxOutlineGold),
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(id = R.drawable.img_dlx_hero_banner),
                contentDescription = stringResource(id = R.string.cd_hero_banner),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp),
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                DlxObsidian.copy(alpha = 0.45f),
                                DlxObsidian.copy(alpha = 0.78f),
                                DlxObsidian.copy(alpha = 0.98f),
                            ),
                        ),
                    ),
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
            ) {
                Surface(
                    color = DlxGoldContainer.copy(alpha = 0.9f),
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, DlxGold.copy(alpha = 0.6f)),
                ) {
                    Text(
                        text = "DLX • FREE FIRE INDIA",
                        style = MaterialTheme.typography.labelSmall,
                        color = DlxGoldBright,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = stringResource(id = R.string.brand_full_name),
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(id = R.string.brand_tagline),
                    style = MaterialTheme.typography.labelLarge,
                    color = DlxGoldBright,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Community-driven Free Fire India tournaments, transparent Champion Rush scoring, and structured squad operations.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = DlxTextSecondary,
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Button(
                        onClick = onOpenLiveScoreboard,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DlxGold,
                            contentColor = DlxOnGold,
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("hero_live_scoreboard_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Leaderboard,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Live Standings")
                    }
                    OutlinedButton(
                        onClick = onExploreEvents,
                        border = BorderStroke(1.dp, DlxGold),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = DlxGoldBright),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("hero_tournaments_button"),
                    ) {
                        Text("Tournaments")
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickActionGrid(
    onOpenEvents: () -> Unit,
    onOpenLive: () -> Unit,
    onOpenResults: () -> Unit,
    onOpenHub: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            QuickTile(
                icon = Icons.Filled.SportsEsports,
                title = "Tournaments",
                subtitle = "Rules & schedules",
                onClick = onOpenEvents,
                testTag = "quick_tournaments",
                modifier = Modifier.weight(1f),
            )
            QuickTile(
                icon = Icons.Filled.Leaderboard,
                title = "Live Scoreboard",
                subtitle = "Champion Rush",
                onClick = onOpenLive,
                testTag = "quick_scoreboard",
                modifier = Modifier.weight(1f),
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            QuickTile(
                icon = Icons.Filled.EmojiEvents,
                title = "Results",
                subtitle = "Champions & MVPs",
                onClick = onOpenResults,
                testTag = "quick_results",
                modifier = Modifier.weight(1f),
            )
            QuickTile(
                icon = Icons.Filled.Campaign,
                title = "About & Contact",
                subtitle = "DLX org & socials",
                onClick = onOpenHub,
                testTag = "quick_about_contact",
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun QuickTile(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        color = DlxSurface,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, DlxOutline),
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                color = DlxGoldContainer,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.size(40.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = DlxGoldBright,
                        modifier = Modifier.size(22.dp),
                    )
                }
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = DlxTextMuted,
                )
            }
        }
    }
}

@Composable
private fun FeaturedTournamentCard(
    tournament: Tournament,
    onOpenDetails: () -> Unit,
    onOpenScoreboard: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpenDetails)
            .testTag("featured_tournament_card"),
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
                DlxCustomFormatBadge()
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = tournament.title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = tournament.subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = DlxGoldBright,
            )
            Spacer(modifier = Modifier.height(8.dp))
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
                    label = "TEAMS",
                    value = "${tournament.registeredTeams}/${tournament.maxTeams}",
                    accentColor = Color.White,
                    modifier = Modifier.weight(1f),
                )
                DlxMetricTile(
                    label = "ENTRY",
                    value = formatInr(tournament.entryFeeInr),
                    accentColor = DlxTextSecondary,
                    modifier = Modifier.weight(1f),
                )
            }
            Spacer(modifier = Modifier.height(14.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OutlinedButton(
                    onClick = onOpenDetails,
                    border = BorderStroke(1.dp, DlxOutline),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("featured_details_button"),
                ) {
                    Text("Rules & Schedule")
                }
                Button(
                    onClick = onOpenScoreboard,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DlxGold,
                        contentColor = DlxOnGold,
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("featured_scoreboard_button"),
                ) {
                    Text("View Scoreboard")
                }
            }
        }
    }
}

@Composable
private fun AnnouncementCard(announcement: Announcement) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DlxSurfaceElevated),
        border = BorderStroke(
            width = 1.dp,
            color = if (announcement.isPinned) DlxOutlineGold else DlxOutline,
        ),
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (announcement.isPinned) {
                        Icon(
                            imageVector = Icons.Outlined.PushPin,
                            contentDescription = "Pinned",
                            tint = DlxGoldBright,
                            modifier = Modifier.size(15.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                    }
                    Text(
                        text = announcement.category.label.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = DlxGold,
                        fontWeight = FontWeight.Bold,
                    )
                }
                Text(
                    text = announcement.publishedLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = DlxTextMuted,
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = announcement.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = announcement.message,
                style = MaterialTheme.typography.bodyMedium,
                color = DlxTextSecondary,
            )
        }
    }
}

@Composable
private fun PhaseRoadmapCard(onOpenHub: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpenHub)
            .testTag("phase_roadmap_card"),
        colors = CardDefaults.cardColors(containerColor = DlxSurface),
        border = BorderStroke(1.dp, DlxOutline),
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                color = DlxGoldContainer,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.size(44.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Filled.Lock,
                        contentDescription = null,
                        tint = DlxGoldBright,
                    )
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Management Dashboard (Phases 2–7)",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Owner/Admin/Staff/Player roles, private room credentials, INR ledger, and cloud sync unlock after backend setup in Phase 2.",
                    style = MaterialTheme.typography.bodySmall,
                    color = DlxTextMuted,
                )
            }
        }
    }
}
