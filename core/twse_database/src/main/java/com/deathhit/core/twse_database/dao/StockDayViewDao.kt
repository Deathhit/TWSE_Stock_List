package com.deathhit.core.twse_database.dao

import androidx.room3.Dao
import androidx.room3.Query
import androidx.room3.Transaction
import androidx.room3.Upsert
import com.deathhit.core.twse_database.Column
import com.deathhit.core.twse_database.entity.BWIBBUEntity
import com.deathhit.core.twse_database.entity.StockDayAvgEntity
import com.deathhit.core.twse_database.entity.StockDayEntity
import com.deathhit.core.twse_database.type.StockOrder
import com.deathhit.core.twse_database.view.StockDayView
import kotlinx.coroutines.flow.Flow

@Dao
interface StockDayViewDao {
    @Query("DELETE FROM BWIBBUEntity")
    fun clearBWIBBUEntities()

    @Query("DELETE FROM StockDayAvgEntity")
    fun clearStockDayAvgEntities()

    @Query("DELETE FROM StockDayEntity")
    fun clearStockDayEntities()

    @Query(
        "SELECT * FROM StockDayView " +
                "WHERE :code = ${Column.CODE}"
    )
    fun getEntityFlow(code: String): Flow<StockDayView?>

    @Query(
        "SELECT * FROM StockDayView " +
                "ORDER BY " +
                "CASE WHEN :stockOrder = ${StockOrder.Id.BY_CODE_ASC} THEN ${Column.CODE} END ASC, " +
                "CASE WHEN :stockOrder = ${StockOrder.Id.BY_CODE_DESC} THEN ${Column.CODE} END DESC"
    )
    fun getEntitiesFlow(stockOrder: StockOrder): Flow<List<StockDayView>>

    @Upsert
    suspend fun upsertBWIBBUEntities(entities: List<BWIBBUEntity>)

    @Upsert
    suspend fun upsertStockDayAvgEntities(entities: List<StockDayAvgEntity>)

    @Upsert
    suspend fun upsertStockDayEntities(entities: List<StockDayEntity>)

    @Transaction
    suspend fun refreshStockDayViews(
        bwibbuEntities: List<BWIBBUEntity>,
        stockDayAvgEntities: List<StockDayAvgEntity>,
        stockDayEntities: List<StockDayEntity>
    ) {
        clearBWIBBUEntities()
        clearStockDayAvgEntities()
        clearStockDayEntities()

        upsertBWIBBUEntities(entities = bwibbuEntities)
        upsertStockDayAvgEntities(entities = stockDayAvgEntities)
        upsertStockDayEntities(entities = stockDayEntities)
    }
}