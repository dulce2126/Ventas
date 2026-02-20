package com.example.ventas

data class OrderPricingResult(
    val itemsDraft: List<OrderItemDraft>,
    val subtotal: Double,
    val discountTotal: Double,
    val taxTotal: Double,
    val total: Double
)