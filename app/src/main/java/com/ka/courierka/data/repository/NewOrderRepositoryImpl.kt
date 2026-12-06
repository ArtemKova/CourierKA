package com.ka.courierka.data.repository

import com.google.android.gms.tasks.OnSuccessListener
import com.google.firebase.Firebase
import com.google.firebase.database.database
import com.ka.courierka.domain.entity.Order
import com.ka.courierka.domain.repository.NewOrderRepository

class NewOrderRepositoryImpl : NewOrderRepository {

    val database = Firebase.database
    val ordersRefernce = database.getReference("Orders")

    override fun CreateNewOrder(order: Order) {
        ordersRefernce
            .child(order.id)
            .setValue(order)
            .addOnSuccessListener(object : OnSuccessListener<Void> {
                override fun onSuccess(p0: Void?) {
                }

            })
    }


}