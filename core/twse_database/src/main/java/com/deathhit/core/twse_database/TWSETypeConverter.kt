package com.deathhit.core.twse_database

import androidx.room3.ColumnTypeConverter
import androidx.room3.ProvidedColumnTypeConverter
import com.deathhit.core.twse_database.type.StockOrder

@ProvidedColumnTypeConverter
internal object TWSETypeConverter {
    @ColumnTypeConverter
    fun fromStockOrder(value: StockOrder?) = value?.id

    @ColumnTypeConverter
    fun toStockOrder(value: Int?) = when (value) {
        StockOrder.BY_CODE_ASC.id -> StockOrder.BY_CODE_ASC
        StockOrder.BY_CODE_DESC.id -> StockOrder.BY_CODE_DESC
        else -> null
    }
}