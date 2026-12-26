package com.handiva.marketplace.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.handiva.marketplace.navigation.Screen
import com.handiva.marketplace.theme.DarkBrown
import com.handiva.marketplace.theme.MutedUmber
import com.handiva.marketplace.theme.SoftTerracotta
import com.handiva.marketplace.theme.TerracottaOrange
import com.handiva.marketplace.theme.WarmCardSurface

data class BottomNavItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
)

val handivaBottomNavItems = listOf(
    BottomNavItem(
        route = Screen.Home.route,
        label = "Home",
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home,
    ),
    BottomNavItem(
        route = Screen.Explore.route,
        label = "Explore",
        selectedIcon = Icons.Filled.Explore,
        unselectedIcon = Icons.Outlined.Explore,
    ),
    BottomNavItem(
        route = Screen.Collection.route,
        label = "Collection",
        selectedIcon = Icons.Filled.Bookmark,
        unselectedIcon = Icons.Outlined.BookmarkBorder,
    ),
    BottomNavItem(
        route = Screen.Profile.route,
        label = "Profile",
        selectedIcon = Icons.Filled.Person,
        unselectedIcon = Icons.Outlined.Person,
    ),
)

@Composable
fun HandivaBottomBar(
    currentRoute: String?,
    favoritesCount: Int,
    onNavigate: (String) -> Unit,
) {
    NavigationBar(
        containerColor = WarmCardSurface,
        tonalElevation = 6.dp,
    ) {
        handivaBottomNavItems.forEach { item ->
            val selected = currentRoute == item.route
            NavigationBarItem(
                selected = selected,
                onClick = { onNavigate(item.route) },
                icon = {
                    val icon = if (selected) item.selectedIcon else item.unselectedIcon
                    if (item.route == Screen.Collection.route && favoritesCount > 0) {
                        BadgedBox(
                            badge = {
                                Badge(
                                    containerColor = TerracottaOrange,
                                    contentColor = WarmCardSurface,
                                ) {
                                    Text(favoritesCount.toString())
                                }
                            }
                        ) {
                            Icon(imageVector = icon, contentDescription = item.label)
                        }
                    } else {
                        Icon(imageVector = icon, contentDescription = item.label)
                    }
                },
                label = { Text(item.label) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = TerracottaOrange,
                    selectedTextColor = TerracottaOrange,
                    indicatorColor = SoftTerracotta,
                    unselectedIconColor = MutedUmber,
                    unselectedTextColor = DarkBrown.copy(alpha = 0.7f),
                ),
            )
        }
    }
}
