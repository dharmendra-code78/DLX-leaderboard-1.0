package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Restore
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.TournamentStatus
import com.example.ui.theme.DlxCrimsonContainer
import com.example.ui.theme.DlxCrimsonLive
import com.example.ui.theme.DlxCyanContainer
import com.example.ui.theme.DlxCyanInfo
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

@Composable
fun DlxDemoBanner(
    isDemoVisible: Boolean,
    onToggleDemoData: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = DlxGoldContainer.copy(alpha = 0.72f),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, DlxOutlineGold),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f),
            ) {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = "Phase 1 Demo Notice",
                    tint = DlxGoldBright,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isDemoVisible) {
                        "PHASE 1 DEMO • Sample tournament & scoreboard data"
                    } else {
                        "DEMO DATA CLEARED • Connect backend in Phase 2"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = DlxGoldBright,
                    fontWeight = FontWeight.Medium,
                )
            }
            TextButton(
                onClick = { onToggleDemoData(!isDemoVisible) },
                modifier = Modifier.testTag("toggle_demo_data_button"),
            ) {
                Text(
                    text = if (isDemoVisible) "Clear Demo" else "Restore",
                    style = MaterialTheme.typography.labelLarge,
                    color = DlxGold,
                )
            }
        }
    }
}

@Composable
fun DlxStatusBadge(
    status: TournamentStatus,
    modifier: Modifier = Modifier,
) {
    val (bgColor, fgColor, showDot) = when (status) {
        TournamentStatus.ONGOING -> Triple(DlxCrimsonContainer, DlxCrimsonLive, true)
        TournamentStatus.UPCOMING -> Triple(DlxCyanContainer, DlxCyanInfo, false)
        TournamentStatus.COMPLETED -> Triple(DlxEmeraldContainer, DlxEmerald, false)
    }

    Surface(
        modifier = modifier,
        color = bgColor,
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, fgColor.copy(alpha = 0.45f)),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (showDot) {
                Box(
                    modifier = Modifier
                        .size(7.dp)
                        .clip(CircleShape)
                        .background(fgColor),
                )
                Spacer(modifier = Modifier.width(6.dp))
            }
            Text(
                text = status.label,
                style = MaterialTheme.typography.labelSmall,
                color = fgColor,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

@Composable
fun DlxCustomFormatBadge(
    label: String = "DLX CUSTOM FORMAT",
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        color = DlxGoldContainer,
        shape = RoundedCornerShape(6.dp),
        border = BorderStroke(1.dp, DlxGold.copy(alpha = 0.5f)),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Outlined.AutoAwesome,
                contentDescription = null,
                tint = DlxGoldBright,
                modifier = Modifier.size(13.dp),
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = DlxGoldBright,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

@Composable
fun DlxSectionHeader(
    title: String,
    subtitle: String? = null,
    actionLabel: String? = null,
    onActionClick: (() -> Unit)? = null,
    actionTestTag: String? = null,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .width(4.dp)
                        .height(18.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(DlxGold),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }
            if (!subtitle.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = DlxTextMuted,
                    modifier = Modifier.padding(start = 12.dp),
                )
            }
        }
        if (actionLabel != null && onActionClick != null) {
            TextButton(
                onClick = onActionClick,
                modifier = if (actionTestTag != null) Modifier.testTag(actionTestTag) else Modifier,
            ) {
                Text(
                    text = actionLabel,
                    style = MaterialTheme.typography.labelLarge,
                    color = DlxGold,
                )
            }
        }
    }
}

@Composable
fun DlxMetricTile(
    label: String,
    value: String,
    accentColor: Color = DlxGoldBright,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        color = DlxSurfaceElevated,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, DlxOutline),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = DlxTextMuted,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                color = accentColor,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

@Composable
fun DlxEmptyState(
    icon: ImageVector,
    title: String,
    message: String,
    actionLabel: String? = null,
    onActionClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DlxSurface),
        border = BorderStroke(1.dp, DlxOutline),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Surface(
                shape = CircleShape,
                color = DlxGoldContainer,
                modifier = Modifier.size(56.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = DlxGoldBright,
                        modifier = Modifier.size(28.dp),
                    )
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = DlxTextMuted,
                textAlign = TextAlign.Center,
            )
            if (actionLabel != null && onActionClick != null) {
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedButton(
                    onClick = onActionClick,
                    border = BorderStroke(1.dp, DlxGold),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = DlxGoldBright),
                    modifier = Modifier.testTag("empty_state_action_button"),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Restore,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(actionLabel)
                }
            }
        }
    }
}

@Composable
fun DlxGoldDivider(modifier: Modifier = Modifier) {
    HorizontalDivider(
        modifier = modifier,
        thickness = 1.dp,
        color = DlxOutline.copy(alpha = 0.7f),
    )
}

fun formatInr(amount: Int): String {
    return if (amount == 0) "Free Entry" else "₹%,d".format(amount)
}
