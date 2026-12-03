package com.example.waterly.core.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.waterly.presentation.components.WaterlyBottomBar
import com.example.waterly.presentation.history.HistoryScreen
import com.example.waterly.presentation.home.HomeScreen
import com.example.waterly.presentation.onboarding.WelcomeScreen
import com.example.waterly.presentation.splash.SplashScreen
import kotlinx.coroutines.delay

@Composable
fun AppNavigation(navController: NavHostController) {

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val mainScreens = listOf(
        Screen.HOME,
        Screen.HISTORY,
        Screen.STATISTICS,
        Screen.SETTINGS
    )

    Scaffold(
        bottomBar = {
            if (currentRoute in mainScreens) {
                WaterlyBottomBar(
                    selectedTab = when (currentRoute) {
                        Screen.HOME -> "Home"
                        Screen.HISTORY -> "History"
                        Screen.STATISTICS -> "Statistics"
                        Screen.SETTINGS -> "Settings"
                        else -> "Home"
                    },
                    onTabSelected = { selectedTab ->

                        val destination = when (selectedTab) {
                            "Home" -> Screen.HOME
                            "History" -> Screen.HISTORY
                            "Statistics" -> Screen.STATISTICS
                            "Settings" -> Screen.SETTINGS
                            else -> Screen.HOME
                        }

                        if (destination != currentRoute) {
                            navController.navigate(destination) {
                                popUpTo(Screen.HOME) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Screen.SPLASH,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            composable(Screen.SPLASH) {
                SplashScreen()

                LaunchedEffect(Unit) {
                    delay(2000)

                    navController.navigate(Screen.WELCOME) {
                        popUpTo(Screen.SPLASH) {
                            inclusive = true
                        }
                    }
                }
            }

            composable(Screen.WELCOME) {
                WelcomeScreen(
                    onGetStarted = {
                        navController.navigate(Screen.HOME) {
                            popUpTo(Screen.WELCOME) {
                                inclusive = true
                            }
                        }
                    }
                )
            }

            composable(Screen.HOME) {
                HomeScreen()
            }

            composable(Screen.HISTORY) {
                HistoryScreen()
            }

            composable(Screen.STATISTICS) {
                PlaceholderScreen("Statistics")
            }

            composable(Screen.SETTINGS) {
                PlaceholderScreen("Settings")
            }
        }
    }
}

@Composable
private fun PlaceholderScreen(title: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "$title Screen")
    }
}