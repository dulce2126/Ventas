package com.example.ventas

class PercentagePromotion(
    private val percent: Double // ej: 0.10 = 10%
) : Promotion {

    override fun appliesTo(item: OrderItemDraft): Boolean = percent > 0.0

    override fun discount(item: OrderItemDraft): Double {
        val raw = item.subtotal * percent
        return raw.coerceAtLeast(0.0)
    }
}