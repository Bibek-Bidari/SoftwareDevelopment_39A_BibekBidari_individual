package com.bibekbidari.bizora.utils

/**
 * Typed domain error for repository and network calls.
 */
data class AppError(
    val message: String,
    val code: String? = null,
    val isOffline: Boolean = false,
)

/**
 * Explicit outcome wrapper returned by repository operations.
 */
sealed interface AppResult<out T> {
    data class Success<out T>(val data: T) : AppResult<T>
    data class Failure(val error: AppError) : AppResult<Nothing>
}
