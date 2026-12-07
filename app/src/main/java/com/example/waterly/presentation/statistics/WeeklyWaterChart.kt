package com.example.waterly.presentation.statistics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.waterly.core.common.formatWaterAmount
import com.example.waterly.core.datastore.MeasurementUnit

@Composable
fun WeeklyWaterChart(
    weeklyStats: List<DailyWaterStat>,
    dailyGoal: Int,
    unit: MeasurementUnit
) {
    val colorScheme = MaterialTheme.colorScheme

    val maxAmount = maxOf(
        weeklyStats.maxOfOrNull { it.amount } ?: 0,
        dailyGoal
    ).coerceAtLeast(1)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        weeklyStats.forEach { stat ->

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom
            ) {
                Text(
                    text = stat.amount.formatWaterAmount(unit),
                    fontSize = 10.sp,
                    color = colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(6.dp))

                Box(
                    modifier = Modifier
                        .width(24.dp)
                        .height(
                            (120f * stat.amount / maxAmount)
                                .coerceAtLeast(
                                    if (stat.amount > 0) 8f else 4f
                                )
                                .dp
                        )
                        .background(
                            color = if (stat.amount >= dailyGoal) {
                                colorScheme.secondary
                            } else {
                                colorScheme.primary
                            },
                            shape = RoundedCornerShape(
                                topStart = 8.dp,
                                topEnd = 8.dp
                            )
                        )
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = stat.day,
                    fontSize = 11.sp,
                    color = colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
