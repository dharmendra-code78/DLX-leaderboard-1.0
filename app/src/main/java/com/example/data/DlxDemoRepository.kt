package com.example.data

import com.example.model.Announcement
import com.example.model.AnnouncementCategory
import com.example.model.ChampionRushConfig
import com.example.model.CompletedTournamentResult
import com.example.model.GameMode
import com.example.model.MatchPerformance
import com.example.model.ScheduleStage
import com.example.model.SocialChannel
import com.example.model.TeamStanding
import com.example.model.Tournament
import com.example.model.TournamentStatus

/**
 * Phase 1 Demo Repository.
 * All records are explicitly labeled DEMO and computed deterministically from match records
 * using the DLX Champion Rush custom scoring engine.
 */
object DlxDemoRepository {

    val championRushConfig = ChampionRushConfig()

    private data class RawMatchInput(
        val matchNumber: Int,
        val mapName: String,
        val placement: Int,
        val kills: Int,
    )

    private data class RawTeamEntry(
        val id: String,
        val name: String,
        val tag: String,
        val matches: List<RawMatchInput>,
    )

    fun calculateStandings(
        config: ChampionRushConfig = championRushConfig,
    ): List<TeamStanding> {
        val rawTeams = listOf(
            RawTeamEntry(
                id = "t1",
                name = "DLX Apex Predators",
                tag = "DLX-A",
                matches = listOf(
                    RawMatchInput(1, "Bermuda", 1, 14),
                    RawMatchInput(2, "Purgatory", 3, 9),
                    RawMatchInput(3, "Kalahari", 2, 11),
                    RawMatchInput(4, "Alpine", 1, 12),
                    RawMatchInput(5, "Nexterra", 4, 8),
                ),
            ),
            RawTeamEntry(
                id = "t2",
                name = "Garuda Strike India",
                tag = "GSI",
                matches = listOf(
                    RawMatchInput(1, "Bermuda", 2, 10),
                    RawMatchInput(2, "Purgatory", 1, 13),
                    RawMatchInput(3, "Kalahari", 3, 8),
                    RawMatchInput(4, "Alpine", 5, 7),
                    RawMatchInput(5, "Nexterra", 1, 14),
                ),
            ),
            RawTeamEntry(
                id = "t3",
                name = "Valkyrie Vanguard",
                tag = "VKV",
                matches = listOf(
                    RawMatchInput(1, "Bermuda", 4, 8),
                    RawMatchInput(2, "Purgatory", 2, 10),
                    RawMatchInput(3, "Kalahari", 1, 12),
                    RawMatchInput(4, "Alpine", 2, 9),
                    RawMatchInput(5, "Nexterra", 6, 5),
                ),
            ),
            RawTeamEntry(
                id = "t4",
                name = "Shadow Protocol FF",
                tag = "SHP",
                matches = listOf(
                    RawMatchInput(1, "Bermuda", 3, 7),
                    RawMatchInput(2, "Purgatory", 5, 6),
                    RawMatchInput(3, "Kalahari", 4, 9),
                    RawMatchInput(4, "Alpine", 3, 8),
                    RawMatchInput(5, "Nexterra", 2, 10),
                ),
            ),
            RawTeamEntry(
                id = "t5",
                name = "Deccan Raiders",
                tag = "DCR",
                matches = listOf(
                    RawMatchInput(1, "Bermuda", 5, 6),
                    RawMatchInput(2, "Purgatory", 4, 8),
                    RawMatchInput(3, "Kalahari", 6, 5),
                    RawMatchInput(4, "Alpine", 4, 9),
                    RawMatchInput(5, "Nexterra", 3, 8),
                ),
            ),
            RawTeamEntry(
                id = "t6",
                name = "Saffron Syndicate",
                tag = "SFS",
                matches = listOf(
                    RawMatchInput(1, "Bermuda", 6, 5),
                    RawMatchInput(2, "Purgatory", 7, 4),
                    RawMatchInput(3, "Kalahari", 5, 7),
                    RawMatchInput(4, "Alpine", 6, 6),
                    RawMatchInput(5, "Nexterra", 5, 7),
                ),
            ),
            RawTeamEntry(
                id = "t7",
                name = "Kalinga Royals",
                tag = "KLR",
                matches = listOf(
                    RawMatchInput(1, "Bermuda", 7, 4),
                    RawMatchInput(2, "Purgatory", 6, 5),
                    RawMatchInput(3, "Kalahari", 8, 4),
                    RawMatchInput(4, "Alpine", 7, 6),
                    RawMatchInput(5, "Nexterra", 7, 5),
                ),
            ),
            RawTeamEntry(
                id = "t8",
                name = "Bengal Blitz",
                tag = "BGB",
                matches = listOf(
                    RawMatchInput(1, "Bermuda", 8, 4),
                    RawMatchInput(2, "Purgatory", 8, 5),
                    RawMatchInput(3, "Kalahari", 7, 5),
                    RawMatchInput(4, "Alpine", 9, 3),
                    RawMatchInput(5, "Nexterra", 8, 4),
                ),
            ),
            RawTeamEntry(
                id = "t9",
                name = "Maratha Mavericks",
                tag = "MRM",
                matches = listOf(
                    RawMatchInput(1, "Bermuda", 9, 3),
                    RawMatchInput(2, "Purgatory", 9, 4),
                    RawMatchInput(3, "Kalahari", 9, 4),
                    RawMatchInput(4, "Alpine", 8, 5),
                    RawMatchInput(5, "Nexterra", 9, 3),
                ),
            ),
            RawTeamEntry(
                id = "t10",
                name = "Aravalli Outlaws",
                tag = "AVL",
                matches = listOf(
                    RawMatchInput(1, "Bermuda", 10, 2),
                    RawMatchInput(2, "Purgatory", 11, 2),
                    RawMatchInput(3, "Kalahari", 10, 3),
                    RawMatchInput(4, "Alpine", 10, 2),
                    RawMatchInput(5, "Nexterra", 10, 4),
                ),
            ),
            RawTeamEntry(
                id = "t11",
                name = "Godavari Gladiators",
                tag = "GDG",
                matches = listOf(
                    RawMatchInput(1, "Bermuda", 11, 2),
                    RawMatchInput(2, "Purgatory", 10, 3),
                    RawMatchInput(3, "Kalahari", 12, 1),
                    RawMatchInput(4, "Alpine", 11, 2),
                    RawMatchInput(5, "Nexterra", 11, 2),
                ),
            ),
            RawTeamEntry(
                id = "t12",
                name = "Malabar Phantoms",
                tag = "MLP",
                matches = listOf(
                    RawMatchInput(1, "Bermuda", 12, 1),
                    RawMatchInput(2, "Purgatory", 12, 1),
                    RawMatchInput(3, "Kalahari", 11, 2),
                    RawMatchInput(4, "Alpine", 12, 1),
                    RawMatchInput(5, "Nexterra", 12, 2),
                ),
            ),
        )

        val computed = rawTeams.map { team ->
            var cumulativeBeforeMatch = 0
            var wonViaRush = false
            val performances = team.matches.sortedBy { it.matchNumber }.map { raw ->
                val placePts = config.placementPoints[raw.placement] ?: 0
                val killPts = raw.kills * config.killPointsPerKill
                val matchTotal = placePts + killPts
                val isBooyah = raw.placement == 1
                // Eligible if cumulative points before this match already reached target
                if (cumulativeBeforeMatch >= config.targetPoints && isBooyah) {
                    wonViaRush = true
                }
                cumulativeBeforeMatch += matchTotal
                MatchPerformance(
                    matchNumber = raw.matchNumber,
                    mapName = raw.mapName,
                    placement = raw.placement,
                    kills = raw.kills,
                    placementPoints = placePts,
                    killPoints = killPts,
                    totalPoints = matchTotal,
                    isBooyah = isBooyah,
                )
            }

            val totalKills = performances.sumOf { it.kills }
            val totalPlacementPts = performances.sumOf { it.placementPoints }
            val totalPts = performances.sumOf { it.totalPoints }
            val booyahs = performances.count { it.isBooyah }
            val bestPlacement = performances.minOfOrNull { it.placement } ?: 12

            TeamStanding(
                teamId = team.id,
                teamName = team.name,
                teamTag = team.tag,
                matchesPlayed = performances.size,
                matchHistory = performances,
                totalKills = totalKills,
                totalPlacementPoints = totalPlacementPts,
                totalPoints = totalPts,
                booyahs = booyahs,
                bestPlacement = bestPlacement,
                isChampionRushEligible = totalPts >= config.targetPoints,
                hasWonChampionRush = wonViaRush,
            )
        }

        // Transparent DLX tie-break order: Champion Rush Win -> Total Points -> Booyahs -> Total Kills -> Best Placement
        val sorted = computed.sortedWith(
            compareByDescending<TeamStanding> { it.hasWonChampionRush }
                .thenByDescending { it.totalPoints }
                .thenByDescending { it.booyahs }
                .thenByDescending { it.totalKills }
                .thenBy { it.bestPlacement },
        )

        return sorted.mapIndexed { index, team -> team.copy(rank = index + 1) }
    }

