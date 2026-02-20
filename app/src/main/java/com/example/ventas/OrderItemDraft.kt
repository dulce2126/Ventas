package com.example.ventas

import java.time.LocalDateTime

data class OrderItemDraft(
    val productCode: String,
    val productName: String,
    val category: String,
    val unitPrice: Double,
    val quantity: Int,
    val subtotal: Double,
    val discountAmount: Double,
    val taxAmount: Double,
    val total: Double,
    val createdAt: LocalDateTime
)