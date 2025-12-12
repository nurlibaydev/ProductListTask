package com.example.productlisttask.presentation.ui

import androidx.compose.runtime.Stable
import com.example.productlisttask.data.remote.model.ProductData
import com.example.productlisttask.presentation.utils.UiState
import kotlinx.collections.immutable.ImmutableList

@Stable
data class ProductState(
    val listState: UiState<ImmutableList<ProductData>> = UiState.Loading
)