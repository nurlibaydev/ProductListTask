package com.example.productlisttask.data.core.di

import com.example.productlisttask.data.core.interceptor.HeaderInterceptor
import com.example.productlisttask.data.core.interceptor.HostInterceptor
import com.localebro.okhttpprofiler.OkHttpProfilerInterceptor
import com.mocklets.pluto.PlutoInterceptor
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

internal val InterceptorModule = module {
    factoryOf(::HostInterceptor)
    factoryOf(::HeaderInterceptor)
    factory { PlutoInterceptor() }
    factory { OkHttpProfilerInterceptor() }
    factory { HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY } }
}
