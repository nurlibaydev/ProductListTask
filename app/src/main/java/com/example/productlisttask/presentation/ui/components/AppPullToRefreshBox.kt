package com.example.productlisttask.presentation.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator
import androidx.compose.material3.pulltorefresh.PullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.productlisttask.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun AppPullToRefreshBox(
    modifier: Modifier = Modifier,
    pullToRefreshState: PullToRefreshState,
    onRefresh: () -> Unit,
    isRefreshing: Boolean = false,
    content: @Composable () -> Unit,
    contentPadding: Dp = 0.dp,
    contentAlignment: Alignment.Horizontal = Alignment.Start,
    indicatorContainerColor: Color = colorResource(R.color.color_F9F9F9F9),
    indicatorColor: Color = colorResource(R.color.colorLoading)
) {
    PullToRefreshBox(
        modifier = modifier,
        state = pullToRefreshState,
        isRefreshing = isRefreshing,
        onRefresh = {
            onRefresh.invoke()
        },
        indicator = {
            Indicator(
                modifier = Modifier.padding(top = contentPadding).align(Alignment.TopCenter),
                isRefreshing = isRefreshing,
                containerColor = indicatorContainerColor,
                color = indicatorColor,
                state = pullToRefreshState,
            )
        }
    ) {
        content()
    }
}