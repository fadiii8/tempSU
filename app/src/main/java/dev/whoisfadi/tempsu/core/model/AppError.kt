package dev.whoisfadi.tempsu.core.model

sealed class AppError(open val message: String) {
    data class BackendNotConnected(
        override val message: String = "No authorized root backend is connected."
    ) : AppError(message)

    data class UnsupportedOperation(
        override val message: String
    ) : AppError(message)

    data class DeviceReadError(
        override val message: String
    ) : AppError(message)

    data class Unexpected(
        override val message: String,
        val cause: Throwable? = null
    ) : AppError(message)
}

sealed interface AppResult<out T> {
    data class Success<T>(val data: T) : AppResult<T>
    data class Failure(val error: AppError) : AppResult<Nothing>
}
