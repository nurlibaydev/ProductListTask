package com.example.productlisttask.presentation.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.rememberAsyncImagePainter
import com.example.productlisttask.data.remote.model.ProductData
import com.example.productlisttask.presentation.theme.ProductListTaskTheme
import com.example.productlisttask.presentation.ui.components.AppPullToRefreshBox
import com.example.productlisttask.presentation.ui.components.ErrorItemWithRetry
import com.example.productlisttask.presentation.utils.UiState
import kotlinx.coroutines.delay
import org.koin.compose.viewmodel.koinViewModel
import uz.tune.milliybusiness.ui.compose_components.progress.ProgressBarCompose

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel = koinViewModel<MainViewModel>()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            ProductListTaskTheme {
                ProductContent(
                    uiState = uiState,
                    onRefreshAction = {
                        viewModel.getProductList()
                    }
                )
            }
        }
    }
}

@Composable
fun ProductContent(
    uiState: ProductState,
    onRefreshAction: () -> Unit
) {
    var isRefreshing by remember { mutableStateOf(false) }
    val pullToRefreshState = rememberPullToRefreshState()


    LaunchedEffect(isRefreshing) {
        delay(1000)
        isRefreshing = false
    }


    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

        AppPullToRefreshBox(
            modifier = Modifier.fillMaxSize(),
            pullToRefreshState = pullToRefreshState,
            onRefresh = {
                isRefreshing = true
                onRefreshAction.invoke()
            },
            isRefreshing = isRefreshing,
            contentPadding = 24.dp,
            content = {
                LazyColumn(
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize()
                ) {
                    when (val state = uiState.listState) {
                        is UiState.Loading -> {
                            item {
                                Box(
                                    modifier = Modifier.fillMaxSize(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    ProgressBarCompose()
                                }
                            }
                        }

                        is UiState.Success -> {
                            items(state.data) { product ->
                                ProductItem(product)
                            }
                        }

                        is UiState.Error -> {
                            item {
                                ErrorItemWithRetry(
                                    errorMessage = state.message,
                                    onRetry = { onRefreshAction() }
                                )
                            }
                        }
                        UiState.Empty -> {}
                    }
                }
            }
        )
    }
}

@Composable
fun ProductItem(product: ProductData) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surface)
                .padding(16.dp)
        ) {
            Image(
                painter = rememberAsyncImagePainter(product.image),
                contentDescription = product.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = product.title.orEmpty(),
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "$${product.price}",
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = product.category.orEmpty(),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = product.description.orEmpty(),
                fontSize = 12.sp,
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(5) { index ->
                    val filled = index < (product.rating?.rate?.toInt() ?: 0)
                    Icon(
                        imageVector = if (filled) Icons.Default.Star else Icons.Default.StarBorder,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "(${product.rating?.count})",
                    fontSize = 12.sp
                )
            }
        }
    }
}
