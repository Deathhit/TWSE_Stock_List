package com.deathhit.data.twse.stock

import com.deathhit.core.twse_datastore.type.StockOrder

fun StockOrder.toDO() = when (this) {
    StockOrder.BY_CODE_ASC -> com.deathhit.domain.twse.type.StockOrder.BY_CODE_ASC
    StockOrder.BY_CODE_DESC -> com.deathhit.domain.twse.type.StockOrder.BY_CODE_DESC
}

fun StockOrder.toEntity() = when (this) {
    StockOrder.BY_CODE_ASC -> com.deathhit.core.twse_database.type.StockOrder.BY_CODE_ASC
    StockOrder.BY_CODE_DESC -> com.deathhit.core.twse_database.type.StockOrder.BY_CODE_DESC
}