package com.deathhit.app.twse_stock_list.di

import android.content.Context
import com.deathhit.core.singleton.Singleton
import com.deathhit.core.twse_database.TWSEDatabase
import com.deathhit.core.twse_database.dao.StockDayViewDao

internal object TWSEDatabaseModule {
    fun install(context: Context) {
        val database = TWSEDatabase.build(context = context, name = "TWSEDatabase_5bcgg773f64c8254ab8b45f8d91989e4")

        Singleton.provide(
            clazz = StockDayViewDao::class,
            instance = database.stockDayViewDao()
        )
    }
}