package com.example.waterly.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.waterly.domain.model.WaterEntry
import com.example.waterly.domain.repository.WaterRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar
import com.example.waterly.core.datastore.WaterGoalPreferences

class HomeViewModel(
    private val waterRepository: WaterRepository,
    private val waterGoalPreferences: WaterGoalPreferences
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
            waterGoalPreferences.dailyGoal.collect { goal ->
                _uiState.update { currentState ->
                    currentState.copy(
                        dailyGoal = goal
                    )
                }
            }
        }
    }

    private fun observeTodayEntries() {
        val calendar = Calendar.getInstance()

        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)

        val startOfDay = calendar.timeInMillis

        calendar.add(Calendar.DAY_OF_YEAR, 1)

        val startOfNextDay = calendar.timeInMillis

        viewModelScope.launch {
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
    }

    private fun addWater(amount: Int) {
        if (amount <= 0) return

        viewModelScope.launch {
            val timestamp = System.currentTimeMillis()

            waterRepository.addEntry(
                WaterEntry(
                    id = 0,
                    amount = amount,
                    timestamp = timestamp
                )
            )
        }
    }
}