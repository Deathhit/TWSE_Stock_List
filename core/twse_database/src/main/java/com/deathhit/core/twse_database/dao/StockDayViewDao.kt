package com.deathhit.core.twse_database.dao

import androidx.room3.Query
import com.deathhit.core.twse_database.Column
import com.deathhit.core.twse_database.type.StockOrder
import com.deathhit.core.twse_database.view.StockDayView
import kotlinx.coroutines.flow.Flow

interface StockDayViewDao {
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
}