    val demoAnnouncements: List<Announcement> = listOf(
        Announcement(
            id = "ann_1",
            title = "DLX Champion Rush Cup • Match 5 Complete",
            message = "Both DLX Apex Predators (91 pts) and Garuda Strike India (90 pts) have crossed the 80-point Champion Rush threshold. Match 6 goes live at 8:30 PM IST.",
            category = AnnouncementCategory.TOURNAMENT,
            publishedLabel = "DEMO • Today, 7:45 PM IST",
            isPinned = true,
        ),
        Announcement(
            id = "ann_2",
            title = "DLX Custom Format Transparency Notice",
            message = "DLX Champion Rush (80-pt target + Booyah win condition) is an independent DLX custom tournament format created for community competition and is not affiliated with official Garena/FFWS rules.",
            category = AnnouncementCategory.FORMAT,
            publishedLabel = "DEMO • Updated Dec 2026",
            isPinned = false,
        ),
        Announcement(
            id = "ann_3",
            title = "Season 5 Squad Trials & Scrims Open Soon",
            message = "Player profiles, squad registration, and Google Sign-In verification will launch in Phase 2–4 when our cloud backend connects.",
            category = AnnouncementCategory.COMMUNITY,
            publishedLabel = "DEMO • Dec 2026",
            isPinned = false,
        ),
    )

