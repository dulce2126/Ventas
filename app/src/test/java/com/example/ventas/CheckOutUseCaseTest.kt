package com.example.ventas

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CheckOutUseCaseTest {

    @Test
    fun `checkout valida stock, descuenta stock y guarda orden`() {
        // Repos en memoria
        val productRepo = ProductRepositoryInMemory(
            listOf(
                Product(code = "P1", name = "Laptop", category = "ELECTRONICS", unitPrice = 100.0, stock = 5),
                Product(code = "P2", name = "Pan", category = "FOOD", unitPrice = 10.0, stock = 10)
            )
        )
        val orderRepo = OrderRepositoryInMemory()

        // Servicios de pricing
        val promotions = listOf(CategoryPromotion("FOOD", 0.10)) // 10% a FOOD
        val taxes = listOf(IvaTax(0.16))
        val pricingService = OrderPricingService(promotions, taxes)

        val useCase = CheckOutUseCase(productRepo, orderRepo, pricingService)

        val customer = Customer("Dulce", "dulce@test.com")

        // Carrito: P1 x2, P2 x3
        val order = useCase.checkout(
            customer = customer,
            cart = listOf("P1" to 2, "P2" to 3)
        )

        // Verifica que se creó orden con items
        assertEquals(2, order.items.size)
        assertEquals("dulce@test.com", order.customer.email)

        // Verifica stock descontado
        assertEquals(3, productRepo.findByCode("P1")!!.stock) // 5 - 2
        assertEquals(7, productRepo.findByCode("P2")!!.stock) // 10 - 3

        // Verifica historial: orderRepo guarda la orden
        val history = orderRepo.findByCustomerEmail("dulce@test.com")
        assertEquals(1, history.size)
        assertEquals(order.id, history.first().id)

        // Verifica que total sea coherente (no negativo)
        assertTrue(order.total >= 0.0)
    }

    @Test(expected = IllegalStateException::class)
    fun `checkout falla si no hay stock suficiente`() {
        val productRepo = ProductRepositoryInMemory(
            listOf(Product(code = "P1", name = "Laptop", category = "ELECTRONICS", unitPrice = 100.0, stock = 1))
        )
        val orderRepo = OrderRepositoryInMemory()
        val pricingService = OrderPricingService(promotions = emptyList(), taxes = listOf(IvaTax(0.16)))

        val useCase = CheckOutUseCase(productRepo, orderRepo, pricingService)

        useCase.checkout(
            customer = Customer("Dulce", "dulce@test.com"),
            cart = listOf("P1" to 2) // pide 2 pero hay 1
        )
    }
}