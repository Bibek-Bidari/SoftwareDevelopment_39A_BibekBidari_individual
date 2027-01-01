package com.bibekbidari.bizora.view.components

import org.junit.Assert.assertEquals
import org.junit.Test

class AvatarAndStatusHelpersTest {
    @Test
    fun extractInitials_handlesSingleMultiAndBlankNames() {
        assertEquals("B", extractInitials(""))
        assertEquals("B", extractInitials("   "))
        assertEquals("B", extractInitials("Bibek"))
        assertEquals("BB", extractInitials("Bibek Bidari"))
        assertEquals("RT", extractInitials("  Ram   Thapa  Karki "))
    }

    @Test
    fun statusToneForPayment_mapsExpectedTones() {
        assertEquals(StatusTone.Success, statusToneForPayment("Paid"))
        assertEquals(StatusTone.Warning, statusToneForPayment("partial"))
        assertEquals(StatusTone.Error, statusToneForPayment("Unpaid"))
        assertEquals(StatusTone.Neutral, statusToneForPayment("Held"))
    }
}
