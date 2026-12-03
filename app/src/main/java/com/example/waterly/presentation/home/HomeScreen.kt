package com.example.waterly.presentation.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.waterly.presentation.components.WaterProgress
import com.example.waterly.presentation.components.WaterEntryItem
import com.example.waterly.presentation.components.WaterBackground
import com.example.waterly.ui.theme.*
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    homeViewModel: HomeViewModel = koinViewModel()
) {
    val uiState by homeViewModel.uiState.collectAsState()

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
                        text = "Welcome! ☀️",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )

                    Text(
                        text = "Stay hydrated, stay healthy.",
                        fontSize = 15.sp,
                        color = TextSecondary
                    )
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = White.copy(alpha = 0.88f)
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 5.dp
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            text = "Daily Water Goal 💧",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium,
                            color = DarkBlue
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "${uiState.dailyGoal} ml",
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                    }
                }
            }

            item {
                WaterProgress(
                    consumedWater = uiState.consumedWater,
                    dailyGoal = uiState.dailyGoal,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                )
            }

            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(30.dp),
                    color = White.copy(alpha = 0.88f),
                    shadowElevation = 4.dp
                ) {
                    Text(
                        text = if (uiState.isGoalCompleted) {
                            "Daily goal completed! 🎉"
                        } else {
                            "${uiState.remainingWater} ml remaining"
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = DarkBlue,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Add Water Section
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = White.copy(alpha = 0.90f)
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 5.dp
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Add Water 💧",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkBlue
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                   Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(150, 250, 500).forEach { amount ->

                                Button(
                                    onClick = {
                                        homeViewModel.onIntent(
                                            HomeIntent.AddWater(amount)
                                        )
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(52.dp),
                                    shape = RoundedCornerShape(18.dp),
                                    contentPadding = PaddingValues(
                                        horizontal = 2.dp
                                    ),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = PrimaryBlue,
                                        contentColor = White
                                    )
                                ) {
                                    Text(
                                        text = "$amount ml",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Today's Intake",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkBlue
                )
            }

            items(
                items = uiState.waterEntries,
                key = { entry -> entry.id }
            ) { entry ->

                WaterEntryItem(
                    amount = entry.amount,
                    timestamp = entry.timestamp
                )
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}
