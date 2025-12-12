package com.example.productlisttask.presentation

import android.app.Application
import com.example.productlisttask.di.koin.initKoin

class Application : Application() {

    override fun onCreate() {
        super.onCreate()

        initKoin()
    }
}