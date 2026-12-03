package com.example.waterly.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "water_entries")
data class WaterEntryEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val amount: Int,

    val timestamp: Long
)