package com.example.myapplicationlab1.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.myapplicationlab1.data.dao.PredictionDao
import com.example.myapplicationlab1.data.dao.ZodiacDao
import com.example.myapplicationlab1.data.entity.ZodiacEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import java.time.LocalDate
import androidx.compose.runtime.State
import androidx.lifecycle.ViewModelProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import androidx.lifecycle.viewModelScope
import com.example.myapplicationlab1.viewmodels.ZodiacListItem
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted


sealed interface ZodiacListItem {
    data class ZodiacItem(val zodiac: ZodiacEntity) : ZodiacListItem
    data class PredictionItem(val zodiacName: String, val text: String) : ZodiacListItem
    data class EmptyPredictionItem(val zodiacName: String) : ZodiacListItem
}

class ZodiacViewModel(
    private val zodiacDao: ZodiacDao,
    private val predictionDao: PredictionDao
) : ViewModel() {

    private val _selectedDate = MutableStateFlow(LocalDate.now())
    val selectedDate: StateFlow<LocalDate> = _selectedDate

    fun nextDay() {
        _selectedDate.value = _selectedDate.value.plusDays(1)
    }

    fun prevDay() {
        _selectedDate.value = _selectedDate.value.minusDays(1)
    }

    val items: StateFlow<List<ZodiacListItem>> = selectedDate
        .flatMapLatest { date ->
            zodiacDao.getAllZodiacs().flatMapLatest { zodiacs ->
                combine(
                    zodiacs.map { zodiac ->
                        predictionDao.getPredictionForDate(zodiac.id, date).map { prediction ->
                            listOf(
                                ZodiacListItem.ZodiacItem(zodiac),
                                if (prediction != null)
                                    ZodiacListItem.PredictionItem(zodiac.name, prediction.text)
                                else
                                    ZodiacListItem.EmptyPredictionItem(zodiac.name)
                            )
                        }
                    }
                ) { it.toList().flatten() }
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}

class ZodiacViewModelFactory(
    private val zodiacDao: ZodiacDao,
    private val predictionDao: PredictionDao
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ZodiacViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ZodiacViewModel(zodiacDao, predictionDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
