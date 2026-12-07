package com.deathhit.core.twse_database

import android.content.Context
import androidx.room3.ColumnTypeConverters
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.deathhit.core.twse_database.dao.StockDayViewDao
import com.deathhit.core.twse_database.entity.BWIBBUEntity
import com.deathhit.core.twse_database.entity.StockDayAvgEntity
import com.deathhit.core.twse_database.entity.StockDayEntity
import com.deathhit.core.twse_database.view.StockDayView
import kotlinx.coroutines.Dispatchers

@ColumnTypeConverters(TWSETypeConverter::class)
@Database(
    entities = [
        BWIBBUEntity::class,
        StockDayAvgEntity::class,
        StockDayEntity::class
    ],
    version = 1,
    views = [
        StockDayView::class
    ]
)
abstract class TWSEDatabase : RoomDatabase() {
    abstract fun stockDayViewDao(): StockDayViewDao

    companion object {
        fun build(context: Context, name: String) =
            Room.databaseBuilder<TWSEDatabase>(context = context, name = name).applyCommonConfigs()
                .build()

        fun buildInMemory() =
            Room.inMemoryDatabaseBuilder<TWSEDatabase>().applyCommonConfigs().build()
    }
}

internal fun RoomDatabase.Builder<TWSEDatabase>.applyCommonConfigs(): RoomDatabase.Builder<TWSEDatabase> =
    setDriver(BundledSQLiteDriver()).setQueryCoroutineContext(Dispatchers.IO)