package com.deathhit.domain.twse

import com.deathhit.domain.twse.model.StockDO
import com.deathhit.domain.twse.type.StockOrder
import kotlinx.coroutines.flow.Flow

interface StockRepository {
    suspend fun fetchStocks()
    fun getStockFlow(code: String): Flow<StockDO?>
    fun getStockListFlow(stockOrder: StockOrder): Flow<List<StockDO>>
}