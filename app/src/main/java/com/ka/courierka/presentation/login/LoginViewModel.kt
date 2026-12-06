package com.ka.courierka.presentation.login


import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.ka.courierka.domain.usecase.LoginUseCase
import com.ka.courierka.net.RequestResult
import com.ka.courierka.presentation.events.LoginUIEvent
import com.ka.courierka.presentation.states.LoginState
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    val loginUseCase: LoginUseCase,
    var auth: FirebaseAuth = FirebaseAuth.getInstance()
) : ViewModel() {
    private val _state = MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state.asStateFlow()

    private fun updateScreenState(
        email: String = state.value.email,
        password: String = state.value.password,
        login: FirebaseUser? = state.value.login,
        errorMessage: String? = state.value.errorMessage
    ) {
        _state.update { oldState ->
            oldState.copy(
                email = email,
                password = password,
                login = login,
                errorMessage = errorMessage
            )
        }
    }


    fun handleEvent(event: LoginUIEvent) {
        when (event) {
            is LoginUIEvent.OnChangeEmail -> {
                updateScreenState(
                    email = event.email
                )
            }

            LoginUIEvent.OnLogin -> {
                viewModelScope.launch {
                    when (val user1 = loginUseCase(state.value.email, state.value.password)) {
                        is RequestResult.Error -> {
                            updateScreenState(
                                errorMessage = user1.errorMessage
                            )
                        }

                        is RequestResult.Success -> {
                            updateScreenState(
                                login = user1.data
                            )
                        }
                    }
                }
            }

            is LoginUIEvent.OnChangePassword -> {
                updateScreenState(
                    password = event.password
                )
            }
        }
    }

    private var error = MutableLiveData<String>()
    private var user = MutableLiveData<FirebaseUser>()
    var userId: LiveData<FirebaseUser> = user
    fun getError(): LiveData<String> {
        return error
    }

    fun getUser(): MutableLiveData<FirebaseUser> {
        auth.addAuthStateListener {
            FirebaseAuth.AuthStateListener {
                if (it.currentUser != null) {
                    user.value = it.currentUser
                }
            }
        }
        return user
    }

    fun login(email: String, password: String) {
        auth.signInWithEmailAndPassword(email, password).addOnSuccessListener {
            updateScreenState(
                login = it.user
            )
            user.value = it.user
            val uz = user.value
        }.addOnFailureListener {
            error.value = it.message
        }
    }
}
