package com.handiva.marketplace.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Home : Screen("home")
    data object Explore : Screen("explore")
    data object Collection : Screen("collection")
    data object Profile : Screen("profile")
    data object RegionalHeritage : Screen("regional_heritage/{regionName}") {
        fun createRoute(regionName: String = "TAMIL_NADU") = "regional_heritage/$regionName"
    }
    data object ArtisanStories : Screen("artisan_stories")
    data object About : Screen("about")
    data object CraftDetails : Screen("craft_details/{craftId}") {
        fun createRoute(craftId: String) = "craft_details/$craftId"
    }
}
