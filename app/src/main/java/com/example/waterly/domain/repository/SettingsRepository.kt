package com.example.waterly.domain.repository

import com.example.waterly.domain.model.MeasurementUnit
import com.example.waterly.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {

    val themeMode: Flow<ThemeMode>

    suspend fun saveThemeMode(themeMode: ThemeMode)

    val dailyGoal: Flow<Int>

    suspend fun saveDailyGoal(goal: Int)

    val measurementUnit: Flow<MeasurementUnit>

    suspend fun saveMeasurementUnit(unit: MeasurementUnit)
}