package com.deathhit.core.twse_api.service

import com.deathhit.core.twse_api.dto.BWIBBU
import com.deathhit.core.twse_api.dto.StockDayAll
import com.deathhit.core.twse_api.dto.StockDayAvgAll
import retrofit2.http.GET
import retrofit2.http.Headers

interface ExchangeReportService {
    @Headers("Accept: application/json")
    @GET("exchangeReport/BWIBBU_ALL")
    suspend fun getBWIBBUAll(): List<BWIBBU>

    @Headers("Accept: application/json")
    @GET("exchangeReport/STOCK_DAY_ALL")
    suspend fun getStockDayAll(): List<StockDayAll>

    @Headers("Accept: application/json")
    @GET("exchangeReport/STOCK_DAY_AVG_ALL")
    suspend fun getStockDayAvgAll(): List<StockDayAvgAll>
}