package com.example.waterly.presentation.statistics

data class DailyWaterStat(
    val day: String,
    val amount: Int
)

data class StatisticsUiState(
    val weeklyStats: List<DailyWaterStat> = emptyList(),
    val dailyAverage: Int = 0,
    val completedGoalDays: Int = 0,
    val totalWeeklyIntake: Int = 0
)