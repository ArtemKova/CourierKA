package com.ka.courierka.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.ka.courierka.domain.entity.UserFirebase
import com.ka.courierka.domain.repository.LoginRepository
import com.ka.courierka.net.RequestHandler
import com.ka.courierka.net.RequestResult
import javax.inject.Inject

class LoginRepositoryImpl @Inject constructor(
    var auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val requestHandler: RequestHandler
) : LoginRepository {

    override suspend fun loginInApp(
        email: String,
        password: String
    ): RequestResult<FirebaseUser?> = requestHandler.handleRequest (
           action = {
               var user = UserFirebase(null,null)
               auth.signInWithEmailAndPassword(email, password).addOnSuccessListener {
                   user.user = it.user
               }.result.user
           }
        )
}