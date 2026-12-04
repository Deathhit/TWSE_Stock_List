package com.deathhit.core.twse_database.dao

import androidx.room3.Upsert
import com.deathhit.core.twse_database.entity.StockDayEntity

interface StockDayDao {
    @Upsert
    fun upsert(entities: List<StockDayEntity>)
}