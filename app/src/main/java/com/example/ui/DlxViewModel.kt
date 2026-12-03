package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.data.DlxDemoRepository
import com.example.model.Announcement
import com.example.model.ChampionRushConfig
import com.example.model.CompletedTournamentResult
import com.example.model.SocialChannel
import com.example.model.TeamStanding
import com.example.model.Tournament
import com.example.model.TournamentStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class TournamentFilter(val label: String) {
    ALL("All"),
    ONGOING("Live"),
    UPCOMING("Upcoming"),
    COMPLETED("Completed"),
}

data class ContactFormState(
    val name: String = "",
    val contactHandle: String = "",
    val topic: String = "Tournament Inquiry",
    val message: String = "",
    val errorText: String? = null,
    val showConfirmationDialog: Boolean = false,
)

data class DlxUiState(
    val showDemoData: Boolean = true,
    val announcements: List<Announcement> = DlxDemoRepository.demoAnnouncements,
    val tournaments: List<Tournament> = DlxDemoRepository.demoTournaments,
    val standings: List<TeamStanding> = DlxDemoRepository.calculateStandings(),
    val results: List<CompletedTournamentResult> = DlxDemoRepository.demoResults,
    val championRushConfig: ChampionRushConfig = DlxDemoRepository.championRushConfig,
    val socials: List<SocialChannel> = DlxDemoRepository.officialSocials,
    val selectedTournamentFilter: TournamentFilter = TournamentFilter.ALL,
    val tournamentSearchQuery: String = "",
    val expandedTeamId: String? = "t1",
    val selectedMatchNumber: Int? = null,
    val showScoringRulesExpanded: Boolean = false,
    val contactForm: ContactFormState = ContactFormState(),
) {
    val filteredTournaments: List<Tournament>
        get() {
            val base = when (selectedTournamentFilter) {
                TournamentFilter.ALL -> tournaments
                TournamentFilter.ONGOING -> tournaments.filter { it.status == TournamentStatus.ONGOING }
                TournamentFilter.UPCOMING -> tournaments.filter { it.status == TournamentStatus.UPCOMING }
                TournamentFilter.COMPLETED -> tournaments.filter { it.status == TournamentStatus.COMPLETED }
            }
            val query = tournamentSearchQuery.trim()
            return if (query.isEmpty()) {
                base
            } else {
                base.filter {
                    it.title.contains(query, ignoreCase = true) ||
                        it.subtitle.contains(query, ignoreCase = true) ||
                        it.gameMode.label.contains(query, ignoreCase = true)
                }
            }
        }

    val featuredTournament: Tournament?
        get() = tournaments.firstOrNull { it.status == TournamentStatus.ONGOING } ?: tournaments.firstOrNull()
}

class DlxViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(DlxUiState())
    val uiState: StateFlow<DlxUiState> = _uiState.asStateFlow()

    fun setTournamentFilter(filter: TournamentFilter) {
        _uiState.update { it.copy(selectedTournamentFilter = filter) }
    }

    fun setTournamentSearchQuery(query: String) {
        _uiState.update { it.copy(tournamentSearchQuery = query) }
    }

    fun toggleTeamExpanded(teamId: String) {
        _uiState.update { state ->
            state.copy(expandedTeamId = if (state.expandedTeamId == teamId) null else teamId)
        }
    }

    fun setSelectedMatchNumber(matchNumber: Int?) {
        _uiState.update { it.copy(selectedMatchNumber = matchNumber) }
    }

    fun toggleScoringRules() {
        _uiState.update { it.copy(showScoringRulesExpanded = !it.showScoringRulesExpanded) }
    }

    fun setDemoDataEnabled(enabled: Boolean) {
        _uiState.update {
            if (enabled) {
                it.copy(
                    showDemoData = true,
                    announcements = DlxDemoRepository.demoAnnouncements,
                    tournaments = DlxDemoRepository.demoTournaments,
                    standings = DlxDemoRepository.calculateStandings(),
                    results = DlxDemoRepository.demoResults,
                    expandedTeamId = "t1",
                )
            } else {
                it.copy(
                    showDemoData = false,
                    announcements = emptyList(),
                    tournaments = emptyList(),
                    standings = emptyList(),
                    results = emptyList(),
                    expandedTeamId = null,
                )
            }
        }
    }

    fun getTournamentById(id: String): Tournament? =
        _uiState.value.tournaments.firstOrNull { it.id == id }

    fun updateContactName(value: String) {
        _uiState.update {
            it.copy(contactForm = it.contactForm.copy(name = value, errorText = null))
        }
    }

    fun updateContactHandle(value: String) {
        _uiState.update {
            it.copy(contactForm = it.contactForm.copy(contactHandle = value, errorText = null))
        }
    }

    fun updateContactTopic(value: String) {
        _uiState.update {
            it.copy(contactForm = it.contactForm.copy(topic = value, errorText = null))
        }
    }

    fun updateContactMessage(value: String) {
        _uiState.update {
            it.copy(contactForm = it.contactForm.copy(message = value, errorText = null))
        }
    }

    fun submitContactForm() {
        val form = _uiState.value.contactForm
        val error = when {
            form.name.trim().length < 2 -> "Please enter your name or IGN (at least 2 characters)."
            form.contactHandle.trim().length < 3 -> "Please provide an email or Discord handle so DLX staff can reply."
            form.message.trim().length < 10 -> "Please write a message of at least 10 characters."
            else -> null
        }

        if (error != null) {
            _uiState.update { it.copy(contactForm = form.copy(errorText = error)) }
        } else {
            _uiState.update {
                it.copy(
                    contactForm = form.copy(
                        errorText = null,
                        showConfirmationDialog = true,
                    ),
                )
            }
        }
    }

    fun dismissContactConfirmation() {
        _uiState.update {
            it.copy(
                contactForm = ContactFormState(),
            )
        }
    }
}
