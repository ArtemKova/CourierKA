package com.ka.courierka.presentation.states

import com.google.firebase.auth.FirebaseUser

data class LoginState(
    val email: String = "",
    val password: String = "",
    val login : FirebaseUser? = null,
    val errorMessage: String? = null
)