    val demoTournaments: List<Tournament> = listOf(
        Tournament(
            id = "dlx_cr_s4",
            title = "DLX Champion Rush Cup — Season 4",
            subtitle = "12 Invited & Qualifier Squads • 80-Pt Rush Finals",
            description = "Our flagship Free Fire India community championship featuring the high-stakes DLX Champion Rush custom scoring format. Teams race to 80 cumulative points to unlock Booyah win eligibility.",
            gameMode = GameMode.SQUAD,
            status = TournamentStatus.ONGOING,
            registrationStatus = "Finals In Progress (12/12 Squads Locked)",
            registrationWindow = "Closed Nov 28, 2026",
            tournamentDate = "Dec 01 – Dec 03, 2026 • 7:00 PM IST",
            maxTeams = 12,
            registeredTeams = 12,
            entryFeeInr = 0,
            prizePoolInr = 25000,
            scoringFormatName = "DLX Custom Format • Champion Rush (80 Pts + Booyah)",
            isCustomFormat = true,
            rules = listOf(
                "Mobile devices only. Emulators, triggers, and third-party scripts result in instant disqualification.",
                "All 4 active roster players must match the registered Free Fire UIDs.",
                "DLX Custom Format: 1 pt per kill + Rank 1 (12) down to Rank 10 (1), Ranks 11–12 (0).",
                "Champion Rush Eligibility starts at 80+ cumulative points; next Booyah wins the cup.",
                "Max 8 matches. Fallback winner is highest total points if no eligible team claims a Booyah.",
                "Room ID & password are shared privately inside the verified Admin/Captain portal only.",
            ),
            schedule = listOf(
                ScheduleStage("Matches 1–3 (Bermuda, Purgatory, Kalahari)", "Dec 01 • 7:00 PM IST", "Completed • Scores verified"),
                ScheduleStage("Matches 4–5 (Alpine, Nexterra)", "Dec 02 • 7:00 PM IST", "Completed • 2 squads now Rush Eligible"),
                ScheduleStage("Matches 6–8 (Champion Rush Decider)", "Dec 03 • 8:30 PM IST", "Upcoming • Live scoreboard updates"),
            ),
        ),
        Tournament(
            id = "dlx_winter_open",
            title = "DLX Winter Scrims Open #12",
            subtitle = "Community Open Qualifiers • 48 Squads",
            description = "Fast-paced weekend Free Fire India community qualifier built for rising squads to test rotations, IGL calls, and clash mechanics before entering the DLX Pro Lobby.",
            gameMode = GameMode.SQUAD,
            status = TournamentStatus.UPCOMING,
            registrationStatus = "Preview Only (Live Registration opens in Phase 4)",
            registrationWindow = "Dec 06 – Dec 12, 2026",
            tournamentDate = "Dec 14, 2026 • 6:30 PM IST",
            maxTeams = 48,
            registeredTeams = 31,
            entryFeeInr = 200,
            prizePoolInr = 12000,
            scoringFormatName = "DLX Custom Format • 4-Lobby Qualifier + 12-Team Rush",
            isCustomFormat = true,
            rules = listOf(
                "Squad captain must submit 4 primary player IGNs + Free Fire UIDs and 1 optional substitute.",
                "No duplicate UID entries across multiple squads in the same qualifier.",
                "Top 3 teams from each of the 4 qualifier lobbies advance to the 12-team Sunday Rush Final.",
                "Fair play POV recording may be requested by DLX Marshals after any match.",
            ),
            schedule = listOf(
                ScheduleStage("Registration Window", "Dec 06 – Dec 12, 2026", "Captain form & UID checks (Phase 4)"),
                ScheduleStage("Qualifier Lobbies A–D", "Dec 14 • 6:30 PM IST", "3 matches per lobby"),
                ScheduleStage("Grand Final Lobby", "Dec 15 • 7:30 PM IST", "Top 12 squads • DLX Champion Rush"),
            ),
        ),
        Tournament(
            id = "dlx_duo_brawl",
            title = "DLX Midnight Duo Showdown",
            subtitle = "24 Duos • High-Kill Aggression Format",
            description = "Tactical duo action across Bermuda and Kalahari focused on early drop control and mid-zone third-party discipline.",
            gameMode = GameMode.DUO,
            status = TournamentStatus.UPCOMING,
            registrationStatus = "Opening Soon (Phase 4 Backend)",
            registrationWindow = "Dec 16 – Dec 20, 2026",
            tournamentDate = "Dec 21, 2026 • 9:00 PM IST",
            maxTeams = 24,
            registeredTeams = 0,
            entryFeeInr = 100,
            prizePoolInr = 6000,
            scoringFormatName = "DLX Custom Format • Standard Points (6 Matches)",
            isCustomFormat = true,
            rules = listOf(
                "2 players per team; level 40+ Free Fire account required.",
                "Tie-breaker order: Booyahs, Total Kills, Best Single Match Placement.",
            ),
            schedule = listOf(
                ScheduleStage("Lobby Check-In", "Dec 21 • 8:40 PM IST", "Private room credentials for verified duos"),
                ScheduleStage("6-Match Series", "Dec 21 • 9:00 PM IST", "Bermuda, Purgatory, Kalahari rotation"),
            ),
        ),
        Tournament(
            id = "dlx_diwali_inv",
            title = "DLX Diwali Invaders Invitational",
            subtitle = "Season 3 Championship • Completed",
            description = "Twelve premier Indian community rosters battled through 7 intense matches before DLX Apex Predators closed out the Champion Rush on Nexterra.",
            gameMode = GameMode.SQUAD,
            status = TournamentStatus.COMPLETED,
            registrationStatus = "Completed • Official Results Published",
            registrationWindow = "Closed Nov 02, 2026",
            tournamentDate = "Nov 05 – Nov 07, 2026",
            maxTeams = 12,
            registeredTeams = 12,
            entryFeeInr = 0,
            prizePoolInr = 30000,
            scoringFormatName = "DLX Custom Format • Champion Rush (80 Pts + Booyah)",
            isCustomFormat = true,
            rules = listOf(
                "Completed under DLX Custom Champion Rush Format (Target: 80 pts).",
                "All match points and tie-breaks audited by DLX Owner & Staff.",
            ),
            schedule = listOf(
                ScheduleStage("Matchday 1 & 2", "Nov 05–06, 2026", "6 matches completed"),
                ScheduleStage("Champion Rush Climax (Match 7)", "Nov 07, 2026", "DLX Apex Predators claimed Booyah at 86+ pts"),
            ),
            championTeam = "DLX Apex Predators",
        ),
    )

