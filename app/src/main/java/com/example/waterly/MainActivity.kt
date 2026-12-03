package com.example.waterly

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.waterly.core.navigation.AppNavigation
import com.example.waterly.ui.theme.WaterlyTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            WaterlyTheme {
                val navController = rememberNavController()

                AppNavigation(
                    navController = navController
                )
            }
        }
    }
}
