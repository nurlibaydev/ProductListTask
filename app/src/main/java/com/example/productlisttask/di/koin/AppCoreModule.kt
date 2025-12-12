package com.example.productlisttask.di.koin

import com.example.productlisttask.data.core.di.NetworkModule
import com.example.productlisttask.presentation.ui.MainViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val AppCoreModule = module {
    includes(NetworkModule)
}

val PresentationModule = module {
    viewModelOf(::MainViewModel)
}