package com.ka.courierka.net

class RequestHandler {

    suspend fun <T> handleRequest(
        action: suspend() -> T
    ): RequestResult<T> =
        try {
            RequestResult.Success(data = action())
        } catch (e: Exception){
            RequestResult.Error(
                errorMessage = e.message?:"",
                errorCode = e.hashCode()
            )
        }
    }
