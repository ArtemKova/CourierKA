package com.ka.courierka.domain.entity

data class ResultFromFirebase(
    var success : Boolean = false,
    var errorMessage : String? = null
)