    val demoResults: List<CompletedTournamentResult> = listOf(
        CompletedTournamentResult(
            id = "res_diwali",
            tournamentTitle = "DLX Diwali Invaders Invitational (S3)",
            completedDate = "Nov 07, 2026",
            modeLabel = "Free Fire • Squad (12 Teams)",
            totalTeams = 12,
            prizePoolInr = 30000,
            championTeam = "DLX Apex Predators",
            championTag = "DLX-A",
            championPoints = 109,
            championBooyahs = 3,
            runnerUpTeam = "Garuda Strike India",
            runnerUpPoints = 96,
            thirdPlaceTeam = "Valkyrie Vanguard",
            thirdPlacePoints = 84,
            mvpIgn = "DLX•RYUK",
            mvpTeamTag = "DLX-A",
            mvpKills = 28,
            formatNote = "Won in Match 7 via DLX Custom Champion Rush rule (80+ pts followed by Booyah).",
        ),
        CompletedTournamentResult(
            id = "res_monsoon",
            tournamentTitle = "DLX Monsoon Clash Cup",
            completedDate = "Oct 18, 2026",
            modeLabel = "Free Fire • Squad (12 Teams)",
            totalTeams = 12,
            prizePoolInr = 15000,
            championTeam = "Garuda Strike India",
            championTag = "GSI",
            championPoints = 102,
            championBooyahs = 2,
            runnerUpTeam = "Shadow Protocol FF",
            runnerUpPoints = 94,
            thirdPlaceTeam = "DLX Apex Predators",
            thirdPlacePoints = 89,
            mvpIgn = "GSI•KIRA",
            mvpTeamTag = "GSI",
            mvpKills = 24,
            formatNote = "Won in Match 8 via DLX Custom Champion Rush fallback rule (highest cumulative points).",
        ),
    )

    val officialSocials: List<SocialChannel> = listOf(
        SocialChannel("Discord", "discord.gg/dlx-esports", "Scrim lobbies, rulebook updates & captain announcements"),
        SocialChannel("YouTube", "@DangerLegendXEsports", "Live finals broadcasts, match highlights & MVP reels"),
        SocialChannel("Instagram", "@dlx.esports.in", "Tournament posters, standings cards & roster drops"),
        SocialChannel("Email", "ops@dlxesports.in", "Sponsor inquiries, brand partnerships & community support"),
    )
}
