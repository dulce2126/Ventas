package com.example.ventas

interface Promotion {
    fun appliesTo(item: OrderItemDraft): Boolean
    /** Regresa el monto de descuento (dinero), NO porcentaje */
    fun discount(item: OrderItemDraft): Double
}