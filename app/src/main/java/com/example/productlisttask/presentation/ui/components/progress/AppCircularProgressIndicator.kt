package com.example.productlisttask.presentation.ui.components.progress

import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.productlisttask.R

@Composable
fun AppCircularProgressIndicator(
    modifier: Modifier = Modifier.size(20.dp),
    strokeWidth: Dp = 2.dp,
    color: Color = colorResource(R.color.colorLoading)
) {
    CircularProgressIndicator(
        modifier = modifier,
        strokeWidth = strokeWidth,
        color = color
    )
}