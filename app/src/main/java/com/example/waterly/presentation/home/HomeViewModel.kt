package com.example.waterly.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.waterly.domain.model.WaterEntry
import com.example.waterly.domain.repository.SettingsRepository
import com.example.waterly.domain.repository.WaterRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar
import kotlin.time.Duration.Companion.milliseconds

class HomeViewModel(
    private val waterRepository: WaterRepository,
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    init {
        observeTodayEntries()
        observeDailyGoal()
    }

    fun onIntent(intent: HomeIntent) {
        when (intent) {
            is HomeIntent.AddWater -> addWater(intent.amount)
        }
    }

    private fun observeDailyGoal() {
        viewModelScope.launch {
            settingsRepository.dailyGoal.collect { goal ->
                _uiState.update { currentState ->
                    currentState.copy(
                        dailyGoal = goal
                    )
                }
            }
        }
    }

    private fun observeTodayEntries() {
        viewModelScope.launch {

            var entriesJob: Job? = null

            while (true) {
                val calendar = Calendar.getInstance().apply {
                    set(Calendar.HOUR_OF_DAY, 0)
                    set(Calendar.MINUTE, 0)
                    set(Calendar.SECOND, 0)
                    set(Calendar.MILLISECOND, 0)
                }

                val startOfDay = calendar.timeInMillis

                calendar.add(Calendar.DAY_OF_YEAR, 1)

                val startOfNextDay = calendar.timeInMillis

                entriesJob?.cancel()

                entriesJob = launch {
                    waterRepository.getEntriesForDay(
                        startOfDay,
                        startOfNextDay
                    ).collect { entries ->
                        _uiState.update { currentState ->
                            currentState.copy(
                                consumedWater = entries.sumOf { it.amount },
                                waterEntries = entries
                            )
                        }
                    }
                }

                val timeUntilNextDay =
                    startOfNextDay - System.currentTimeMillis()

                delay(timeUntilNextDay.coerceAtLeast(1L).milliseconds)
            }
        }
    }

    private fun addWater(amount: Int) {
        if (amount <= 0) return

        viewModelScope.launch {
            waterRepository.addEntry(
                WaterEntry(
                    id = 0,
                    amount = amount,
                    timestamp = System.currentTimeMillis()
                )
            )
        }
    }
}
