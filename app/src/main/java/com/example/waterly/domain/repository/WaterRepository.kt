package com.example.waterly.domain.repository

import com.example.waterly.domain.model.WaterEntry
import kotlinx.coroutines.flow.Flow

interface WaterRepository {

    fun getAllEntries(): Flow<List<WaterEntry>>

    fun getEntriesForDay(
        startOfDay: Long,
        startOfNextDay: Long
    ): Flow<List<WaterEntry>>

    suspend fun addEntry(entry: WaterEntry)

    suspend fun deleteEntry(entryId: Long)

    suspend fun deleteAllEntries()

    suspend fun deleteEntriesForDay(
        startOfDay: Long,
        startOfNextDay: Long
    )
}