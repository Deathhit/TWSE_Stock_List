package com.deathhit.app.twse_stock_list

import android.app.Application
import com.deathhit.app.twse_stock_list.di.TWSEDependencies

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        TWSEDependencies.install(context = this)
    }
}