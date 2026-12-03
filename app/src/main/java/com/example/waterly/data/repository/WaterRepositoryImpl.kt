package com.example.waterly.data.repository

import com.example.waterly.data.local.WaterEntryDao
import com.example.waterly.data.local.WaterEntryEntity
import com.example.waterly.domain.model.WaterEntry
import com.example.waterly.domain.repository.WaterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class WaterRepositoryImpl(
    private val waterEntryDao: WaterEntryDao
) : WaterRepository {

    override fun getEntriesForDay(
        startOfDay: Long,
        startOfNextDay: Long
    ): Flow<List<WaterEntry>> {
        return waterEntryDao.getEntriesForDay(
            startOfDay,
            startOfNextDay
        ).map { entries ->
            entries.map { entity ->
                WaterEntry(
                    id = entity.id,
                    amount = entity.amount,
                    timestamp = entity.timestamp
                )
            }
        }
    }

    override fun getAllEntries(): Flow<List<WaterEntry>> {
        return waterEntryDao.getAllEntries().map { entries ->
            entries.map { entity ->
                WaterEntry(
                    id = entity.id,
                    amount = entity.amount,
                    timestamp = entity.timestamp
                )
            }
        }
    }

    override suspend fun addEntry(entry: WaterEntry) {
        waterEntryDao.insertEntry(
            WaterEntryEntity(
                amount = entry.amount,
                timestamp = entry.timestamp
            )
        )
    }

    override suspend fun deleteEntry(entryId: Long) {
        waterEntryDao.deleteEntry(entryId)
    }

    override suspend fun deleteAllEntries() {
        waterEntryDao.deleteAllEntries()
    }

    override suspend fun deleteEntriesForDay(
        startOfDay: Long,
        startOfNextDay: Long
    ) {
        waterEntryDao.deleteEntriesForDay(
            startOfDay,
            startOfNextDay
        )
    }
}