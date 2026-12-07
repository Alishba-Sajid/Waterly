package com.example.waterly.presentation.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.waterly.domain.repository.WaterRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import com.example.waterly.domain.model.WaterEntry

class HistoryViewModel(
    private val waterRepository: WaterRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HistoryUiState())
    val uiState = _uiState.asStateFlow()

    init {
        observeHistory()
    }

    fun onIntent(intent: HistoryIntent) {
        when (intent) {
            is HistoryIntent.DeleteDay -> {
                deleteDay(
                    startOfDay = intent.startOfDay,
                    startOfNextDay = intent.startOfNextDay
                )
            }
        }
    }

    private fun observeHistory() {
        viewModelScope.launch {
            waterRepository.getAllEntries().collect { entries ->

                val today = Calendar.getInstance().apply {
                    set(Calendar.HOUR_OF_DAY, 0)
                    set(Calendar.MINUTE, 0)
                    set(Calendar.SECOND, 0)
                    set(Calendar.MILLISECOND, 0)
                }

                val todayStart = today.timeInMillis

                val dateFormat = SimpleDateFormat(
                    "yyyy-MM-dd",
                    Locale.getDefault()
                )

                val displayFormat = SimpleDateFormat(
                    "MMMM dd, yyyy",
                    Locale.getDefault()
                )

                val dailyHistory = entries
                    .filter { entry ->
                        entry.timestamp < todayStart
                    }
                    .groupBy { entry ->
                        dateFormat.format(Date(entry.timestamp))
                    }
                    .map { (date, dayEntries) ->

                        val parsedDate = dateFormat.parse(date)!!

                        val dayCalendar = Calendar.getInstance().apply {
                            time = parsedDate
                            set(Calendar.HOUR_OF_DAY, 0)
                            set(Calendar.MINUTE, 0)
                            set(Calendar.SECOND, 0)
                            set(Calendar.MILLISECOND, 0)
                        }

                        val startOfDay = dayCalendar.timeInMillis

                        dayCalendar.add(Calendar.DAY_OF_YEAR, 1)

                        val startOfNextDay = dayCalendar.timeInMillis

                        DailyWaterHistory(
                            date = displayFormat.format(parsedDate),
                            startOfDay = startOfDay,
                            startOfNextDay = startOfNextDay,
                            totalIntake = dayEntries.sumOf { it.amount }
                        )
                    }

                _uiState.update { currentState ->
                    currentState.copy(
                        dailyHistory = dailyHistory
                    )
                }
            }
        }
    }

    private fun deleteDay(
        startOfDay: Long,
        startOfNextDay: Long
    ) {
        viewModelScope.launch {
            waterRepository.deleteEntriesForDay(
                startOfDay = startOfDay,
                startOfNextDay = startOfNextDay
            )
        }
    }
}