package com.example.ventas

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.assertFalse
import org.junit.Test
import java.time.LocalDateTime

class TaxTest {

    @Test
    fun `IVA aplica a todo y calcula sobre subtotal menos descuento`() {
        val iva = IvaTax(0.16)

        val item = OrderItemDraft(
            productCode = "P1",
            productName = "X",
            category = "ANY",
            unitPrice = 100.0,
            quantity = 1,
            subtotal = 100.0,
            discountAmount = 10.0,
            taxAmount = 0.0,
            total = 0.0,
            createdAt = LocalDateTime.now()
        )

        assertTrue(iva.appliesTo(item))
        // base = 100 - 10 = 90; IVA = 14.4
        assertEquals(14.4, iva.calculate(item), 0.0001)
    }

    @Test
    fun `IEPS solo aplica a categorias configuradas`() {
        val ieps = IepsTax(categories = setOf("ALCOHOL", "TOBACCO"), rate = 0.08)

        val alcoholItem = OrderItemDraft(
            productCode = "A1",
            productName = "Bebida",
            category = "ALCOHOL",
            unitPrice = 50.0,
            quantity = 2,
            subtotal = 100.0,
            discountAmount = 0.0,
            taxAmount = 0.0,
            total = 0.0,
            createdAt = LocalDateTime.now()
        )

        val foodItem = alcoholItem.copy(category = "FOOD")

        assertTrue(ieps.appliesTo(alcoholItem))
        assertFalse(ieps.appliesTo(foodItem))

        // IEPS = 8% de 100 = 8
        assertEquals(8.0, ieps.calculate(alcoholItem), 0.0001)
    }
}