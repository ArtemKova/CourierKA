package com.ka.courierka.data.repository

import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.database
import com.ka.courierka.courier.User
import com.ka.courierka.domain.entity.ResultFromFirebase
import com.ka.courierka.domain.repository.RegistrationRepository
import javax.inject.Inject

class RegistrationRepositoryImpl @Inject constructor(
    var auth: FirebaseAuth = FirebaseAuth.getInstance()
) : RegistrationRepository {

    val database = Firebase.database
    val usersRefernce = database.getReference("Users")
    var resultFromFirebase = ResultFromFirebase(false, null)
    override fun signUp(
        email: String,
        password: String,
        name: String,
        lastName: String,
        age: Int,
        city: String,
        courier: Boolean
    ): ResultFromFirebase {

        auth.createUserWithEmailAndPassword(email, password).addOnSuccessListener {
            var firebaseUser = it.user
            var user = firebaseUser?.let { it1 ->
                User(
                    it1.uid,
                    name,
                    lastName,
                    age,
                    false,
                    courier,
                    city
                )
            }
            if (user != null) {
                usersRefernce.child(user.id).setValue(user)
                 resultFromFirebase.success = true

            }
        }.addOnFailureListener {
            resultFromFirebase.errorMessage = it.message
        }
       return resultFromFirebase
    }
}