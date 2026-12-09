package com.deathhit.core.twse_datastore

import android.content.Context
import androidx.datastore.core.DataStoreFactory
import androidx.datastore.core.FileStorage
import androidx.datastore.preferences.core.PreferencesFileSerializer
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import com.deathhit.core.twse_datastore.type.StockOrder
import kotlinx.coroutines.flow.map

class TWSEDatastore(context: Context, name: String) {
    private val datastore = DataStoreFactory.create(
        storage =
            FileStorage(
                serializer = PreferencesFileSerializer,
                produceFile = { context.filesDir.resolve(name) }
            )
    )
    private val data get() = datastore.data

    val stockOrder get() = data.map { it[Key.stockOrder].toStockOrder() }

    suspend fun clear() {
        datastore.edit {
            it.clear()
        }
    }

    suspend fun setStockOrder(value: StockOrder?) {
        datastore.edit {
            if (value == null)
                it.remove(Key.stockOrder)
            else
                it[Key.stockOrder] = value.id
        }
    }

    private object Key {
        val stockOrder = intPreferencesKey("stockOrder")
    }
}