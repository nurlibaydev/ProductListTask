package com.example.productlisttask.presentation.utils

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import com.example.productlisttask.R

@Composable
fun Modifier.onClick(
    rippleColor: Int = R.color.colorLoading,
    onClick: () -> Unit
): Modifier {
    return this.clickable(
        indication = ripple(color = colorResource(rippleColor)),
        interactionSource = remember { MutableInteractionSource() },
        onClick = onClick
    )
}