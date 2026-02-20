package com.example.ventas

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.assertFalse
import org.junit.Test
import java.time.LocalDateTime

class PromotionTest {

    @Test
    fun `PercentagePromotion descuenta porcentaje del subtotal`() {
        val promo = PercentagePromotion(0.10)

        val item = OrderItemDraft(
            productCode = "P1",
            productName = "X",
            category = "ANY",
            unitPrice = 100.0,
            quantity = 2,
            subtotal = 200.0,
            discountAmount = 0.0,
            taxAmount = 0.0,
            total = 0.0,
            createdAt = LocalDateTime.now()
        )

        assertTrue(promo.appliesTo(item))
        assertEquals(20.0, promo.discount(item), 0.0001)
    }

    @Test
    fun `CategoryPromotion solo aplica a categoria indicada`() {
        val promo = CategoryPromotion(category = "FOOD", percent = 0.20)

        val food = OrderItemDraft(
            productCode = "F1",
            productName = "Pan",
            category = "FOOD",
            unitPrice = 50.0,
            quantity = 2,
            subtotal = 100.0,
            discountAmount = 0.0,
            taxAmount = 0.0,
            total = 0.0,
            createdAt = LocalDateTime.now()
        )

        val electronics = food.copy(category = "ELECTRONICS")

        assertTrue(promo.appliesTo(food))
        assertFalse(promo.appliesTo(electronics))
        assertEquals(20.0, promo.discount(food), 0.0001)
    }
}