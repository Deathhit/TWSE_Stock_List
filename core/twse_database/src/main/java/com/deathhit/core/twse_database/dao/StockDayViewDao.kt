package com.deathhit.core.twse_database.dao

import androidx.room3.Query
import com.deathhit.core.twse_database.view.StockDayView
import kotlinx.coroutines.flow.Flow

interface StockDayViewDao {
    @Query("SELECT * FROM StockDayView")
    fun getEntitiesFlow(): Flow<List<StockDayView>>
}