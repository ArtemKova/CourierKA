package com.ka.courierka.domain.usecase

import com.ka.courierka.domain.entity.Order
import com.ka.courierka.domain.repository.NewOrderRepository
import com.ka.courierka.domain.repository.RegistrationRepository
import javax.inject.Inject

class NewOrderUseCase @Inject constructor(
    private val newOrderRepository: NewOrderRepository){
    operator fun invoke(
        order: Order
    ){
        newOrderRepository.CreateNewOrder(order)
    }
}