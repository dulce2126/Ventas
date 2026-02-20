package com.example.ventas

class OrderRepositoryInMemory : OrderRepository {
    private val orders = mutableListOf<Order>()

    override fun save(order: Order) {
        orders.add(order)
    }

    override fun findByCustomerEmail(email: String): List<Order> =
        orders.filter { it.customer.email.equals(email, ignoreCase = true) }
}