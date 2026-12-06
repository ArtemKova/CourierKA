package com.ka.courierka.presentation.events

sealed class RegistrationUIEvent {
    data class OnChangeEmail(val email : String):RegistrationUIEvent()
    data class OnChangePassword(val password : String):RegistrationUIEvent()
    data class OnChangeName(val name : String):RegistrationUIEvent()
    data class OnEnterLastName(val lastName : String):RegistrationUIEvent()
    data class OnEnterAge(val age : Int):RegistrationUIEvent()
    data class OnCourier(val courier : Boolean):RegistrationUIEvent()
    data class OnDropMenu(val expanded : Boolean):RegistrationUIEvent()
    data class OnEnterCity(val city : String):RegistrationUIEvent()
    data class OnEnterTypeUser(val type : String):RegistrationUIEvent()
    data object OnRegistration: RegistrationUIEvent()
}