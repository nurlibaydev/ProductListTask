package com.example.productlisttask.presentation.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.productlisttask.R
import com.example.productlisttask.presentation.utils.onClick

@Composable
fun ErrorItemWithRetry(errorMessage: String, onRetry: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            fontSize = 14.sp,
            text = errorMessage,
            color = colorResource(R.color.colorLoading),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 40.dp)
        )
        TextButton(
            onClick = {
                onRetry.invoke()
            },
            modifier = Modifier.padding(6.dp)
                .height(32.dp).onClick {

                },
            contentPadding = PaddingValues(0.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start,
                modifier = Modifier.padding(8.dp)
            ) {
                Text(
                    text = stringResource(R.string.retry),
                    style = TextStyle(
                        color = colorResource(R.color.green_default),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.W600
                    )
                )
            }
        }
    }
}

@Preview(
    showBackground = true
)
@Composable
private fun PagingErrorItemPreview() {
    ErrorItemWithRetry(
        errorMessage = "An error occurred",
        onRetry = {}
    )
}