
package com.example.waterly.presentation.statistics

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.waterly.core.common.formatWaterAmount
import com.example.waterly.presentation.components.WaterBackground
import com.example.waterly.presentation.settings.WaterGoalViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun StatisticsScreen(
    statisticsViewModel: StatisticsViewModel = koinViewModel(),
    waterGoalViewModel: WaterGoalViewModel = koinViewModel()
) {
    val uiState by statisticsViewModel.uiState.collectAsState()
    val selectedUnit by waterGoalViewModel.measurementUnit.collectAsState()
    val dailyGoal by waterGoalViewModel.dailyGoal.collectAsState()

    val colorScheme = MaterialTheme.colorScheme

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        WaterBackground()

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                horizontal = 20.dp,
                vertical = 24.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            item {
                Column {
                    Text(
                        text = "Your Statistics 📊",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorScheme.onBackground
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Track your weekly hydration progress.",
                        fontSize = 14.sp,
                        color = colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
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
                            text = "Weekly Water Intake",
                            fontSize = 18.sp,
                            color = colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        WeeklyWaterChart(
                            weeklyStats = uiState.weeklyStats,
                            dailyGoal = dailyGoal,
                            unit = selectedUnit
                        )
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatisticCard(
                        title = "Weekly Intake",
                        value = uiState.totalWeeklyIntake.formatWaterAmount(
                            selectedUnit
                        ),
                        modifier = Modifier.weight(1f)
                    )

                    StatisticCard(
                        title = "Daily Average",
                        value = uiState.dailyAverage.formatWaterAmount(
                            selectedUnit
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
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
                            text = "Goals Completed 🎯",
                            fontSize = 18.sp,
                            color = colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "${uiState.completedGoalDays} of 7 days",
                            fontSize = 24.sp,
                            color = colorScheme.primary
                        )

                        Text(
                            text = "Days you reached your ${dailyGoal.formatWaterAmount(selectedUnit)} daily goal.",
                            fontSize = 13.sp,
                            color = colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatisticCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    val colorScheme = MaterialTheme.colorScheme

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        color = colorScheme.surface,
        shadowElevation = 4.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                fontSize = 14.sp,
                color = colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = value,
                fontSize = 20.sp,
                color = colorScheme.onSurface
            )
        }
    }
}
