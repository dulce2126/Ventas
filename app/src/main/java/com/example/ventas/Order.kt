package com.example.ventas

data class Order(
    val id: String,
    val customer: Customer,
    val items: List<OrderItem>,
    val subtotal: Double,
    val discountTotal: Double,
    val taxTotal: Double,
    val total: Double,
    val status: OrderStatus = OrderStatus.CREATED
)