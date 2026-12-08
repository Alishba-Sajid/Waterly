
package com.example.waterly.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.waterly.domain.model.MeasurementUnit
import com.example.waterly.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class WaterGoalViewModel(
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    val dailyGoal = settingsRepository.dailyGoal.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 2000
    )

    val measurementUnit = settingsRepository.measurementUnit.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MeasurementUnit.ML
    )

    fun updateDailyGoal(goal: Int) {
        viewModelScope.launch {
            settingsRepository.saveDailyGoal(goal)
        }
    }

    fun updateMeasurementUnit(unit: MeasurementUnit) {
        viewModelScope.launch {
            settingsRepository.saveMeasurementUnit(unit)
        }
    }
}
