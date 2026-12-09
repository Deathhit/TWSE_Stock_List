package com.deathhit.app.twse_stock_list.di

import android.content.Context

object TWSEDependencies {
    fun install(context: Context) {
        TWSEApiModule.install()
        TWSEDatabaseModule.install(context = context)
        TWSEDatastoreModule.install(context = context)

        DataModule.install()
    }
}