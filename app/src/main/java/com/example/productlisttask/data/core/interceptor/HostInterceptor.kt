package com.example.productlisttask.data.core.interceptor

import com.example.productlisttask.data.core.BASE_URL
import okhttp3.HttpUrl
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response

class HostInterceptor : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val host: HttpUrl? = BASE_URL.toHttpUrlOrNull()

        val newRequest: Request = host?.let {
            val newUrl = chain.request().url.newBuilder()
                .scheme(it.scheme)
                .host(it.toUrl().toURI().host)
                .port(it.port)
                .build()

            return@let chain.request().newBuilder()
                .url(newUrl)
                .build()
        } ?: chain.request()

        return chain.proceed(newRequest)
    }
}
