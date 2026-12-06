package com.ka.courierka.domain.repository

import com.ka.courierka.domain.entity.ResultFromFirebase

interface RegistrationRepository {
    fun signUp(
        email: String,
        password: String,
        name: String,
        lastName: String,
        age: Int,
        city: String,
        courier: Boolean
    ): ResultFromFirebase
}