package com.example.productlisttask.data

import com.example.productlisttask.data.remote.ApiService
import com.example.productlisttask.data.remote.model.ProductData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

internal class ProductRepository internal constructor(
    private val api: ApiService,
) {

    suspend fun getProductList(): Result<List<ProductData>> = withContext(Dispatchers.IO){
        val response = api.getProductList()
        if (response.isSuccessful) {
           return@withContext Result.success( response.body().orEmpty())
        } else {
            return@withContext Result.failure(Throwable(response.errorBody()?.string()))
        }
    }
}
