package com.ka.courierka.domain.repository

import com.ka.courierka.domain.entity.Order

interface NewOrderRepository {
    fun CreateNewOrder(order: Order)
}