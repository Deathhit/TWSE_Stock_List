package com.deathhit.data.twse.stock

import com.deathhit.core.twse_api.service.ExchangeReportService
import com.deathhit.core.twse_database.dao.StockDayViewDao
import com.deathhit.core.twse_datastore.TWSEDatastore
import com.deathhit.domain.twse.StockRepository
import com.deathhit.domain.twse.model.StockDO
import com.deathhit.domain.twse.type.StockOrder
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map

@OptIn(ExperimentalCoroutinesApi::class)
class StockRepositoryImpl(
    private val exchangeReportService: ExchangeReportService,
    private val stockDayViewDao: StockDayViewDao,
    private val twseDatastore: TWSEDatastore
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

    override fun getStockFlow(code: Int): Flow<StockDO?> =
        stockDayViewDao.getEntityFlow(code = code).map { it?.toDO() }

    override fun getStockListFlow(): Flow<List<StockDO>> =
        twseDatastore.stockOrder.flatMapLatest { stockOrder ->
            stockDayViewDao.getEntitiesFlow(stockOrder = stockOrder.toEntity())
                .map { list -> list.map { it.toDO() } }
        }

    override fun getStockOrderFlow(): Flow<StockOrder> = twseDatastore.stockOrder.map { it.toDO() }

    override suspend fun setStockOrder(value: StockOrder?) {
        twseDatastore.setStockOrder(value?.toDatastoreType())
    }
}