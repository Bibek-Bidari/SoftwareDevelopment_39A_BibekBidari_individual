package com.bibekbidari.bizora.view.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bibekbidari.bizora.ui.theme.BizoraTheme
import com.bibekbidari.bizora.ui.theme.ErrorRed

enum class BizoraButtonVariant {
    Primary,
    Outline,
    Danger,
    Ghost,
}

@Composable
fun BizoraButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: BizoraButtonVariant = BizoraButtonVariant.Primary,
    enabled: Boolean = true,
    loading: Boolean = false,
    fillWidth: Boolean = false,
) {
    val sizeModifier = (if (fillWidth) modifier.fillMaxWidth() else modifier)
        .defaultMinSize(minHeight = 48.dp)
    val contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp)
    val isClickable = enabled && !loading

    when (variant) {
        BizoraButtonVariant.Primary -> {
            Button(
                onClick = onClick,
                enabled = isClickable,
                modifier = sizeModifier,
                shape = MaterialTheme.shapes.small,
                contentPadding = contentPadding,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = Color.White,
                ),
            ) {
                ButtonContent(text = text, loading = loading, indicatorColor = Color.White)
            }
        }

        BizoraButtonVariant.Danger -> {
            Button(
                onClick = onClick,
                enabled = isClickable,
                modifier = sizeModifier,
                shape = MaterialTheme.shapes.small,
                contentPadding = contentPadding,
                colors = ButtonDefaults.buttonColors(
                    containerColor = ErrorRed,
                    contentColor = Color.White,
                ),
            ) {
                ButtonContent(text = text, loading = loading, indicatorColor = Color.White)
            }
        }

        BizoraButtonVariant.Outline -> {
            OutlinedButton(
                onClick = onClick,
                enabled = isClickable,
                modifier = sizeModifier,
                shape = MaterialTheme.shapes.small,
                contentPadding = contentPadding,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            ) {
                ButtonContent(
                    text = text,
                    loading = loading,
                    indicatorColor = MaterialTheme.colorScheme.primary,
                )
            }
        }

        BizoraButtonVariant.Ghost -> {
            TextButton(
                onClick = onClick,
                enabled = isClickable,
                modifier = sizeModifier,
                shape = MaterialTheme.shapes.small,
                contentPadding = contentPadding,
            ) {
                ButtonContent(
                    text = text,
                    loading = loading,
                    indicatorColor = MaterialTheme.colorScheme.primary,
                )
            }
        }
    }
}

@Composable
private fun ButtonContent(
    text: String,
    loading: Boolean,
    indicatorColor: Color,
) {
    if (loading) {
        CircularProgressIndicator(
            modifier = Modifier.size(18.dp),
            strokeWidth = 2.dp,
            color = indicatorColor,
        )
        Spacer(modifier = Modifier.width(8.dp))
    }
    Text(
        text = text,
        style = MaterialTheme.typography.labelLarge,
    )
}

@Preview(showBackground = true)
@Composable
private fun BizoraButtonPreview() {
    BizoraTheme {
        BizoraButton(text = "Complete Sale", onClick = {}, fillWidth = true)
    }
}
