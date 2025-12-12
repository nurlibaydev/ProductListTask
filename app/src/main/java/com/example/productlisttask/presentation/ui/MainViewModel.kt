package com.example.productlisttask.presentation.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productlisttask.data.ProductRepository
import com.example.productlisttask.presentation.utils.UiState
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

internal class MainViewModel(
    private val repo: ProductRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProductState())
    val uiState: StateFlow<ProductState> = _uiState.asStateFlow()

    init {
        getProductList()
    }

    fun getProductList() {
        viewModelScope.launch {
            _uiState.update { it.copy(listState = UiState.Loading) }

            try {
                val result = repo.getProductList()
                result.fold(
                    onSuccess = { data ->
                        _uiState.update {
                            it.copy(listState = UiState.Success(data.toPersistentList()))
                        }
                    },
                    onFailure = { error ->
                        _uiState.update {
                            it.copy(listState = UiState.Error(error.message ?: "Unknown error"))
                        }
                    }
                )
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(listState = UiState.Error(e.message ?: "Unknown error"))
                }
            }
        }
    }
}