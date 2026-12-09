package com.deathhit.app.twse_stock_list.di

import com.deathhit.core.singleton.Singleton
import com.deathhit.core.twse_api.service.ExchangeReportService
import com.deathhit.core.twse_database.dao.StockDayViewDao
import com.deathhit.core.twse_datastore.TWSEDatastore
import com.deathhit.data.twse.stock.StockRepositoryImpl
import com.deathhit.domain.twse.StockRepository

object DataModule {
    fun install() {
        val exchangeReportService = Singleton.get(clazz = ExchangeReportService::class)
        val stockDayViewDao = Singleton.get(clazz = StockDayViewDao::class)
        val twseDatastore = Singleton.get(clazz = TWSEDatastore::class)

        Singleton.provide(
            clazz = StockRepository::class, instance = StockRepositoryImpl(
                exchangeReportService = exchangeReportService,
                stockDayViewDao = stockDayViewDao,
                twseDatastore = twseDatastore
            )
        )
    }
}