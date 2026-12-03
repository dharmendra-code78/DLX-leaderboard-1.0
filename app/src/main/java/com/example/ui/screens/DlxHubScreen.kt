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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.DlxUiState
import com.example.ui.components.DlxDemoBanner
import com.example.ui.components.DlxGoldDivider
import com.example.ui.components.DlxSectionHeader
import com.example.ui.theme.DlxCrimsonLive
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
fun DlxHubScreen(
    uiState: DlxUiState,
    onToggleDemoData: (Boolean) -> Unit,
    onUpdateName: (String) -> Unit,
    onUpdateHandle: (String) -> Unit,
    onUpdateMessage: (String) -> Unit,
    onSubmitContact: () -> Unit,
    onDismissConfirmation: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (uiState.contactForm.showConfirmationDialog) {
        AlertDialog(
            onDismissRequest = onDismissConfirmation,
            containerColor = DlxSurfaceElevated,
            title = {
                Text(
                    text = "Inquiry Preview Checked",
                    color = DlxGoldBright,
                    style = MaterialTheme.typography.titleLarge,
                )
            },
            text = {
                Text(
                    text = "Your message from ${uiState.contactForm.name} passed Phase 1 form validation. Cloud message delivery will connect once the Phase 2 backend is provisioned.",
                    color = DlxTextSecondary,
                    style = MaterialTheme.typography.bodyMedium,
                )
            },
            confirmButton = {
                TextButton(
                    onClick = onDismissConfirmation,
                    modifier = Modifier.testTag("contact_dialog_ok"),
                ) {
                    Text("Got it", color = DlxGold)
                }
            },
        )
    }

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
                DlxSectionHeader(
                    title = "About DLX",
                    subtitle = stringResource(id = R.string.brand_tagline),
                )
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DlxSurface),
                    border = BorderStroke(1.dp, DlxOutlineGold),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                color = DlxGoldContainer,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.size(40.dp),
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Filled.Shield,
                                        contentDescription = null,
                                        tint = DlxGoldBright,
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = stringResource(id = R.string.brand_full_name),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.Bold,
                                )
                                Text(
                                    text = "Free Fire India Community Esports",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = DlxGold,
                                )
                            }
                        }
                        Text(
                            text = "DANGER LEGEND X ESPORTS (DLX) operates structured Free Fire India community tournaments, daily scrims, and competitive squad rosters with transparent scoring and zero-clutter team management.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = DlxTextSecondary,
                        )
                        DlxGoldDivider()
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Security,
                                contentDescription = null,
                                tint = DlxGold,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Privacy First: Room IDs, passwords, phone numbers, and internal INR financial records are never exposed publicly.",
                                style = MaterialTheme.typography.bodySmall,
                                color = DlxTextMuted,
                            )
                        }
                    }
                }
            }

            item {
                DlxSectionHeader(
                    title = "Official Links & Contact",
                    subtitle = "Reach DLX operations, marshals & sponsor desk",
                )
            }

            items(uiState.socials, key = { it.platform }) { social ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DlxSurfaceElevated),
                    border = BorderStroke(1.dp, DlxOutline),
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Public,
                            contentDescription = null,
                            tint = DlxGoldBright,
                            modifier = Modifier.size(22.dp),
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "${social.platform} • ${social.handle}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = social.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = DlxTextMuted,
                            )
                        }
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DlxSurface),
                    border = BorderStroke(1.dp, DlxOutline),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Text(
                            text = "Send a Message to DLX",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        OutlinedTextField(
                            value = uiState.contactForm.name,
                            onValueChange = onUpdateName,
                            label = { Text("Name or In-Game Name (IGN)") },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = DlxGold,
                                unfocusedBorderColor = DlxOutline,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("contact_name_input"),
                        )
                        OutlinedTextField(
                            value = uiState.contactForm.contactHandle,
                            onValueChange = onUpdateHandle,
                            label = { Text("Email or Discord Tag") },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = DlxGold,
                                unfocusedBorderColor = DlxOutline,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("contact_handle_input"),
                        )
                        OutlinedTextField(
                            value = uiState.contactForm.message,
                            onValueChange = onUpdateMessage,
                            label = { Text("Message (Scrims, Sponsor, Support)") },
                            minLines = 3,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = DlxGold,
                                unfocusedBorderColor = DlxOutline,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("contact_message_input"),
                        )
                        if (uiState.contactForm.errorText != null) {
                            Text(
                                text = uiState.contactForm.errorText,
                                style = MaterialTheme.typography.bodySmall,
                                color = DlxCrimsonLive,
                            )
                        }
                        Button(
                            onClick = onSubmitContact,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = DlxGold,
                                contentColor = DlxOnGold,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("contact_submit_button"),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Send,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Validate & Send Inquiry")
                        }
                    }
                }
            }

            item {
                DlxSectionHeader(
                    title = "Private Dashboard & Controls",
                    subtitle = "Phase 2–7 roadmap & demo state control",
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
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Show Phase 1 Demo Content",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Text(
                                    text = "Toggle off to inspect clean empty states across all screens.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = DlxTextMuted,
                                )
                            }
                            Switch(
                                checked = uiState.showDemoData,
                                onCheckedChange = onToggleDemoData,
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = DlxOnGold,
                                    checkedTrackColor = DlxGold,
                                ),
                                modifier = Modifier.testTag("hub_demo_switch"),
                            )
                        }

                        DlxGoldDivider()

                        Row(verticalAlignment = Alignment.Top) {
                            Icon(
                                imageVector = Icons.Filled.AdminPanelSettings,
                                contentDescription = null,
                                tint = DlxGoldBright,
                                modifier = Modifier.size(20.dp),
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "Protected Roles (Coming in Phase 2)",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Text(
                                    text = "OWNER • ADMIN • STAFF • PLAYER\nRequires cloud database & Google Sign-In provisioning in Phase 2 before unlocking private admin tools.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = DlxTextMuted,
                                )
                            }
                        }

                        Row(verticalAlignment = Alignment.Top) {
                            Icon(
                                imageVector = Icons.Filled.Groups,
                                contentDescription = null,
                                tint = DlxGold,
                                modifier = Modifier.size(20.dp),
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "Upcoming Phases (3–7)",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Text(
                                    text = "Player & Team rosters, Tournament registrations, Match & Room credentials, INR Accounts & Prize Ledger, Sponsors, Announcements & CSV Reports.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = DlxTextMuted,
                                )
                            }
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Lock,
                                contentDescription = null,
                                tint = DlxTextMuted,
                                modifier = Modifier.size(16.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Phase 1 is intentionally public-only with zero fake admin bypasses.",
                                style = MaterialTheme.typography.labelSmall,
                                color = DlxTextMuted,
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}
