package com.ka.courierka.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.ka.courierka.domain.entity.ResultFromFirebase
import com.ka.courierka.domain.repository.ForgotPassRepository
import javax.inject.Inject

class
ForgotPassRepositoryImpl @Inject constructor(
    var auth: FirebaseAuth = FirebaseAuth.getInstance()
)  : ForgotPassRepository {

    var resultFromFirebase = ResultFromFirebase(false, null)
    override fun resetPassword(email: String): ResultFromFirebase {

        auth.sendPasswordResetEmail(email).addOnSuccessListener {
            resultFromFirebase.success = true

        }.addOnFailureListener {
            resultFromFirebase.errorMessage = it.message
        }
        return resultFromFirebase
    }
}