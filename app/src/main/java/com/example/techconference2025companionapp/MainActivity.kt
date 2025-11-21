package com.example.techconference2025companionapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.techconference2025companionapp.ui.dashboard.DashboardScreen
import com.example.techconference2025companionapp.ui.map.MapScreen
import com.example.techconference2025companionapp.ui.navigation.Screen
import com.example.techconference2025companionapp.ui.navigation.navItems
import com.example.techconference2025companionapp.ui.profile.ProfileScreen
import com.example.techconference2025companionapp.ui.theme.TechConference2025CompanionAppTheme // Import the custom theme

// --- 1. Main Application Entry Point ---
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Apply the custom theme defined in ui/theme/Theme.kt
            TechConference2025CompanionAppTheme {
                // Surface container for the entire app content
                Surface(color = MaterialTheme.colorScheme.background) {
                    MainAppScaffold()
                }
            }
        }
    }
}

// --- 2. Scaffold (Structure with Bottom Bar) ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppScaffold() {
    // Controller for managing app navigation state
    val navController = rememberNavController()

    Scaffold(
        bottomBar = { AppBottomNavigationBar(navController) }
    ) { innerPadding ->
        // Pass padding to the NavHost to prevent content from going under the bottom bar
        AppNavHost(navController, Modifier.padding(innerPadding))
    }
}

// --- 3. Navigation Host (Screen Routing) ---
@Composable
fun AppNavHost(navController: NavHostController, modifier: Modifier) {
    NavHost(
        navController = navController,
        startDestination = Screen.Dashboard.route, // Set Dashboard as the initial screen
        modifier = modifier
    ) {
        // Define routes and associate them with their respective Composables
        composable(Screen.Dashboard.route) { DashboardScreen() }
        composable(Screen.Map.route) { MapScreen() }
        composable(Screen.Profile.route) { ProfileScreen() }
    }
}

// --- 4. Bottom Navigation Bar ---
@Composable
fun AppBottomNavigationBar(navController: NavHostController) {
    NavigationBar {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = navBackStackEntry?.destination

        // Iterate through the navigation items defined in ui/navigation/Navigation.kt
        navItems.forEach { item ->
            val selected = currentDestination?.hierarchy?.any { it.route == item.screen.route } == true

            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                        contentDescription = item.contentDescription
                    )
                },
                label = { Text(item.screen.title) },
                selected = selected,
                onClick = {
                    // Navigate to the selected screen
                    navController.navigate(item.screen.route) {
                        // Configuration to optimize navigation flow:

                        // Pop up to the start destination to avoid a growing back stack
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true // Save state of previous screens
                        }

                        // Avoid creating multiple copies of the same destination
                        launchSingleTop = true

                        // Restore state when reselecting an item
                        restoreState = true
                    }
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainAppPreview() {
    TechConference2025CompanionAppTheme {
        MainAppScaffold()
    }
}