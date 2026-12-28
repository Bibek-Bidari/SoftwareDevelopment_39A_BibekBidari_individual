package com.bibekbidari.bizora.utils

import com.bibekbidari.bizora.BuildConfig

/**
 * Holds non-secret external service configuration loaded from BuildConfig.
 */
object AppConfig {
    val cloudinaryCloudName: String
        get() = BuildConfig.CLOUDINARY_CLOUD_NAME.trim()

    val cloudinaryUploadPreset: String
        get() = BuildConfig.CLOUDINARY_UPLOAD_PRESET.trim()

    fun isCloudinaryConfigured(
        cloudName: String = cloudinaryCloudName,
        uploadPreset: String = cloudinaryUploadPreset,
    ): Boolean = cloudName.isNotBlank() && uploadPreset.isNotBlank()

    fun cloudinaryUploadUrl(cloudName: String = cloudinaryCloudName): String {
        val clean = cloudName.trim()
        require(clean.isNotEmpty()) { "Cloudinary cloud name is not configured" }
        return "https://api.cloudinary.com/v1_1/$clean/auto/upload"
    }
}
