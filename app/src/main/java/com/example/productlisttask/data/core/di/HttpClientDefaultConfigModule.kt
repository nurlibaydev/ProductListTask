package com.example.productlisttask.data.core.di

import com.example.productlisttask.data.core.config.OkHttpClientConfig
import com.example.productlisttask.data.core.interceptor.HeaderInterceptor
import okhttp3.OkHttpClient
import okhttp3.Protocol
import org.koin.core.parameter.parametersOf
import org.koin.dsl.module
import java.util.concurrent.TimeUnit

internal val HttpClientModule = module {
    includes(HttpClientBuilderModule)

    single {
        val config = OkHttpClientConfig {
            retryOnConnectionFailure(false)
            writeTimeout(OKHTTP_TIMEOUT, TimeUnit.SECONDS)
            protocols(listOf(Protocol.HTTP_1_1))
            addInterceptor(get<HeaderInterceptor>())
        }
        get<OkHttpClient.Builder>(parameters = { parametersOf(config) }).build()
    }
}
