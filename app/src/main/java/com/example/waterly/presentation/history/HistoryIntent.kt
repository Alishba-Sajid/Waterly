package com.example.waterly.presentation.history

sealed interface HistoryIntent {

    data class DeleteDay(
        val startOfDay: Long,
        val startOfNextDay: Long
    ) : HistoryIntent
}