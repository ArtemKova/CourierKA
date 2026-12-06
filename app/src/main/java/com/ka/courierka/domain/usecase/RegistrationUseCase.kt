package com.ka.courierka.domain.usecase

import com.ka.courierka.domain.entity.ResultFromFirebase
import com.ka.courierka.domain.repository.RegistrationRepository
import javax.inject.Inject

class RegistrationUseCase @Inject constructor(
    private val registrationRepository: RegistrationRepository
) {
    operator fun invoke(
        email: String,
        password: String,
        name: String,
        lastName: String,
        age: Int,
        city: String,
        courier: Boolean
    ): ResultFromFirebase =
        registrationRepository.signUp(
            email,
            password,
            name,
            lastName,
            age,
            city,
            courier
        )

}