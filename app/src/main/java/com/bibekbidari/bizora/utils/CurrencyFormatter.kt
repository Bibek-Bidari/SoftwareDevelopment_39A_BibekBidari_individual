package com.bibekbidari.bizora.utils

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToLong

/**
 * Formats monetary values in Nepalese Rupees matching Bizora web ("Rs. 1,234").
 */
object CurrencyFormatter {
    private val symbols = DecimalFormatSymbols(Locale.US)
    private val wholeFormat = DecimalFormat("#,##0", symbols)
    private val decimalFormat = DecimalFormat("#,##0.00", symbols)

    fun format(amount: Double): String {
        val rounded = (amount * 100.0).roundToLong() / 100.0
        val sign = if (rounded < 0) "-" else ""
        val positive = abs(rounded)
        val hasDecimals = abs(positive - positive.toLong()) > 0.0001
        val formatted = if (hasDecimals) decimalFormat.format(positive) else wholeFormat.format(positive)
        return "${sign}Rs. $formatted"
    }
}
