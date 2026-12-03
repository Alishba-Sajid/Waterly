package com.example.waterly.presentation.history

data class DailyWaterHistory(
    val date: String,
    val startOfDay: Long,
    val startOfNextDay: Long,
    val totalIntake: Int
)

data class HistoryUiState(
    val dailyHistory: List<DailyWaterHistory> = emptyList()
)