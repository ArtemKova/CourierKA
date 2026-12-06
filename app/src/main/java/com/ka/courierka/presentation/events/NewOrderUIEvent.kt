package com.ka.courierka.presentation.events

sealed class NewOrderUIEvent {
    data object OnEnterId:NewOrderUIEvent()
    data class OnEnterName(val name: String):NewOrderUIEvent()
    data class OnEnterPhone(val phone: String):NewOrderUIEvent()
    data class OnEnterAddress(val address: String):NewOrderUIEvent()
    data class OnEnterRecadress(val recadress: String):NewOrderUIEvent()
    data class OnEnterCustomer_id(val customer_id: String):NewOrderUIEvent()
    data class OnEnterTime(val time: String):NewOrderUIEvent()
    data class OnEnterIsPay(val isPay: String):NewOrderUIEvent()
    data class OnEnterCourier(val courier: String):NewOrderUIEvent()
    data class OnEnterCity(val city: String):NewOrderUIEvent()
    data class OnEnterTypeOrder(val typeOrder: String):NewOrderUIEvent()
    data class OnEnterDelivered(val delivered: Boolean):NewOrderUIEvent()
    data object CreateNewOrder:NewOrderUIEvent()
}