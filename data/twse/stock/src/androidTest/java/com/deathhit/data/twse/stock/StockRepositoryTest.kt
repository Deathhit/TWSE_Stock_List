package com.deathhit.data.twse.stock

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.SmallTest
import androidx.test.platform.app.InstrumentationRegistry
import com.deathhit.core.twse_api.dto.BWIBBU
import com.deathhit.core.twse_api.dto.StockDayAll
import com.deathhit.core.twse_api.dto.StockDayAvgAll
import com.deathhit.core.twse_api.service.ExchangeReportService
import com.deathhit.core.twse_database.TWSEDatabase
import com.deathhit.core.twse_database.dao.StockDayViewDao
import com.deathhit.core.twse_datastore.TWSEDatastore
import com.deathhit.domain.twse.type.StockOrder
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
@SmallTest
class StockRepositoryTest {
    private lateinit var stockDayViewDao: StockDayViewDao
    private lateinit var twseDatabase: TWSEDatabase

    @Before
    fun before() {
        twseDatabase = TWSEDatabase.buildInMemory()

        stockDayViewDao = twseDatabase.stockDayViewDao()
    }

    @After
    fun after() {
        twseDatabase.close()
        runBlocking { twseDatastore.clear() }
    }

    @Test
    fun testFetchStocks() = runTest {
        //Given
        val repository = StockRepositoryImpl(
            exchangeReportService = exchangeReportService,
            stockDayViewDao = stockDayViewDao,
            twseDatastore = twseDatastore
        )

        //When
        repository.fetchStocks()

        //Then
        val entities =
            stockDayViewDao.getEntitiesFlow(stockOrder = StockOrder.entries.random().toEntity())
                .first()

        assert(entities.size == exchangeReportService.getBWIBBUAll().size)
        assert(entities.size == exchangeReportService.getStockDayAll().size)
        assert(entities.size == exchangeReportService.getStockDayAvgAll().size)
    }

    @Test
    fun testGetStockFlow() = runTest {
        //Given
        val code = exchangeReportService.getStockDayAll().random().code.toIntOrNull() ?: -1
        val repository = StockRepositoryImpl(
            exchangeReportService = exchangeReportService,
            stockDayViewDao = stockDayViewDao,
            twseDatastore = twseDatastore
        )

        //When
        repository.fetchStocks()

        val result = repository.getStockFlow(code = code).first()

        //Then
        assert(result?.code == code)
    }

    @Test
    fun testGetStockListFlow() = runTest {
        //Given
        val repository = StockRepositoryImpl(
            exchangeReportService = exchangeReportService,
            stockDayViewDao = stockDayViewDao,
            twseDatastore = twseDatastore
        )

        //When
        repository.fetchStocks()

        val result = repository.getStockListFlow().first()

        //Then
        assert(result.size == exchangeReportService.getBWIBBUAll().size)
        assert(result.size == exchangeReportService.getStockDayAll().size)
        assert(result.size == exchangeReportService.getStockDayAvgAll().size)
    }

    @Test
    fun testSetStockOrder() = runTest {
        //Given
        val stockOrder = StockOrder.entries.random()
        val repository = StockRepositoryImpl(
            exchangeReportService = exchangeReportService,
            stockDayViewDao = stockDayViewDao,
            twseDatastore = twseDatastore
        )

        //When
        repository.setStockOrder(value = stockOrder)

        //Then
        val datastoreValue = twseDatastore.stockOrder.first()

        assert(datastoreValue == stockOrder.toDatastoreType())
    }

    companion object {
        private val exchangeReportService = object : ExchangeReportService {
            override suspend fun getBWIBBUAll(): List<BWIBBU> = listOf(
                BWIBBU(
                    date = "date1",
                    code = "1111",
                    name = "name1",
                    peRatio = "1.0",
                    dividendYield = "1.0",
                    pbRatio = "1.0"
                ),
                BWIBBU(
                    date = "date2",
                    code = "2222",
                    name = "name2",
                    peRatio = "2.0",
                    dividendYield = "2.0",
                    pbRatio = "2.0"
                )
            )

            override suspend fun getStockDayAll(): List<StockDayAll> = listOf(
                StockDayAll(
                    date = "date1",
                    code = "1111",
                    name = "name1",
                    tradeVolume = "1000",
                    tradeValue = "1000",
                    openingPrice = "1.0",
                    highestPrice = "1.0",
                    lowestPrice = "1.0",
                    closingPrice = "1.0",
                    change = "1.0",
                    transaction = "1000",
                ),
                StockDayAll(
                    date = "date2",
                    code = "2222",
                    name = "name2",
                    tradeVolume = "2000",
                    tradeValue = "2000",
                    openingPrice = "2.0",
                    highestPrice = "2.0",
                    lowestPrice = "2.0",
                    closingPrice = "2.0",
                    change = "2.0",
                    transaction = "2000",
                )
            )

            override suspend fun getStockDayAvgAll(): List<StockDayAvgAll> = listOf(
                StockDayAvgAll(
                    date = "date1",
                    code = "1111",
                    name = "name1",
                    closingPrice = "1.0",
                    monthlyAveragePrice = "1.0"
                ),
                StockDayAvgAll(
                    date = "date2",
                    code = "2222",
                    name = "name2",
                    closingPrice = "2.0",
                    monthlyAveragePrice = "2.0"
                )
            )
        }

        private val twseDatastore by lazy {
            InstrumentationRegistry.getInstrumentation().context.let { context ->
                TWSEDatastore(context = context, name = "TestTWSEDatastore")
            }
        }
    }
}