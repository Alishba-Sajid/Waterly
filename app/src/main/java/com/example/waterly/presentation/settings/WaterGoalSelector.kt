package com.example.waterly.presentation.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun WaterGoalSelector(
    selectedGoal: Int,
    onGoalSelected: (Int) -> Unit
) {
    val goals = listOf(1500, 2000, 2500, 3000)

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Select your daily target",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodyMedium
        )

        goals.chunked(2).forEach { rowGoals ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowGoals.forEach { goal ->
                    val isSelected = selectedGoal == goal

                    if (isSelected) {
                        Button(
                            onClick = { onGoalSelected(goal) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("$goal ml")
                        }
                    } else {
                        OutlinedButton(
                            onClick = { onGoalSelected(goal) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("$goal ml")
                        }
                    }
                }
            }
        }
    }
}
