package com.example.waterly.core.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.waterly.presentation.components.WaterlyBottomBar
import com.example.waterly.presentation.history.HistoryScreen
import com.example.waterly.presentation.home.HomeScreen
import com.example.waterly.presentation.onboarding.WelcomeScreen
import com.example.waterly.presentation.settings.SettingsScreen
import com.example.waterly.presentation.splash.SplashScreen
import com.example.waterly.presentation.statistics.StatisticsScreen
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

private val mainScreens = listOf(
    Screen.HOME,
    Screen.HISTORY,
    Screen.STATISTICS,
    Screen.SETTINGS
)

@Composable
fun AppNavigation(navController: NavHostController) {

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    var showBottomBar by remember {
        mutableStateOf(false)
    }
    LaunchedEffect(currentRoute) {
        if (currentRoute in mainScreens && !showBottomBar) {
            delay(300.milliseconds)
            showBottomBar = true
        }

        if (currentRoute !in mainScreens) {
            showBottomBar = false
        }
    }


    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                WaterlyBottomBar(
                    selectedRoute = currentRoute ?: Screen.HOME,
                    onRouteSelected = { destination ->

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

            composable(Screen.SPLASH ) {
                SplashScreen()

                LaunchedEffect(Unit) {
                    delay(2000.milliseconds)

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
                StatisticsScreen()
            }

            composable(Screen.SETTINGS) {
                SettingsScreen()
            }
        }
    }
}
