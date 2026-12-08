package com.example.waterly.presentation.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.waterly.presentation.components.WaterBackground
import org.koin.androidx.compose.koinViewModel
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@Composable
fun SettingsScreen(
    themeViewModel: ThemeViewModel = koinViewModel(),
    waterGoalViewModel: WaterGoalViewModel = koinViewModel(),
    resetWaterDataViewModel: ResetWaterDataViewModel = koinViewModel()
) {
    val selectedTheme by themeViewModel.themeMode.collectAsState()
    val selectedGoal by waterGoalViewModel.dailyGoal.collectAsState()
    val selectedUnit by waterGoalViewModel.measurementUnit.collectAsState()

    val colorScheme = MaterialTheme.colorScheme

    var showResetDialog by remember {
        mutableStateOf(false)
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        WaterBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        )   {

            Text(
                text = "Settings ⚙️",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Customize your Waterly experience.",
                fontSize = 14.sp,
                color = colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(24.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = colorScheme.surface,
                shadowElevation = 4.dp
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = "Daily Water Goal 💧",
                        fontSize = 18.sp,
                        color = colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    WaterGoalSelector(
                        selectedGoal = selectedGoal,
                        onGoalSelected = { goal ->
                            waterGoalViewModel.updateDailyGoal(goal)
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = colorScheme.surface,
                shadowElevation = 4.dp
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = "Measurement Unit 📏",
                        fontSize = 18.sp,
                        color = colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    MeasurementUnitSelector(
                        selectedUnit = selectedUnit,
                        onUnitSelected = { unit ->
                            waterGoalViewModel.updateMeasurementUnit(unit)
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = colorScheme.surface,
                shadowElevation = 4.dp
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = "Appearance 🎨",
                        fontSize = 18.sp,
                        color = colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    ThemeSelector(
                        selectedTheme = selectedTheme,
                        onThemeSelected = { theme ->
                            themeViewModel.changeTheme(theme)
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = colorScheme.surface,
                shadowElevation = 4.dp
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = "Reset Water Data 🗑️",
                        fontSize = 18.sp,
                        color = colorScheme.error
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Delete all your saved water intake records.",
                        fontSize = 14.sp,
                        color = colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedButton(
                        onClick = {
                            showResetDialog = true
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Reset All Water Data",
                            color = colorScheme.error
                        )
                    }
                }
            }
        }

        if (showResetDialog) {
            AlertDialog(
                onDismissRequest = {
                    showResetDialog = false
                },
                title = {
                    Text("Reset Water Data?")
                },
                text = {
                    Text(
                        "Are you sure you want to delete all your water intake records? This action cannot be undone. Your daily goal and other settings will remain unchanged."
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            resetWaterDataViewModel.resetWaterData()
                            showResetDialog = false
                        }
                    ) {
                        Text(
                            text = "Reset",
                            color = colorScheme.error
                        )
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            showResetDialog = false
                        }
                    ) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
}
