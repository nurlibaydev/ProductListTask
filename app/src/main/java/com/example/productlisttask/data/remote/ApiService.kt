package com.example.productlisttask.data.remote

import com.example.productlisttask.data.remote.model.ProductData
import retrofit2.Response
import retrofit2.http.GET

internal interface ApiService {

    @GET("/products")
    suspend fun getProductList(): Response<List<ProductData>>
}
