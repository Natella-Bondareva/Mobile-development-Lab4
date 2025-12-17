package com.example.myapplicationlab1.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.myapplicationlab1.data.dao.PredictionDao
import com.example.myapplicationlab1.data.dao.ZodiacDao
import com.example.myapplicationlab1.data.entity.PredictionEntity
import com.example.myapplicationlab1.data.entity.ZodiacEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [ZodiacEntity::class, PredictionEntity::class],
    version = 1
)
@TypeConverters(Converters::class) // <- ось сюди
abstract class AppDatabase : RoomDatabase() {

    abstract fun zodiacDao(): ZodiacDao
    abstract fun predictionDao(): PredictionDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "zodiac_db"
                )
                    .addCallback(object : Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)

                            INSTANCE?.let { database ->
                                CoroutineScope(Dispatchers.IO).launch {
                                    database.zodiacDao()
                                        .insertAll(prepopulateZodiacs())
                                }
                            }
                        }
                    })
                    .build()
                    .also { INSTANCE = it }
            }
    }
}
fun prepopulateZodiacs() = listOf(
    ZodiacEntity(1,"Овен", "21.03 – 19.04", "♈"),
    ZodiacEntity(2,"Телець", "20.04 – 20.05", "♉"),
    ZodiacEntity(3,"Близнюки", "21.05 – 20.06", "♊"),
    ZodiacEntity(4,"Рак", "21.06 – 22.07", "♋"),
    ZodiacEntity(5,"Лев", "23.07 – 22.08", "♌"),
    ZodiacEntity(6,"Діва", "23.08 – 22.09", "♍"),
    ZodiacEntity(7,"Терези", "23.09 – 22.10", "♎"),
    ZodiacEntity(8,"Скорпіон", "23.10 – 21.11", "♏"),
    ZodiacEntity(9,"Стрілець", "22.11 – 21.12", "♐"),
    ZodiacEntity(10,"Козоріг", "22.12 – 19.01", "♑"),
    ZodiacEntity(11,"Водолій", "20.01 – 18.02", "♒"),
    ZodiacEntity(12,"Риби", "19.02 – 20.03", "♓")
)
