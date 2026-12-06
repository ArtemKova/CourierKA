package com.ka.courierka.presentation.events

sealed class LoginUIEvent {
    data class OnChangeEmail(val email : String):LoginUIEvent()
    data class OnChangePassword(val password : String):LoginUIEvent()
    data object OnLogin:LoginUIEvent()
}