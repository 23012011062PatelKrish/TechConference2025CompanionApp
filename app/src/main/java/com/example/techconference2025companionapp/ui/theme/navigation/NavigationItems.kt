package com.example.techconference2025companionapp.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Place
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Sealed class to define all routes in the application.
 */
sealed class Screen(val route: String, val title: String) {
    object Dashboard : Screen("dashboard", "Dashboard")
    object Map : Screen("map", "Floor Map")
    object Profile : Screen("profile", "Profile")
}

/**
 * Data class to hold all necessary information for a Bottom Navigation Item.
 */
data class NavigationItem(
    val screen: Screen,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val contentDescription: String
)

/**
 * List of all items displayed in the Bottom Navigation Bar.
 */
val navItems = listOf(
    NavigationItem(
        screen = Screen.Dashboard,
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home,
        contentDescription = "Dashboard"
    ),
    NavigationItem(
        screen = Screen.Map,
        selectedIcon = Icons.Filled.Place,
        unselectedIcon = Icons.Outlined.Place,
        contentDescription = "Floor Map"
    ),
    NavigationItem(
        screen = Screen.Profile,
        selectedIcon = Icons.Filled.Person,
        unselectedIcon = Icons.Outlined.Person,
        contentDescription = "Profile"
    )
)