package com.example.productlisttask.presentation.ui.components.progress

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.productlisttask.R

@Composable
fun ProgressBar(
    modifier: Modifier = Modifier,
    strokeWidth: Dp = 2.dp,
    progressIndicatorModifier: Modifier = Modifier,
    color: Color = colorResource(R.color.colorLoading)
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            modifier = progressIndicatorModifier,
            strokeWidth = strokeWidth,
            color = color
        )
    }
}