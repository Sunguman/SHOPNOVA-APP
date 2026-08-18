package com.thomas.shopnova.models

data class Order(
    val orderId: String? = null,
    val userId: String? = null,
    val productName: String? = null,
    val quantity: Int? = null,
    val price: Double? = null,
    val address: String? = null,
    val status: String? = null
)
