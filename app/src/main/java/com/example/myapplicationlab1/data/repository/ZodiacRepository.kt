package com.example.myapplicationlab1.data.repository

import com.example.myapplicationlab1.data.dao.PredictionDao
import com.example.myapplicationlab1.data.dao.ZodiacDao
import com.example.myapplicationlab1.data.entity.PredictionEntity
import com.example.myapplicationlab1.data.entity.ZodiacEntity
import com.example.myapplicationlab1.models.Prediction
import com.example.myapplicationlab1.models.ZodiacSign
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class ZodiacRepository(
    private val zodiacDao: ZodiacDao,
    private val predictionDao: PredictionDao
) {

    fun getAllZodiacs(): Flow<List<ZodiacEntity>> = zodiacDao.getAllZodiacs()

    suspend fun getPredictionForDate(zodiacId: Int, date: LocalDate) =
        predictionDao.getPredictionForDate(zodiacId, date)

    suspend fun addPrediction(prediction: PredictionEntity) = predictionDao.insert(prediction)

    suspend fun deletePrediction(prediction: PredictionEntity) = predictionDao.delete(prediction)
}

