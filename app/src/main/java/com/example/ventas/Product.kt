package com.example.ventas

data class Product(
    val code: String,
    val name: String,
    val category: String,
    val unitPrice: Double,
    val stock: Int
)