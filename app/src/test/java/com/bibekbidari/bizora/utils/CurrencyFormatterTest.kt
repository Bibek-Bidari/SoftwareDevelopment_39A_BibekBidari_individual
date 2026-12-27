package com.bibekbidari.bizora.utils

import org.junit.Assert.assertEquals
import org.junit.Test

class CurrencyFormatterTest {
    @Test
    fun format_formatsWholeAndDecimalNprAmounts() {
        assertEquals("Rs. 0", CurrencyFormatter.format(0.0))
        assertEquals("Rs. 1,234", CurrencyFormatter.format(1234.0))
        assertEquals("Rs. 1,234.50", CurrencyFormatter.format(1234.5))
        assertEquals("-Rs. 250", CurrencyFormatter.format(-250.0))
    }
}
