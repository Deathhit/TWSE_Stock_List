package com.deathhit.core.twse_api

import com.deathhit.core.twse_api.resources.RESPONSE_GET_BWIBBU_ALL
import com.deathhit.core.twse_api.resources.RESPONSE_GET_STOCK_DAY_ALL
import com.deathhit.core.twse_api.resources.RESPONSE_GET_STOCK_DAY_AVG_ALL
import com.deathhit.core.twse_api.service.ExchangeReportService
import kotlinx.coroutines.test.runTest
import mockwebserver3.MockResponse
import mockwebserver3.MockWebServer
import okhttp3.Headers
import org.junit.After
import org.junit.Before
import org.junit.Test

class ExchangeReportServiceTest {
    private lateinit var mockWebServer: MockWebServer
    private lateinit var service: ExchangeReportService

    @Before
    fun before() {
        mockWebServer = MockWebServer()
        mockWebServer.start()

        service = TWSEApiClient(
            serverUrl = mockWebServer.url("/").toString()
        ).createExchangeReportService()
    }

    @After
    fun after() {
        mockWebServer.close()
    }

    @Test
    fun testGetBWIBBUAll() = runTest {
        //Given
        mockWebServer.enqueue(
            MockResponse(
                code = 200,
                headers = Headers.headersOf("content-type", "application/json"),
                body = RESPONSE_GET_BWIBBU_ALL
            )
        )

        //When
        service.getBWIBBUAll()

        //Then
    }

    @Test
    fun testGetStockDayAll() = runTest {
        //Given
        mockWebServer.enqueue(
            MockResponse(
                code = 200,
                headers = Headers.headersOf("content-type", "application/json"),
                body = RESPONSE_GET_STOCK_DAY_ALL
            )
        )

        //When
        service.getStockDayAll()

        //Then
    }

    @Test
    fun testGetStockDayAvgAll() = runTest {
        //Given
        mockWebServer.enqueue(
            MockResponse(
                code = 200,
                headers = Headers.headersOf("content-type", "application/json"),
                body = RESPONSE_GET_STOCK_DAY_AVG_ALL
            )
        )

        //When
        service.getStockDayAvgAll()

        //Then
    }
}