package org.example.project

import android.app.Application
import org.example.project.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger(Level.DEBUG) // ganti Level.ERROR untuk release
            androidContext(this@MyApplication)
            modules(
                org.example.project.di.commonModule,
                org.example.project.di.platformModule
            )
        }
    }
}