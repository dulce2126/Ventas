package com.example.ventas

class IepsTax(
    private val categories: Set<String>,
    private val rate: Double = 0.08
) : Tax {

    override fun appliesTo(item: OrderItemDraft): Boolean =
        categories.any { it.equals(item.category, ignoreCase = true) }

    override fun calculate(item: OrderItemDraft): Double {
        val base = (item.subtotal - item.discountAmount).coerceAtLeast(0.0)
        return base * rate
    }
}