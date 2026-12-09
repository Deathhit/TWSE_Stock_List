package com.deathhit.app.twse_stock_list.di

import android.content.Context
import com.deathhit.core.singleton.Singleton
import com.deathhit.core.twse_datastore.TWSEDatastore

object TWSEDatastoreModule {
    fun install(context: Context) {
        Singleton.provide(
            clazz = TWSEDatastore::class,
            TWSEDatastore(
                context = context,
                name = "TWSEDatastore_aaacc773f64c82544421455f591989e4"
            )
        )
    }
}