package com.example.ventas

class CategoryPromotion(
    private val category: String,
    private val percent: Double
) : Promotion {

    override fun appliesTo(item: OrderItemDraft): Boolean =
        item.category.equals(category, ignoreCase = true) && percent > 0.0

    override fun discount(item: OrderItemDraft): Double =
        (item.subtotal * percent).coerceAtLeast(0.0)
}