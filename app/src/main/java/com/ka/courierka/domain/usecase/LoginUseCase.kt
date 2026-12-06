package com.ka.courierka.domain.usecase

import com.google.firebase.auth.FirebaseUser
import com.ka.courierka.domain.entity.UserFirebase
import com.ka.courierka.domain.repository.LoginRepository
import com.ka.courierka.net.RequestResult
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val loginRepository: LoginRepository
){
     suspend operator fun invoke(email:String, password: String): RequestResult<FirebaseUser?> =
        loginRepository.loginInApp(email,password)

}