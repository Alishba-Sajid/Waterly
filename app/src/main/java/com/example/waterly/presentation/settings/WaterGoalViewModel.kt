package com.example.waterly.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.waterly.core.datastore.WaterGoalPreferences
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import com.example.waterly.core.datastore.MeasurementUnit

class WaterGoalViewModel(
    private val waterGoalPreferences: WaterGoalPreferences
) : ViewModel() {

    val dailyGoal = waterGoalPreferences.dailyGoal.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = WaterGoalPreferences.DEFAULT_DAILY_GOAL
    )

    val measurementUnit = waterGoalPreferences.measurementUnit.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MeasurementUnit.ML
    )

    fun updateDailyGoal(goal: Int) {
        viewModelScope.launch {
            waterGoalPreferences.saveDailyGoal(goal)
        }
    }

    fun updateMeasurementUnit(unit: MeasurementUnit) {
        viewModelScope.launch {
            waterGoalPreferences.saveMeasurementUnit(unit)
        }
    }
}


