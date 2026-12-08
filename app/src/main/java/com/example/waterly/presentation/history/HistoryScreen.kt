package com.example.waterly.presentation.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.waterly.core.common.formatWaterAmount
import com.example.waterly.presentation.components.WaterBackground
import com.example.waterly.presentation.settings.WaterGoalViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun HistoryScreen(
    historyViewModel: HistoryViewModel = koinViewModel(),
    waterGoalViewModel: WaterGoalViewModel = koinViewModel()
) {
    val uiState by historyViewModel.uiState.collectAsState()
    val selectedUnit by waterGoalViewModel.measurementUnit.collectAsState()

    val colorScheme = MaterialTheme.colorScheme

    var selectedHistory by remember {
        mutableStateOf<DailyWaterHistory?>(null)
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        WaterBackground()

        selectedHistory?.let { history ->
            AlertDialog(
                onDismissRequest = {
                    selectedHistory = null
                },
                title = {
                    Text("Delete History?")
                },
                text = {
                    Text(
                        "Are you sure you want to delete all water records for ${history.date}?"
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            historyViewModel.onIntent(
                                HistoryIntent.DeleteDay(
                                    startOfDay = history.startOfDay,
                                    startOfNextDay = history.startOfNextDay
                                )
                            )
                            selectedHistory = null
                        }
                    ) {
                        Text("Delete")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            selectedHistory = null
                        }
                    ) {
                        Text("Cancel")
                    }
                }
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                horizontal = 20.dp,
                vertical = 24.dp
            ),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column {
                    Text(
                        text = "Water History 💧",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorScheme.onBackground
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Your daily hydration records.",
                        fontSize = 15.sp,
                        color = colorScheme.onSurfaceVariant
                    )
                }
            }

            if (uiState.dailyHistory.isEmpty()) {
                item {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 70.dp),
                        shape = RoundedCornerShape(24.dp),
                        color = colorScheme.surface,
                        shadowElevation = 4.dp
                    ) {
                        Column(
                            modifier = Modifier.padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "No water history yet 💧",
                                fontSize = 18.sp,
                                color = colorScheme.onSurface
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Your previous daily intake will appear here.",
                                fontSize = 14.sp,
                                color = colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(
                    items = uiState.dailyHistory,
                    key = { history -> history.date }
                ) { history ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        color = colorScheme.surface,
                        shadowElevation = 4.dp
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = history.date,
                                    fontSize = 17.sp,
                                    color = colorScheme.onSurface
                                )

                                Spacer(modifier = Modifier.height(5.dp))

                                Text(
                                    text = "Total water intake",
                                    fontSize = 13.sp,
                                    color = colorScheme.onSurfaceVariant
                                )
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = history.totalIntake.formatWaterAmount(
                                        selectedUnit
                                    ),
                                    fontSize = 18.sp,
                                    color = colorScheme.primary,
                                    fontWeight = FontWeight.SemiBold
                                )

                                IconButton(
                                    onClick = {
                                        selectedHistory = history
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "Delete daily history",
                                        tint = colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}
