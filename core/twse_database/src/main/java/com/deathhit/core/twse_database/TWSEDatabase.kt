package com.deathhit.core.twse_database

import androidx.room3.ColumnTypeConverters
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.deathhit.core.twse_database.dao.BWIBBUDao
import com.deathhit.core.twse_database.dao.StockDayAvgDao
import com.deathhit.core.twse_database.dao.StockDayDao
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
    abstract fun bwibbuDao(): BWIBBUDao
    abstract fun stockDayAvgDao(): StockDayAvgDao
    abstract fun stockDayDao(): StockDayDao
    abstract fun stockDayViewDao(): StockDayViewDao

    companion object {
        fun build() = Room.inMemoryDatabaseBuilder<TWSEDatabase>().applyCommonConfigs().build()
    }
}

internal fun RoomDatabase.Builder<TWSEDatabase>.applyCommonConfigs(): RoomDatabase.Builder<TWSEDatabase> =
    setDriver(BundledSQLiteDriver()).setQueryCoroutineContext(Dispatchers.IO)