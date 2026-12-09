package com.deathhit.core.twse_datastore.type

enum class StockOrder(internal val id: Int) {
    BY_CODE_ASC(id = Id.BY_CODE_ASC),
    BY_CODE_DESC(id = Id.BY_CODE_DESC);

    internal object Id {
        const val BY_CODE_ASC = 1000
        const val BY_CODE_DESC = 2000
    }
}