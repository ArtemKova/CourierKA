package com.ka.courierka.presentation.events

sealed class ForgotPassUIEvent {
    data class OnChangeEmail(val email : String): ForgotPassUIEvent()
    data object OnResetPassword:  ForgotPassUIEvent()
}