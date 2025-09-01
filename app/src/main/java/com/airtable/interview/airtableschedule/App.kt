package com.airtable.interview.airtableschedule

import android.app.Application
import com.airtable.interview.airtableschedule.di.timelineModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class App: Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@App)
            modules(timelineModule)
        }
    }
}