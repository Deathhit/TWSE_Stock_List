package com.deathhit.app.twse_stock_list.di

import com.deathhit.core.singleton.Singleton
import com.deathhit.core.twse_api.TWSEApiClient
import com.deathhit.core.twse_api.service.ExchangeReportService

internal object TWSEApiModule {
    fun install() {
        val client = TWSEApiClient(serverUrl = "https://openapi.twse.com.tw/v1/")

        Singleton.provide(
            clazz = ExchangeReportService::class,
            instance = client.createExchangeReportService()
        )
    }
}