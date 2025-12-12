package com.example.productlisttask.data.core.interceptor

import okhttp3.Interceptor
import okhttp3.Response

class HeaderInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {

        val currRequest = chain.request()
        val requestBuilder = currRequest.newBuilder()
        requestBuilder
            .addHeader("Content-Type", "application/json")
            .header("Connection", "close")

        return chain.proceed(requestBuilder.build())
    }
}
