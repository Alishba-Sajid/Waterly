package com.example.waterly.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WaterEntryDao {

    @Insert
    suspend fun insertEntry(entry: WaterEntryEntity)

    @Query("SELECT * FROM water_entries ORDER BY timestamp DESC")
    fun getAllEntries(): Flow<List<WaterEntryEntity>>

    @Query("DELETE FROM water_entries WHERE id = :entryId")
    suspend fun deleteEntry(entryId: Long)

    @Query("DELETE FROM water_entries")
    suspend fun deleteAllEntries()

    @Query("""
    SELECT * FROM water_entries
    WHERE timestamp >= :startOfDay
    AND timestamp < :startOfNextDay
    ORDER BY timestamp DESC
""")

    fun getEntriesForDay(
        startOfDay: Long,
        startOfNextDay: Long
    ): Flow<List<WaterEntryEntity>>

    @Query("""
    DELETE FROM water_entries
    WHERE timestamp >= :startOfDay
    AND timestamp < :startOfNextDay
""")

    suspend fun deleteEntriesForDay(
        startOfDay: Long,
        startOfNextDay: Long
    )
}