package com.example.waterly.presentation.statistics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.waterly.domain.repository.SettingsRepository
import com.example.waterly.domain.repository.WaterRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.Locale

class StatisticsViewModel(
    private val waterRepository: WaterRepository,
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(StatisticsUiState())
    val uiState = _uiState.asStateFlow()

    init {
        observeWeeklyStats()
    }

    private fun observeWeeklyStats() {
        viewModelScope.launch {

            combine(
                waterRepository.getAllEntries(),
                settingsRepository.dailyGoal
            ) { entries, dailyGoal ->

                val calendar = Calendar.getInstance().apply {
                    set(Calendar.HOUR_OF_DAY, 0)
                    set(Calendar.MINUTE, 0)
                    set(Calendar.SECOND, 0)
                    set(Calendar.MILLISECOND, 0)
                }


                calendar.add(Calendar.DAY_OF_YEAR, -6)
                val weekStart = calendar.timeInMillis

                val weeklyEntries = entries.filter { entry ->
                    entry.timestamp >= weekStart &&
                            entry.timestamp <= System.currentTimeMillis()
                }

                val weeklyStats = (0..6).map { dayOffset ->

                    val dayCalendar = Calendar.getInstance().apply {
                        timeInMillis = weekStart
                        add(Calendar.DAY_OF_YEAR, dayOffset)
                    }

                    val startOfDay = dayCalendar.timeInMillis

                    dayCalendar.add(Calendar.DAY_OF_YEAR, 1)
                    val startOfNextDay = dayCalendar.timeInMillis

                    val totalIntake = weeklyEntries
                        .filter { entry ->
                            entry.timestamp in startOfDay until startOfNextDay
                        }
                        .sumOf { entry ->
                            entry.amount
                        }

                    dayCalendar.add(Calendar.DAY_OF_YEAR, -1)

                    val dayName = dayCalendar.getDisplayName(
                        Calendar.DAY_OF_WEEK,
                        Calendar.SHORT,
                        Locale.getDefault()
                    ) ?: ""

                    DailyWaterStat(
                        day = dayName,
                        amount = totalIntake
                    )
                }

                val totalWeeklyIntake = weeklyStats.sumOf { it.amount }

                val completedGoalDays = weeklyStats.count { stat ->
                    stat.amount >= dailyGoal
                }

                StatisticsUiState(
                    weeklyStats = weeklyStats,
                    dailyAverage = totalWeeklyIntake / 7,
                    completedGoalDays = completedGoalDays,
                    totalWeeklyIntake = totalWeeklyIntake
                )

            }.collect { newState ->
                _uiState.update {
                    newState
                }
            }
        }
    }
}
