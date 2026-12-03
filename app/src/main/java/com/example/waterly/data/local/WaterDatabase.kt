package com.example.waterly.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [WaterEntryEntity::class],
    version = 1,
    exportSchema = false
)
abstract class WaterDatabase : RoomDatabase() {

    abstract fun waterEntryDao(): WaterEntryDao
}