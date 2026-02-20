package com.example.ventas

interface Tax {
    fun appliesTo(item: OrderItemDraft): Boolean
    fun calculate(item: OrderItemDraft): Double
}