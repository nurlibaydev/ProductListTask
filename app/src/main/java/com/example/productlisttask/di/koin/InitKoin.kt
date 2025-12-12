package com.example.productlisttask.di.koin

import android.app.Application
import com.example.productlisttask.data.di.ProductModule
import org.koin.core.context.GlobalContext

fun Application.initKoin() {
    GlobalContext.startKoin {
//        androidLogger()
//        androidContext(this@initKoin)
        modules(
            AppCoreModule,
            PresentationModule,
            ProductModule
        )
    }
}
