package com.bibekbidari.bizora.view.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.bibekbidari.bizora.ui.theme.BizoraTheme

@Composable
fun ConfirmDialog(
    title: String,
    message: String,
    confirmLabel: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    dismissLabel: String = "Cancel",
    isDestructive: Boolean = false,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
            )
        },
        text = {
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        },
        confirmButton = {
            BizoraButton(
                text = confirmLabel,
                onClick = onConfirm,
                variant = if (isDestructive) BizoraButtonVariant.Danger else BizoraButtonVariant.Primary,
            )
        },
        dismissButton = {
            BizoraButton(
                text = dismissLabel,
                onClick = onDismiss,
                variant = BizoraButtonVariant.Ghost,
            )
        },
    )
}

@Preview
@Composable
private fun ConfirmDialogPreview() {
    BizoraTheme {
        ConfirmDialog(
            title = "Delete Product?",
            message = "This will permanently remove the product from your catalog.",
            confirmLabel = "Delete",
            onConfirm = {},
            onDismiss = {},
            isDestructive = true,
        )
    }
}
