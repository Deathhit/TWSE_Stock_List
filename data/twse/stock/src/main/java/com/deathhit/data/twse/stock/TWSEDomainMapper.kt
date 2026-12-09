package com.deathhit.data.twse.stock

import com.deathhit.domain.twse.type.StockOrder

fun StockOrder.toDatastoreType() = when (this) {
    StockOrder.BY_CODE_ASC -> com.deathhit.core.twse_datastore.type.StockOrder.BY_CODE_ASC
    StockOrder.BY_CODE_DESC -> com.deathhit.core.twse_datastore.type.StockOrder.BY_CODE_DESC
}

fun StockOrder.toEntity() = when (this) {
    StockOrder.BY_CODE_ASC -> com.deathhit.core.twse_database.type.StockOrder.BY_CODE_ASC
    StockOrder.BY_CODE_DESC -> com.deathhit.core.twse_database.type.StockOrder.BY_CODE_DESC
}