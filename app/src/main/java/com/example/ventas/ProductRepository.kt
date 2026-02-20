package com.example.ventas

interface ProductRepository {
    fun findByCode(code: String): Product?
    fun save(product: Product)
    fun updateStock(code: String, newStock: Int)
}