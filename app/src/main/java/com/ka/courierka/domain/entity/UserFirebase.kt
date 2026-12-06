package com.ka.courierka.domain.entity

import com.google.firebase.auth.FirebaseUser

data class UserFirebase(
    var user: FirebaseUser? = null,
    var error: String? = null
)
