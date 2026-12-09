package com.deathhit.data.twse.stock

import com.deathhit.core.twse_api.service.ExchangeReportService
import com.deathhit.core.twse_database.dao.StockDayViewDao
import com.deathhit.domain.twse.StockRepository
import com.deathhit.domain.twse.model.StockDO
import com.deathhit.domain.twse.type.StockOrder
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class StockRepositoryImpl(
    private val exchangeReportService: ExchangeReportService,
    private val stockDayViewDao: StockDayViewDao
) : StockRepository {
    override suspend fun fetchStocks() {
        val bwibbuList = exchangeReportService.getBWIBBUAll()
        val stockDayAvgList = exchangeReportService.getStockDayAvgAll()
        val stockDayList = exchangeReportService.getStockDayAll()

        stockDayViewDao.refreshStockDayViews(
            bwibbuEntities = bwibbuList.filterNot { it.code.toIntOrNull() == null }
                .map { it.toEntity() },
            stockDayAvgEntities = stockDayAvgList.filterNot { it.code.toIntOrNull() == null }
                .map { it.toEntity() },
            stockDayEntities = stockDayList.filterNot { it.code.toIntOrNull() == null }
                .map { it.toEntity() }
        )
    }

    override fun getStockFlow(code: String): Flow<StockDO?> =
        stockDayViewDao.getEntityFlow(code = code).map { it?.toDO() }

    override fun getStockListFlow(stockOrder: StockOrder): Flow<List<StockDO>> =
        stockDayViewDao.getEntitiesFlow(stockOrder = stockOrder.toEntity())
            .map { list -> list.map { it.toDO() } }
}