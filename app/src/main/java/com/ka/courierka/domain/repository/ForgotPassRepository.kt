package com.ka.courierka.domain.repository

import com.ka.courierka.domain.entity.ResultFromFirebase

interface ForgotPassRepository {
    fun resetPassword(email: String): ResultFromFirebase
}