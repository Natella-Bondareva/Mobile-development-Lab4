package com.example.myapplicationlab1.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.myapplicationlab1.data.dao.PredictionDao
import com.example.myapplicationlab1.data.dao.ZodiacDao
import com.example.myapplicationlab1.data.entity.PredictionEntity
import com.example.myapplicationlab1.data.entity.ZodiacEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

class ManagePredictionsViewModel(
    private val zodiacDao: ZodiacDao,
    private val predictionDao: PredictionDao
) : ViewModel() {

    private val _selectedZodiacId = MutableStateFlow<Int?>(null)
    val selectedZodiacId: StateFlow<Int?> = _selectedZodiacId

    val zodiacs: Flow<List<ZodiacEntity>> = zodiacDao.getAllZodiacs()

    val predictions: StateFlow<List<PredictionEntity>> = _selectedZodiacId
        .flatMapLatest { zodiacId ->
            if (zodiacId != null) {
                predictionDao.getPredictionsForZodiac(zodiacId)
            } else {
                flowOf(emptyList())
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun selectZodiac(zodiacId: Int) {
        _selectedZodiacId.value = zodiacId
    }

    fun clearSelectedZodiac() {
        _selectedZodiacId.value = null
    }

    fun addPrediction(text: String, date: LocalDate) {
        val zodiacId = _selectedZodiacId.value ?: return
        if (text.isBlank()) return

        viewModelScope.launch {
            predictionDao.insert(
                PredictionEntity(
                    zodiacId = zodiacId,
                    text = text,
                    date = date
                )
            )
        }
    }

    fun updatePrediction(prediction: PredictionEntity) {
        viewModelScope.launch {
            predictionDao.update(prediction)
        }
    }

    fun deletePrediction(prediction: PredictionEntity) {
        viewModelScope.launch {
            predictionDao.delete(prediction)
        }
    }
}

class ManagePredictionsViewModelFactory(
    private val zodiacDao: ZodiacDao,
    private val predictionDao: PredictionDao
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ManagePredictionsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ManagePredictionsViewModel(zodiacDao, predictionDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}