package com.ka.courierka.presentation.order.neworder

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.Firebase
import com.google.firebase.database.database
import com.ka.courierka.presentation.events.NewOrderUIEvent
import com.ka.courierka.domain.entity.Order
import com.ka.courierka.domain.repository.NewOrderRepository
import com.ka.courierka.domain.usecase.NewOrderUseCase
import com.ka.courierka.presentation.states.NewOrderState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class NewOrderViewModel @Inject constructor(
    private val newOrderRepository: NewOrderRepository,
    private val savedStateHandle: SavedStateHandle,

): ViewModel() {


    private val _state = MutableStateFlow(NewOrderState())
    val state: StateFlow<NewOrderState> = _state.asStateFlow()
    private var auth = FirebaseAuth.getInstance()
    val database = Firebase.database
    val ordersRefernce = database.getReference("Orders")
    private var error = MutableLiveData<String>()
    private var user = MutableLiveData<FirebaseUser>()

    private fun updateScreenState(
        id: String = state.value.id,
        name: String = state.value.name,
        phone: String = state.value.phone,
        address: String = state.value.address,
        recadress: String = state.value.recadress,
        customer_id: String = state.value.customer_id,
        time: String = state.value.time,
        isPay: String = state.value.isPay,
        courier: String = state.value.courier,
        city: String = state.value.city,
        typeOrder: String = state.value.typeOrder,
        delivered: Boolean = state.value.delivered,
    ) {
        _state.update { oldState ->
            oldState.copy(
                id = id,
                name = name,
                phone = phone,
                address = address,
                recadress = recadress,
                customer_id = customer_id,
                time = time,
                isPay = isPay,
                courier = courier,
                city = city,
                typeOrder = typeOrder,
                delivered = delivered
            )
        }
    }

    init {
        val customer_id = savedStateHandle.get<String>("curid")
        if (customer_id!=null){
            updateScreenState(
                customer_id = customer_id
            )
        }
    }

    fun handleEvent(event: NewOrderUIEvent){
        when (event){
            NewOrderUIEvent.CreateNewOrder -> {
                setOrderId()?.let {
                    updateScreenState(
                        id = it
                    )
                }
                newOrderRepository.CreateNewOrder(Order(
                    state.value.id.trim(),
                    state.value.name.trim(),
                    state.value.phone.trim(),
                    state.value.address.trim(),
                    state.value.recadress.trim(),
                    state.value.customer_id.trim(),
                    state.value.time.trim(),
                    state.value.isPay.trim(),
                    state.value.courier.trim(),
                    state.value.city.trim(),
                    state.value.typeOrder.trim(),
                    state.value.delivered,
                ))

            }
            is NewOrderUIEvent.OnEnterAddress -> {
                updateScreenState(
                    address = event.address
                )

            }
            is NewOrderUIEvent.OnEnterCity -> {
                updateScreenState(
                    city = event.city
                )
            }
            is NewOrderUIEvent.OnEnterCourier -> {
                updateScreenState(
                    courier = event.courier
                )
            }
            is NewOrderUIEvent.OnEnterCustomer_id -> {
                updateScreenState(
                    customer_id = event.customer_id
                )
            }
            is NewOrderUIEvent.OnEnterDelivered -> {
                updateScreenState(
                    delivered = event.delivered
                )
            }
            NewOrderUIEvent.OnEnterId -> {
                setOrderId()?.let {
                    updateScreenState(
                        id = it
                    )
                }
            }
            is NewOrderUIEvent.OnEnterIsPay -> {
                updateScreenState(
                    isPay = event.isPay
                )
            }
            is NewOrderUIEvent.OnEnterName -> {
                updateScreenState(
                    name = event.name
                )

            }
            is NewOrderUIEvent.OnEnterPhone -> {
                updateScreenState(
                    phone = event.phone
                )
            }
            is NewOrderUIEvent.OnEnterRecadress -> {
                updateScreenState(
                    recadress = event.recadress
                )
            }
            is NewOrderUIEvent.OnEnterTime -> {
                updateScreenState(
                    time = event.time
                )
            }
            is NewOrderUIEvent.OnEnterTypeOrder -> {
                updateScreenState(
                    typeOrder = event.typeOrder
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

    fun setOrderId(): String? {
        return ordersRefernce.push().key
    }

}