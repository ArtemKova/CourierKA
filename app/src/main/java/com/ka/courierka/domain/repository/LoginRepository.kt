package com.ka.courierka.domain.repository

import com.google.firebase.auth.FirebaseUser
import com.ka.courierka.domain.entity.UserFirebase
import com.ka.courierka.net.RequestResult


interface LoginRepository {

    suspend fun loginInApp(email: String, password: String): RequestResult<FirebaseUser?>
}