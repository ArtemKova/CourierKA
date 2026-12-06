package com.ka.courierka.presentation.states

data class RegistrationState(
    val email: String = "",
    val password: String = "",
    var id: String = "",
    var name: String = "",
    var lastName: String = "",
    var age: Int = 0,
    var isOnLine: Boolean = false,
    var courier: Boolean = false,
    var expanded: Boolean = false,
    var city: String = "",
    var typeUser: String = ""
)
