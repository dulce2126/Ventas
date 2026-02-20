package com.example.ventas

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDateTime

class OrderPricingServiceTest {

    @Test
    fun `calcula subtotal, descuento, IVA y total correctamente`() {
        val promotions = listOf(PercentagePromotion(0.10)) // 10% descuento
        val taxes = listOf(IvaTax(0.16)) // 16% IVA
        val pricingService = OrderPricingService(promotions, taxes)

        val draft = OrderItemDraft(
            productCode = "P1",
            productName = "Laptop",
            category = "ELECTRONICS",
            unitPrice = 100.0,
            quantity = 2,
            subtotal = 0.0,
            discountAmount = 0.0,
            taxAmount = 0.0,
            total = 0.0,
            createdAt = LocalDateTime.now()
        )

        val result = pricingService.price(listOf(draft))
        val item = result.itemsDraft.first()

        // Subtotal = 100 * 2 = 200
        assertEquals(200.0, item.subtotal, 0.0001)

        // Descuento = 10% de 200 = 20
        assertEquals(20.0, item.discountAmount, 0.0001)

        // Base IVA = 200 - 20 = 180; IVA = 16% de 180 = 28.8
        assertEquals(28.8, item.taxAmount, 0.0001)

        // Total = 200 - 20 + 28.8 = 208.8
        assertEquals(208.8, item.total, 0.0001)

        // Totales generales
        assertEquals(200.0, result.subtotal, 0.0001)
        assertEquals(20.0, result.discountTotal, 0.0001)
        assertEquals(28.8, result.taxTotal, 0.0001)
        assertEquals(208.8, result.total, 0.0001)
    }
}