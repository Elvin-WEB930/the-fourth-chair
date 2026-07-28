package com.example.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Chair
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material.icons.outlined.Chair
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.repository.EpisodeProvider
import com.example.ui.screens.BadgesStatsScreen
import com.example.ui.screens.EpisodeDetailScreen
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.JournalHubScreen
import com.example.ui.screens.QuietChairScreen
import com.example.ui.screens.SeasonsExplorerScreen
import com.example.ui.viewmodel.FourthChairViewModel
import com.example.ui.viewmodel.UiState

sealed class NavItem(
    val route: String,
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    object Home : NavItem("home", "Home", Icons.Filled.Home, Icons.Outlined.Home)
    object Explorer : NavItem("explorer", "100 Stories", Icons.Filled.Book, Icons.Outlined.Book)
    object QuietChair : NavItem("quiet_chair", "Sit", Icons.Filled.Chair, Icons.Outlined.Chair)
    object Journal : NavItem("journal", "Journal", Icons.Filled.EditNote, Icons.Outlined.EditNote)
    object Stats : NavItem("stats", "Insights", Icons.Filled.Insights, Icons.Outlined.Insights)
}

@Composable
fun FourthChairApp(
    viewModel: FourthChairViewModel,
    state: UiState
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomNavItems = listOf(
        NavItem.Home,
        NavItem.Explorer,
        NavItem.QuietChair,
        NavItem.Journal,
        NavItem.Stats
    )

    val showBottomBar = currentRoute in bottomNavItems.map { it.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars),
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurface
                ) {
                    bottomNavItems.forEach { item ->
                        val selected = (currentRoute == item.route)
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.title
                                )
                            },
                            label = { Text(item.title, style = MaterialTheme.typography.labelSmall) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = NavItem.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(NavItem.Home.route) {
                HomeDashboardScreen(
                    state = state,
                    onSitInChairClick = { navController.navigate(NavItem.QuietChair.route) },
                    onExploreSeasonsClick = { seasonId ->
                        viewModel.selectSeason(seasonId)
                        navController.navigate(NavItem.Explorer.route)
                    },
                    onEpisodeClick = { episode ->
                        navController.navigate("episode_detail/${episode.id}")
                    },
                    onViewJournalClick = { navController.navigate(NavItem.Journal.route) },
                    onViewStatsClick = { navController.navigate(NavItem.Stats.route) }
                )
            }

            composable(NavItem.Explorer.route) {
                SeasonsExplorerScreen(
                    state = state,
                    onSeasonSelected = { seasonId -> viewModel.selectSeason(seasonId) },
                    onSearchQueryChanged = { query -> viewModel.updateSearchQuery(query) },
                    onFilterSelected = { filter -> viewModel.setFilter(filter) },
                    onThemeSelected = { themeId -> viewModel.selectTheme(themeId) },
                    onToggleBookmark = { epId, isBookmarked -> viewModel.toggleBookmark(epId, isBookmarked) },
                    onToggleCompleted = { epId, isCompleted -> viewModel.markEpisodeCompleted(epId, isCompleted) },
                    onEpisodeClick = { episode -> navController.navigate("episode_detail/${episode.id}") }
                )
            }

            composable(NavItem.QuietChair.route) {
                QuietChairScreen(
                    onBackClick = { navController.popBackStack() },
                    onSaveSession = { duration, mode, reflection ->
                        viewModel.logQuietSession(duration, mode, reflection)
                    }
                )
            }

            composable(NavItem.Journal.route) {
                JournalHubScreen(
                    state = state,
                    onSaveJournalEntry = { prompt, reflection ->
                        viewModel.saveJournalEntry(null, null, prompt, reflection)
                    },
                    onDeleteJournalEntry = { entry -> viewModel.deleteJournalEntry(entry) }
                )
            }

            composable(NavItem.Stats.route) {
                BadgesStatsScreen(state = state)
            }

            composable(
                route = "episode_detail/{episodeId}",
                arguments = listOf(navArgument("episodeId") { type = NavType.IntType })
            ) { backStackEntry ->
                val episodeId = backStackEntry.arguments?.getInt("episodeId") ?: 1
                val episode = EpisodeProvider.getEpisodeById(episodeId) ?: EpisodeProvider.episodes.first()

                val isCompleted = state.completedIds.contains(episode.id)
                val isBookmarked = state.bookmarkedIds.contains(episode.id)
                val isDownloaded = state.downloadedIds.contains(episode.id)

                EpisodeDetailScreen(
                    episode = episode,
                    isCompleted = isCompleted,
                    isBookmarked = isBookmarked,
                    isDownloaded = isDownloaded,
                    onBackClick = { navController.popBackStack() },
                    onToggleBookmark = { viewModel.toggleBookmark(episode.id, isBookmarked) },
                    onToggleCompleted = { viewModel.markEpisodeCompleted(episode.id, isCompleted) },
                    onToggleDownload = {
                        if (isDownloaded) {
                            viewModel.removeOfflineDownload(episode.id)
                        } else {
                            viewModel.downloadEpisodeForOffline(episode)
                        }
                    },
                    onSaveReflection = { prompt, text ->
                        viewModel.saveJournalEntry(episode.id, episode.title, prompt, text)
                    },
                    onSitInChairForEpisode = {
                        navController.navigate(NavItem.QuietChair.route)
                    },
                    onVideoPositionUpdate = { posMs ->
                        viewModel.updateVideoPlaybackProgress(episode.id, posMs)
                    }
                )
            }
        }
    }
}
