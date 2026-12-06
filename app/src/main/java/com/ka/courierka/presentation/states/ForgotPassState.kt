package com.ka.courierka.presentation.states

data class ForgotPassState(
    val email: String = "",
    val backToLoginScreen: Boolean = false,
    val errorMessage: String? = null
)
