package com.example.myapplicationlab1.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.myapplicationlab1.data.entity.PredictionEntity
import com.example.myapplicationlab1.models.Prediction
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

@Dao
interface PredictionDao {

    @Query("SELECT * FROM prediction WHERE zodiacId = :zodiacId")
    fun getPredictionsForZodiac(zodiacId: Int): Flow<List<PredictionEntity>>

    @Query("SELECT * FROM prediction WHERE zodiacId = :zodiacId AND date = :date LIMIT 1")
    fun getPredictionForDate(zodiacId: Int, date: LocalDate): Flow<PredictionEntity?>

    @Insert
    suspend fun insert(prediction: PredictionEntity)

    @Update
    suspend fun update(prediction: PredictionEntity)

    @Delete
    suspend fun delete(prediction: PredictionEntity)
}

