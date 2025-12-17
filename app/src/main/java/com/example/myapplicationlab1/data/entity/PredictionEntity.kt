package com.example.myapplicationlab1.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(
    tableName = "prediction",
    foreignKeys = [
        ForeignKey(
            entity = ZodiacEntity::class,
            parentColumns = ["id"],
            childColumns = ["zodiacId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class PredictionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val zodiacId: Int,
    val text: String,
    val date: LocalDate
)

