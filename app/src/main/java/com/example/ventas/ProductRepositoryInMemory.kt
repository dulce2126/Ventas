package com.example.ventas

class ProductRepositoryInMemory(
    initial: List<Product> = emptyList()
) : ProductRepository {

    private val data = initial.associateBy { it.code }.toMutableMap()

    override fun findByCode(code: String): Product? = data[code]

    override fun save(product: Product) {
        data[product.code] = product
    }

    override fun updateStock(code: String, newStock: Int) {
        val p = data[code] ?: return
        data[code] = p.copy(stock = newStock)
    }
}