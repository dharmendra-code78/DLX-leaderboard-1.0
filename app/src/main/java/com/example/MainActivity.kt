package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.DlxViewModel
import com.example.ui.navigation.DlxRoutes
import com.example.ui.navigation.dlxTopLevelDestinations
import com.example.ui.screens.DlxHubScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LiveScoreboardScreen
import com.example.ui.screens.ResultsScreen
import com.example.ui.screens.TournamentDetailScreen
import com.example.ui.screens.TournamentsScreen
import com.example.ui.theme.DlxGold
import com.example.ui.theme.DlxGoldBright
import com.example.ui.theme.DlxGoldContainer
import com.example.ui.theme.DlxMidnight
import com.example.ui.theme.DlxObsidian
import com.example.ui.theme.DlxSurface
import com.example.ui.theme.DlxTextMuted
import com.example.ui.theme.DlxTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DlxTheme {
                DlxApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DlxApp(
    viewModel: DlxViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val isDetailRoute = currentDestination?.route == DlxRoutes.TOURNAMENT_DETAIL

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(DlxObsidian),
    ) {
        val useNavigationRail = maxWidth >= 600.dp

        Row(modifier = Modifier.fillMaxSize()) {
            if (useNavigationRail && !isDetailRoute) {
                NavigationRail(
                    containerColor = DlxMidnight,
                    modifier = Modifier
                        .fillMaxHeight()
                        .windowInsetsPadding(WindowInsets.statusBars)
                        .navigationBarsPadding(),
                    header = {
                        Surface(
                            color = DlxGoldContainer,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .padding(vertical = 12.dp)
                                .size(44.dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "DLX",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = DlxGoldBright,
                                    fontWeight = FontWeight.Bold,
                                )
                            }
                        }
                    },
                ) {
                    dlxTopLevelDestinations.forEach { dest ->
                        val selected = currentDestination?.hierarchy?.any { it.route == dest.route } == true
                        NavigationRailItem(
                            selected = selected,
                            onClick = { navigateToTopLevel(navController, dest.route) },
                            icon = {
                                Icon(
                                    imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                    contentDescription = dest.label,
                                )
                            },
                            label = { Text(dest.label) },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = DlxGoldBright,
                                selectedTextColor = DlxGoldBright,
                                indicatorColor = DlxGoldContainer,
                                unselectedIconColor = DlxTextMuted,
                                unselectedTextColor = DlxTextMuted,
                            ),
                            modifier = Modifier.testTag(dest.testTag),
                        )
                    }
                }
            }

            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = DlxObsidian,
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                topBar = {
                    if (!isDetailRoute) {
                        TopAppBar(
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = DlxMidnight,
                                titleContentColor = MaterialTheme.colorScheme.onBackground,
                            ),
                            title = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Surface(
                                        color = DlxGoldContainer,
                                        shape = RoundedCornerShape(8.dp),
                                    ) {
                                        Text(
                                            text = "DLX",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = DlxGoldBright,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            text = "DANGER LEGEND X",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.onBackground,
                                            fontWeight = FontWeight.Bold,
                                        )
                                        Text(
                                            text = "ESPORTS • PHASE 1",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = DlxGold,
                                        )
                                    }
                                }
                            },
                        )
                    }
                },
                bottomBar = {
                    if (!useNavigationRail && !isDetailRoute) {
                        NavigationBar(
                            containerColor = DlxMidnight,
                            modifier = Modifier.navigationBarsPadding(),
                        ) {
                            dlxTopLevelDestinations.forEach { dest ->
                                val selected = currentDestination?.hierarchy?.any { it.route == dest.route } == true
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateToTopLevel(navController, dest.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label,
                                        )
                                    },
                                    label = { Text(dest.label) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = DlxGoldBright,
                                        selectedTextColor = DlxGoldBright,
                                        indicatorColor = DlxGoldContainer,
                                        unselectedIconColor = DlxTextMuted,
                                        unselectedTextColor = DlxTextMuted,
                                    ),
                                    modifier = Modifier.testTag(dest.testTag),
                                )
                            }
                        }
                    }
                },
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = DlxRoutes.HOME,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .then(
                            if (isDetailRoute) Modifier.windowInsetsPadding(WindowInsets.statusBars).navigationBarsPadding()
                            else Modifier
                        ),
                ) {
                    composable(DlxRoutes.HOME) {
                        HomeScreen(
                            uiState = uiState,
                            onToggleDemoData = viewModel::setDemoDataEnabled,
                            onNavigateToTournaments = {
                                navigateToTopLevel(navController, DlxRoutes.TOURNAMENTS)
                            },
                            onNavigateToTournamentDetail = { id ->
                                navController.navigate(DlxRoutes.tournamentDetail(id))
                            },
                            onNavigateToScoreboard = {
                                navigateToTopLevel(navController, DlxRoutes.SCOREBOARD)
                            },
                            onNavigateToResults = {
                                navigateToTopLevel(navController, DlxRoutes.RESULTS)
                            },
                            onNavigateToHub = {
                                navigateToTopLevel(navController, DlxRoutes.HUB)
                            },
                        )
                    }
                    composable(DlxRoutes.TOURNAMENTS) {
                        TournamentsScreen(
                            uiState = uiState,
                            onSelectFilter = viewModel::setTournamentFilter,
                            onSearchQueryChange = viewModel::setTournamentSearchQuery,
                            onToggleDemoData = viewModel::setDemoDataEnabled,
                            onOpenTournamentDetail = { id ->
                                navController.navigate(DlxRoutes.tournamentDetail(id))
                            },
                        )
                    }
                    composable(
                        route = DlxRoutes.TOURNAMENT_DETAIL,
                        arguments = listOf(navArgument("tournamentId") { type = NavType.StringType }),
                    ) { backStackEntry ->
                        val tournamentId = backStackEntry.arguments?.getString("tournamentId") ?: ""
                        TournamentDetailScreen(
                            tournament = viewModel.getTournamentById(tournamentId),
                            onNavigateBack = { navController.popBackStack() },
                            onOpenScoreboard = {
                                navigateToTopLevel(navController, DlxRoutes.SCOREBOARD)
                            },
                            onOpenResults = {
                                navigateToTopLevel(navController, DlxRoutes.RESULTS)
                            },
                        )
                    }
                    composable(DlxRoutes.SCOREBOARD) {
                        LiveScoreboardScreen(
                            uiState = uiState,
                            onToggleDemoData = viewModel::setDemoDataEnabled,
                            onToggleTeamExpanded = viewModel::toggleTeamExpanded,
                            onSelectMatchNumber = viewModel::setSelectedMatchNumber,
                            onToggleRulesExpanded = viewModel::toggleScoringRules,
                        )
                    }
                    composable(DlxRoutes.RESULTS) {
                        ResultsScreen(
                            uiState = uiState,
                            onToggleDemoData = viewModel::setDemoDataEnabled,
                        )
                    }
                    composable(DlxRoutes.HUB) {
                        DlxHubScreen(
                            uiState = uiState,
                            onToggleDemoData = viewModel::setDemoDataEnabled,
                            onUpdateName = viewModel::updateContactName,
                            onUpdateHandle = viewModel::updateContactHandle,
                            onUpdateMessage = viewModel::updateContactMessage,
                            onSubmitContact = viewModel::submitContactForm,
                            onDismissConfirmation = viewModel::dismissContactConfirmation,
                        )
                    }
                }
            }
        }
    }
}

private fun navigateToTopLevel(navController: NavHostController, route: String) {
    navController.navigate(route) {
        popUpTo(navController.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
