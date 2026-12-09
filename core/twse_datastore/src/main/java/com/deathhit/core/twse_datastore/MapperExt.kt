package com.deathhit.core.twse_datastore

import com.deathhit.core.twse_datastore.type.StockOrder

internal fun Int?.toStockOrder() = when(this) {
    StockOrder.Id.BY_CODE_ASC -> StockOrder.BY_CODE_ASC
    else -> StockOrder.BY_CODE_DESC
}