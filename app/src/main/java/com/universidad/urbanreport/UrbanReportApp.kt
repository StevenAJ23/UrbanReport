package com.universidad.urbanreport

import android.app.Application

class UrbanReportApp : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
