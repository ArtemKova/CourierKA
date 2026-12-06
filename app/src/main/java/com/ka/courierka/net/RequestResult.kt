package com.ka.courierka.net

sealed class RequestResult<T>(
    val data: T? = null,
    val errorMessage: String? = null,
    val errorCode: Int? = null
) {
    class Success<T>(data: T) : RequestResult<T>(data = data)
    class Error<T>(errorMessage: String, errorCode: Int? = null):
            RequestResult<T>(errorMessage = errorMessage, errorCode = errorCode)
}