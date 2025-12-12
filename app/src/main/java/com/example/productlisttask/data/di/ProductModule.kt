package com.example.productlisttask.data.di

import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.create
import com.example.productlisttask.data.remote.ApiService
import com.example.productlisttask.data.ProductRepository

val ProductModule = module {
    single<ApiService> { get<Retrofit>().create() }
    singleOf(::ProductRepository)
}
