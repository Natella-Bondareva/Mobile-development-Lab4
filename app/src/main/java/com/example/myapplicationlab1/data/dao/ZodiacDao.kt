package com.example.myapplicationlab1.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myapplicationlab1.data.entity.ZodiacEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ZodiacDao {

    @Query("SELECT * FROM zodiac")
    fun getAllZodiacs(): Flow<List<ZodiacEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(zodiacs: List<ZodiacEntity>)
}
