package com.example.ventas

interface OrderRepository {
    fun save(order: Order)
    fun findByCustomerEmail(email: String): List<Order>
}