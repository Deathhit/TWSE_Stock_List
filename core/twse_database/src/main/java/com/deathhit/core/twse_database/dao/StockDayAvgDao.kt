package com.deathhit.core.twse_database.dao

import androidx.room3.Upsert
import com.deathhit.core.twse_database.entity.StockDayAvgEntity

interface StockDayAvgDao {
    @Upsert
    fun upsert(entities: List<StockDayAvgEntity>)
}