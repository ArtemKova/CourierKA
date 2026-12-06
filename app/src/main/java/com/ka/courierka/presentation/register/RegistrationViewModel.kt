package com.ka.courierka.presentation.register

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.Firebase
import com.google.firebase.database.database
import com.ka.courierka.courier.User
import com.ka.courierka.presentation.events.RegistrationUIEvent
import com.ka.courierka.presentation.states.LoginState
import com.ka.courierka.presentation.states.RegistrationState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class RegistrationViewModel @Inject constructor(
    var auth: FirebaseAuth = FirebaseAuth.getInstance()
): ViewModel() {

    private val _state = MutableStateFlow(RegistrationState())
    val state: StateFlow<RegistrationState> = _state.asStateFlow()


    val database = Firebase.database
    val usersRefernce = database.getReference("Users")

    private  var error = MutableLiveData<String>()
    private  var user = MutableLiveData<FirebaseUser>()


    private fun updateScreenState(
        email: String = state.value.email,
        password: String = state.value.password,
        id: String = state.value.id,
        name: String = state.value.name,
        lastName: String = state.value.lastName,
        age: Int = state.value.age,
        isOnLine: Boolean = state.value.isOnLine,
        courier: Boolean = state.value.courier,
        expanded: Boolean = state.value.expanded,
        city: String = state.value.city,
        typeUser: String = state.value.typeUser
    ) {
        _state.update { oldState ->
            oldState.copy(
                email = email,
                password = password,
                id = id,
                name = name,
                lastName = lastName,
                age = age,
                isOnLine = isOnLine,
                courier = courier,
                expanded = expanded,
                city = city,
                typeUser = typeUser
            )
        }
    }
        fun handleEvent(event: RegistrationUIEvent){
            when(event){
                is RegistrationUIEvent.OnChangeEmail -> {
                    updateScreenState(
                        email = event.email
                    )
                }
                is RegistrationUIEvent.OnChangeName -> {
                    updateScreenState(
                        name = event.name
                    )
                }
                is RegistrationUIEvent.OnChangePassword -> {
                    updateScreenState(
                        password = event.password
                    )
                }
                is RegistrationUIEvent.OnCourier -> {
                    updateScreenState(
                        courier = event.courier
                    )
                }
                is RegistrationUIEvent.OnEnterAge -> {
                    updateScreenState(
                        age = event.age
                    )
                }
                is RegistrationUIEvent.OnEnterCity -> {
                    updateScreenState(
                        city = event.city
                    )
                }
                is RegistrationUIEvent.OnEnterLastName -> {
                    updateScreenState(
                        lastName = event.lastName
                    )
                }
                is RegistrationUIEvent.OnEnterTypeUser -> {
                    updateScreenState(
                        typeUser = event.type
                    )
                }
                RegistrationUIEvent.OnRegistration -> {

                }

                is RegistrationUIEvent.OnDropMenu -> {
                    updateScreenState(
                        expanded = event.expanded
                    )
                }

            }
        }



        fun getError(): LiveData<String> {
            return error
        }

        fun getUser(): LiveData<FirebaseUser> {
            auth.addAuthStateListener {
                if (it.currentUser != null) {
                    user.value = it.currentUser
                }
            }
            return user
        }

        fun signUp(
            email: String,
            password: String,
            name: String,
            lastName: String,
            age: Int,
            city: String,
            courier: Boolean
        ) {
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
                }
            }.addOnFailureListener {
                error.value = it.message
            }
        }

}