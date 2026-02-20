package com.example.ventas

class IvaTax(
    private val rate: Double = 0.16
) : Tax {

    override fun appliesTo(item: OrderItemDraft): Boolean = true

    override fun calculate(item: OrderItemDraft): Double {
        // IVA sobre (subtotal - descuento)
        val base = (item.subtotal - item.discountAmount).coerceAtLeast(0.0)
        return base * rate
    }
}