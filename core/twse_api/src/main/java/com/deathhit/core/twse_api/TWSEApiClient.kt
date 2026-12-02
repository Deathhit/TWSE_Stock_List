package com.deathhit.core.twse_api

import com.deathhit.core.twse_api.service.ExchangeReportService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class TWSEApiClient(serverUrl: String) {
    private val retrofit = Retrofit.Builder()
        .addConverterFactory(GsonConverterFactory.create())
        .baseUrl(serverUrl)
        .build()

    fun createExchangeReportService(): ExchangeReportService =
        retrofit.create(ExchangeReportService::class.java)
}