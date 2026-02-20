package com.example.ventas

class OrderPricingService(
    private val promotions: List<Promotion>,
    private val taxes: List<Tax>
) {
    fun price(drafts: List<OrderItemDraft>): OrderPricingResult {
        val computed = drafts.map { base ->
            val subtotal = base.unitPrice * base.quantity

            val temp = base.copy(
                subtotal = subtotal,
                discountAmount = 0.0,
                taxAmount = 0.0,
                total = 0.0
            )

            val discount = promotions
                .filter { it.appliesTo(temp) }
                .sumOf { it.discount(temp) }
                .coerceIn(0.0, subtotal)

            val afterDiscount = temp.copy(discountAmount = discount)

            val taxAmount = taxes
                .filter { it.appliesTo(afterDiscount) }
                .sumOf { it.calculate(afterDiscount) }
                .coerceAtLeast(0.0)

            val total = (subtotal - discount + taxAmount).coerceAtLeast(0.0)

            afterDiscount.copy(
                taxAmount = taxAmount,
                total = total
            )
        }

        val subtotalAll = computed.sumOf { it.subtotal }
        val discountAll = computed.sumOf { it.discountAmount }
        val taxAll = computed.sumOf { it.taxAmount }
        val totalAll = computed.sumOf { it.total }

        return OrderPricingResult(
            itemsDraft = computed,
            subtotal = subtotalAll,
            discountTotal = discountAll,
            taxTotal = taxAll,
            total = totalAll
        )
    }
}