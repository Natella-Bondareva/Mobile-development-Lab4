package com.example.myapplicationlab1.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "zodiac")
data class ZodiacEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val dateRange: String,
    val emoji: String
)

