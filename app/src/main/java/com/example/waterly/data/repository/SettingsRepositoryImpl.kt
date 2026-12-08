package com.example.waterly.data.repository

import com.example.waterly.core.datastore.ThemePreferences
import com.example.waterly.core.datastore.WaterGoalPreferences
import com.example.waterly.domain.model.MeasurementUnit
import com.example.waterly.domain.model.ThemeMode
import com.example.waterly.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow

class SettingsRepositoryImpl(
    private val themePreferences: ThemePreferences,
    private val waterGoalPreferences: WaterGoalPreferences
) : SettingsRepository {

    override val themeMode: Flow<ThemeMode>
        get() = themePreferences.themeMode

    override suspend fun saveThemeMode(themeMode: ThemeMode) {
        themePreferences.saveThemeMode(themeMode)
    }

    override val dailyGoal: Flow<Int>
        get() = waterGoalPreferences.dailyGoal

    override suspend fun saveDailyGoal(goal: Int) {
        waterGoalPreferences.saveDailyGoal(goal)
    }

    override val measurementUnit: Flow<MeasurementUnit>
        get() = waterGoalPreferences.measurementUnit

    override suspend fun saveMeasurementUnit(unit: MeasurementUnit) {
        waterGoalPreferences.saveMeasurementUnit(unit)
    }
}