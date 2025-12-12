package com.example.productlisttask.data.core.di

import com.mocklets.pluto.PlutoInterceptor
import okhttp3.OkHttpClient
import org.koin.dsl.module
import com.example.productlisttask.data.core.config.OkHttpClientConfig
import com.example.productlisttask.data.core.config.configure
import com.localebro.okhttpprofiler.OkHttpProfilerInterceptor
import okhttp3.logging.HttpLoggingInterceptor
import java.util.concurrent.TimeUnit

const val OKHTTP_TIMEOUT = 60L

val HttpClientBuilderModule = module {
    includes(InterceptorModule)

    factory { (config: OkHttpClientConfig) ->
        OkHttpClient().newBuilder()
            .connectTimeout(OKHTTP_TIMEOUT, TimeUnit.SECONDS)
            .readTimeout(OKHTTP_TIMEOUT, TimeUnit.SECONDS)
            .configure(config)
            .apply {
                addInterceptor(get<PlutoInterceptor>())
                addInterceptor(get<OkHttpProfilerInterceptor>())
                addInterceptor(get<HttpLoggingInterceptor>())
            }
    }
}
