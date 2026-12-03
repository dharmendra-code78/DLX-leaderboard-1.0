package com.example.model

enum class TournamentStatus(val label: String) {
    ONGOING("LIVE"),
    UPCOMING("UPCOMING"),
    COMPLETED("COMPLETED"),
}

enum class GameMode(val label: String) {
    SQUAD("Free Fire • Squad (4v4)"),
    DUO("Free Fire • Duo"),
    SOLO("Free Fire • Solo"),
}

enum class AnnouncementCategory(val label: String) {
    TOURNAMENT("Tournament"),
    FORMAT("Rules & Format"),
    COMMUNITY("Community"),
}

data class ScheduleStage(
    val stageName: String,
    val dateAndTime: String,
    val detail: String,
)

data class Tournament(
    val id: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val gameMode: GameMode,
    val status: TournamentStatus,
    val registrationStatus: String,
    val registrationWindow: String,
    val tournamentDate: String,
    val maxTeams: Int,
    val registeredTeams: Int,
    val entryFeeInr: Int,
    val prizePoolInr: Int,
    val scoringFormatName: String,
    val isCustomFormat: Boolean,
    val rules: List<String>,
    val schedule: List<ScheduleStage>,
    val championTeam: String? = null,
    val isDemo: Boolean = true,
)

data class Announcement(
    val id: String,
    val title: String,
    val message: String,
    val category: AnnouncementCategory,
    val publishedLabel: String,
    val isPinned: Boolean = false,
    val isDemo: Boolean = true,
)

data class ChampionRushConfig(
    val formatLabel: String = "DLX Custom Format • Champion Rush",
    val teamsCount: Int = 12,
    val targetPoints: Int = 80,
    val maxMatches: Int = 8,
    val killPointsPerKill: Int = 1,
    val placementPoints: Map<Int, Int> = mapOf(
        1 to 12,
        2 to 9,
        3 to 8,
        4 to 7,
        5 to 6,
        6 to 5,
        7 to 4,
        8 to 3,
        9 to 2,
        10 to 1,
        11 to 0,
        12 to 0,
    ),
    val winCondition: String = "Reach 80+ cumulative points to become Champion Rush Eligible, then secure a Booyah! in a subsequent match.",
    val fallbackRule: String = "If no eligible team secures a Booyah by Match 8, the team with the highest cumulative points wins.",
    val tieBreakOrder: String = "1. Most Booyahs  •  2. Total Kills  •  3. Best Single Placement",
)

data class MatchPerformance(
    val matchNumber: Int,
    val mapName: String,
    val placement: Int,
    val kills: Int,
    val placementPoints: Int,
    val killPoints: Int,
    val totalPoints: Int,
    val isBooyah: Boolean,
)

data class TeamStanding(
    val teamId: String,
    val teamName: String,
    val teamTag: String,
    val matchesPlayed: Int,
    val matchHistory: List<MatchPerformance>,
    val totalKills: Int,
    val totalPlacementPoints: Int,
    val totalPoints: Int,
    val booyahs: Int,
    val bestPlacement: Int,
    val isChampionRushEligible: Boolean,
    val hasWonChampionRush: Boolean,
    val rank: Int = 0,
)

data class CompletedTournamentResult(
    val id: String,
    val tournamentTitle: String,
    val completedDate: String,
    val modeLabel: String,
    val totalTeams: Int,
    val prizePoolInr: Int,
    val championTeam: String,
    val championTag: String,
    val championPoints: Int,
    val championBooyahs: Int,
    val runnerUpTeam: String,
    val runnerUpPoints: Int,
    val thirdPlaceTeam: String,
    val thirdPlacePoints: Int,
    val mvpIgn: String,
    val mvpTeamTag: String,
    val mvpKills: Int,
    val formatNote: String,
    val isDemo: Boolean = true,
)

data class SocialChannel(
    val platform: String,
    val handle: String,
    val description: String,
)
