package com.deathhit.domain.twse

import com.deathhit.domain.twse.model.StockDO
import com.deathhit.domain.twse.type.StockOrder
import kotlinx.coroutines.flow.Flow

interface StockRepository {
    suspend fun fetchStocks()
    fun getStockFlow(code: Int): Flow<StockDO?>
    fun getStockListFlow(): Flow<List<StockDO>>
    fun getStockOrderFlow(): Flow<StockOrder>
    suspend fun setStockOrder(value: StockOrder?)
}