package com.example.waterly.presentation.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.waterly.core.navigation.Screen

private data class BottomNavItem(
    val route: String,
    val icon: ImageVector,
    val label: String
)

private val bottomNavItems = listOf(
    BottomNavItem(Screen.HOME, Icons.Default.Home, "Home"),
    BottomNavItem(Screen.HISTORY, Icons.Default.History, "History"),
    BottomNavItem(Screen.STATISTICS, Icons.Default.BarChart, "Statistics"),
    BottomNavItem(Screen.SETTINGS, Icons.Default.Settings, "Settings")
)

@Composable
fun WaterlyBottomBar(
    selectedRoute: String,
    onRouteSelected: (String) -> Unit
) {
    NavigationBar {
        bottomNavItems.forEach { item ->

            NavigationBarItem(
                selected = selectedRoute == item.route,
                onClick = {
                    onRouteSelected(item.route)
                },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.label
                    )
                },
                label = {
                    Text(text = item.label)
                }
            )
        }
    }
}
