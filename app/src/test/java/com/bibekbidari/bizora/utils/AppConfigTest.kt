package com.bibekbidari.bizora.utils

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AppConfigTest {
    @Test
    fun isCloudinaryConfigured_requiresBothCloudNameAndPreset() {
        assertFalse(AppConfig.isCloudinaryConfigured("", "preset"))
        assertFalse(AppConfig.isCloudinaryConfigured("cloud", ""))
        assertFalse(AppConfig.isCloudinaryConfigured("   ", "   "))
        assertTrue(AppConfig.isCloudinaryConfigured("demo_cloud", "bizora_unsigned"))
    }

    @Test
    fun cloudinaryUploadUrl_buildsExpectedEndpoint() {
        assertEquals(
            "https://api.cloudinary.com/v1_1/demo_cloud/auto/upload",
            AppConfig.cloudinaryUploadUrl(" demo_cloud ")
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun cloudinaryUploadUrl_throwsWhenBlank() {
        AppConfig.cloudinaryUploadUrl("   ")
    }
}
