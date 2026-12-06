package com.ka.courierka.domain.usecase

import com.ka.courierka.domain.entity.ResultFromFirebase
import com.ka.courierka.domain.repository.ForgotPassRepository
import javax.inject.Inject

class ForgotPassUseCase @Inject constructor(
    private val forgotPassRepository: ForgotPassRepository
){
    operator fun invoke(email:String): ResultFromFirebase =
        forgotPassRepository.resetPassword(email)
}