package com.bibekbidari.bizora.view.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bibekbidari.bizora.ui.theme.BizoraTheme
import com.bibekbidari.bizora.ui.theme.Brand50
import com.bibekbidari.bizora.ui.theme.Brand700
import com.bibekbidari.bizora.ui.theme.ErrorRed
import com.bibekbidari.bizora.ui.theme.ErrorRedBg
import com.bibekbidari.bizora.ui.theme.Slate100
import com.bibekbidari.bizora.ui.theme.Slate600
import com.bibekbidari.bizora.ui.theme.SuccessEmerald
import com.bibekbidari.bizora.ui.theme.SuccessEmeraldBg
import com.bibekbidari.bizora.ui.theme.WarningAmber
import com.bibekbidari.bizora.ui.theme.WarningAmberBg

enum class StatusTone {
    Success,
    Warning,
    Error,
    Info,
    Neutral,
}

@Composable
fun StatusChip(
    label: String,
    tone: StatusTone,
    modifier: Modifier = Modifier,
) {
    val (bgColor, textColor) = when (tone) {
        StatusTone.Success -> SuccessEmeraldBg to SuccessEmerald
        StatusTone.Warning -> WarningAmberBg to WarningAmber
        StatusTone.Error -> ErrorRedBg to ErrorRed
        StatusTone.Info -> Brand50 to Brand700
        StatusTone.Neutral -> Slate100 to Slate600
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(bgColor)
            .padding(horizontal = 10.dp, vertical = 4.dp),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
            color = textColor,
            maxLines = 1,
        )
    }
}

fun statusToneForPayment(paymentStatus: String): StatusTone =
    when (paymentStatus.trim().lowercase()) {
        "paid" -> StatusTone.Success
        "partial" -> StatusTone.Warning
        "unpaid" -> StatusTone.Error
        else -> StatusTone.Neutral
    }

@Preview(showBackground = true)
@Composable
private fun StatusChipPreview() {
    BizoraTheme {
        StatusChip(label = "Paid", tone = StatusTone.Success, modifier = Modifier.padding(8.dp))
    }
}
