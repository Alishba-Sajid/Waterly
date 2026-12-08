package com.example.waterly.core.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.waterly.domain.model.MeasurementUnit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class WaterGoalPreferences(
    private val context: Context
) {

    companion object {
        private val DAILY_GOAL_KEY = intPreferencesKey("daily_water_goal")
        private val MEASUREMENT_UNIT_KEY = stringPreferencesKey("measurement_unit")

        const val DEFAULT_DAILY_GOAL = 2000
    }

    val dailyGoal: Flow<Int> =
        context.waterlyDataStore.data.map { preferences ->
            preferences[DAILY_GOAL_KEY] ?: DEFAULT_DAILY_GOAL
        }

    suspend fun saveDailyGoal(goal: Int) {
        if (goal <= 0) return

        context.waterlyDataStore.edit { preferences ->
            preferences[DAILY_GOAL_KEY] = goal
        }
    }

    val measurementUnit: Flow<MeasurementUnit> =
        context.waterlyDataStore.data.map { preferences ->

            val savedUnit = preferences[MEASUREMENT_UNIT_KEY]

            runCatching {
                MeasurementUnit.valueOf(
                    savedUnit ?: MeasurementUnit.ML.name
                )
            }.getOrDefault(MeasurementUnit.ML)
        }

    suspend fun saveMeasurementUnit(unit: MeasurementUnit) {
        context.waterlyDataStore.edit { preferences ->
            preferences[MEASUREMENT_UNIT_KEY] = unit.name
        }
    }
}
