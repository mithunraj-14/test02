package com.handiva.marketplace.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.handiva.marketplace.components.HandivaBottomBar
import com.handiva.marketplace.data.HandivaViewModel
import com.handiva.marketplace.model.IndianRegion
import com.handiva.marketplace.screens.AboutScreen
import com.handiva.marketplace.screens.ArtisanStoriesScreen
import com.handiva.marketplace.screens.CollectionScreen
import com.handiva.marketplace.screens.CraftDetailsScreen
import com.handiva.marketplace.screens.ExploreScreen
import com.handiva.marketplace.screens.HomeScreen
import com.handiva.marketplace.screens.ProfileScreen
import com.handiva.marketplace.screens.RegionalHeritageScreen
import com.handiva.marketplace.screens.SplashScreen
import com.handiva.marketplace.theme.CreamBackground

@Composable
fun HandivaApp(viewModel: HandivaViewModel) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsState()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomBarRoutes = setOf(
        Screen.Home.route,
        Screen.Explore.route,
        Screen.Collection.route,
        Screen.Profile.route,
    )

    val navigateToBottomTab: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(Screen.Home.route) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    Scaffold(
        containerColor = CreamBackground,
        bottomBar = {
            if (currentRoute in bottomBarRoutes) {
                HandivaBottomBar(
                    currentRoute = currentRoute,
                    favoritesCount = uiState.favoriteIds.size,
                    onNavigate = navigateToBottomTab,
                )
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier.padding(innerPadding),
            enterTransition = { fadeIn() },
            exitTransition = { fadeOut() },
        ) {
            composable(Screen.Splash.route) {
                SplashScreen(
                    onFinished = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(Screen.Home.route) {
                HomeScreen(
                    uiState = uiState,
                    onSearchSubmit = { query ->
                        viewModel.applyExploreFilters(query = query, category = null, region = null)
                        navigateToBottomTab(Screen.Explore.route)
                    },
                    onCategoryClick = { category ->
                        viewModel.applyExploreFilters(query = "", category = category, region = null)
                        navigateToBottomTab(Screen.Explore.route)
                    },
                    onRegionClick = { region ->
                        navController.navigate(Screen.RegionalHeritage.createRoute(region.name))
                    },
                    onCraftClick = { craftId ->
                        navController.navigate(Screen.CraftDetails.createRoute(craftId))
                    },
                    onToggleFavorite = { craftId ->
                        viewModel.toggleFavorite(craftId)
                    },
                    onExploreAllClick = {
                        viewModel.clearFilters()
                        navigateToBottomTab(Screen.Explore.route)
                    },
                    onArtisanStoriesClick = {
                        navController.navigate(Screen.ArtisanStories.route)
                    },
                    onAboutClick = {
                        navController.navigate(Screen.About.route)
                    },
                )
            }

            composable(Screen.Explore.route) {
                ExploreScreen(
                    uiState = uiState,
                    onQueryChange = viewModel::updateSearchQuery,
                    onCategorySelect = viewModel::selectCategory,
                    onRegionSelect = viewModel::selectRegion,
                    onClearFilters = viewModel::clearFilters,
                    onCraftClick = { craftId ->
                        navController.navigate(Screen.CraftDetails.createRoute(craftId))
                    },
                    onToggleFavorite = viewModel::toggleFavorite,
                )
            }

            composable(Screen.Collection.route) {
                CollectionScreen(
                    favoriteCrafts = uiState.favoriteCrafts,
                    onCraftClick = { craftId ->
                        navController.navigate(Screen.CraftDetails.createRoute(craftId))
                    },
                    onRemoveFavorite = viewModel::removeFavorite,
                    onUndoRemove = viewModel::addFavorite,
                    onExploreClick = {
                        navigateToBottomTab(Screen.Explore.route)
                    },
                )
            }

            composable(Screen.Profile.route) {
                ProfileScreen(
                    savedCount = uiState.favoriteCrafts.size,
                    exploredCount = uiState.recentlyExploredCrafts.size,
                    totalCraftsCount = uiState.allCrafts.size,
                    onRegionalHeritageClick = {
                        navController.navigate(Screen.RegionalHeritage.createRoute(IndianRegion.TAMIL_NADU.name))
                    },
                    onArtisanStoriesClick = {
                        navController.navigate(Screen.ArtisanStories.route)
                    },
                    onCollectionClick = {
                        navigateToBottomTab(Screen.Collection.route)
                    },
                    onExploreClick = {
                        navigateToBottomTab(Screen.Explore.route)
                    },
                    onAboutClick = {
                        navController.navigate(Screen.About.route)
                    },
                )
            }

            composable(
                route = Screen.RegionalHeritage.route,
                arguments = listOf(navArgument("regionName") { type = NavType.StringType }),
            ) { backStackEntry ->
                val regionArg = backStackEntry.arguments?.getString("regionName")
                val initialRegion = runCatching {
                    IndianRegion.valueOf(regionArg ?: IndianRegion.TAMIL_NADU.name)
                }.getOrDefault(IndianRegion.TAMIL_NADU)

                RegionalHeritageScreen(
                    initialRegion = initialRegion,
                    allCrafts = uiState.allCrafts,
                    favoriteIds = uiState.favoriteIds,
                    onBackClick = { navController.popBackStack() },
                    onCraftClick = { craftId ->
                        navController.navigate(Screen.CraftDetails.createRoute(craftId))
                    },
                    onToggleFavorite = viewModel::toggleFavorite,
                    onExploreRegionInCatalog = { region ->
                        viewModel.applyExploreFilters(query = "", category = null, region = region)
                        navigateToBottomTab(Screen.Explore.route)
                    },
                )
            }

            composable(Screen.ArtisanStories.route) {
                ArtisanStoriesScreen(
                    stories = uiState.artisanStories,
                    onBackClick = { navController.popBackStack() },
                    onCraftClick = { craftId ->
                        navController.navigate(Screen.CraftDetails.createRoute(craftId))
                    },
                )
            }

            composable(Screen.About.route) {
                AboutScreen(
                    allCrafts = uiState.allCrafts,
                    artisanStories = uiState.artisanStories,
                    onBackClick = { navController.popBackStack() },
                )
            }

            composable(
                route = Screen.CraftDetails.route,
                arguments = listOf(navArgument("craftId") { type = NavType.StringType }),
            ) { backStackEntry ->
                val craftId = backStackEntry.arguments?.getString("craftId").orEmpty()
                val craft = viewModel.getCraftById(craftId)
                CraftDetailsScreen(
                    craft = craft,
                    isFavorite = craftId in uiState.favoriteIds,
                    onCraftViewed = { viewModel.markCraftExplored(craftId) },
                    onBackClick = { navController.popBackStack() },
                    onToggleFavorite = { viewModel.toggleFavorite(craftId) },
                    onRegionClick = { region ->
                        navController.navigate(Screen.RegionalHeritage.createRoute(region.name))
                    },
                    onArtisanStoriesClick = {
                        navController.navigate(Screen.ArtisanStories.route)
                    },
                )
            }
        }
    }
}
