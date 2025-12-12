package com.example.productlisttask.data.remote.model


import com.google.gson.annotations.SerializedName
import androidx.annotation.Keep

@Keep
data class ProductData(
    @SerializedName("category")
    val category: String?,
    @SerializedName("description")
    val description: String?,
    @SerializedName("id")
    val id: Int?,
    @SerializedName("image")
    val image: String?,
    @SerializedName("price")
    val price: Double?,
    @SerializedName("rating")
    val rating: ProductRatingData?,
    @SerializedName("title")
    val title: String?
)

@Keep
data class ProductRatingData(
    @SerializedName("count")
    val count: Int?,
    @SerializedName("rate")
    val rate: Double?
)