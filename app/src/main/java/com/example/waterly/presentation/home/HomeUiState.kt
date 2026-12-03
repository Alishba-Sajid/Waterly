
package com.example.waterly.presentation.home

import com.example.waterly.domain.model.WaterEntry

data class   HomeUiState(
    val consumedWater: Int = 0,
    val dailyGoal: Int = 2000,
    val waterEntries: List<WaterEntry> = emptyList()
) {
    val remainingWater: Int
        get() = (dailyGoal - consumedWater).coerceAtLeast(0)

    val isGoalCompleted: Boolean
        get() = consumedWater >= dailyGoal
}
