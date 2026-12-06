package com.ka.courierka.presentation.forgot

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.ka.courierka.domain.usecase.ForgotPassUseCase
import com.ka.courierka.presentation.events.ForgotPassUIEvent
import com.ka.courierka.presentation.states.ForgotPassState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class ResetPasswordViewModel @Inject constructor(
    var forgotPassUseCase: ForgotPassUseCase,
    var auth: FirebaseAuth = FirebaseAuth.getInstance()

) : ViewModel() {
    private val _state = MutableStateFlow(ForgotPassState())
    val state: StateFlow<ForgotPassState> = _state.asStateFlow()
    private var error = MutableLiveData<String>()
    private var success = MutableLiveData<Boolean>()

    private fun updateScreenState(
        email: String = state.value.email,
        backToLoginScreen: Boolean = state.value.backToLoginScreen,
        errorMessage: String? = state.value.errorMessage
    ) {
        _state.update { oldState ->
            oldState.copy(
                email = email,
                backToLoginScreen = backToLoginScreen,
                errorMessage = errorMessage
            )
        }
    }

    fun handleEvent(event: ForgotPassUIEvent) {
        when (event) {
            is ForgotPassUIEvent.OnChangeEmail -> {
                updateScreenState(
                    email = event.email
                )
            }

            ForgotPassUIEvent.OnResetPassword ->
            {
                val resetPass = forgotPassUseCase(state.value.email)
                if (resetPass.success){
                    updateScreenState(
                        backToLoginScreen = true
                    )
                } else {
                    updateScreenState(
                        errorMessage = resetPass.errorMessage
                    )
                }


            }
        }
    }

    fun ResetPassword(email: String) {
        auth.sendPasswordResetEmail(email).addOnSuccessListener {
            success.value = true

        }.addOnFailureListener {
            error.value = it.message
        }
    }

    fun getError(): LiveData<String> {
        return error
    }

    fun isSuccess(): LiveData<Boolean> {
        return success
    }

}