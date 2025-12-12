package com.example.productlisttask.data.core.di

import org.koin.dsl.module

val NetworkModule = module {
    includes(RetrofitModule)
}
