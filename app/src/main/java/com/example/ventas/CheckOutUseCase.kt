package com.example.ventas

import android.os.Build
import androidx.annotation.RequiresApi
import java.util.UUID

class CheckOutUseCase(
    private val productRepository: ProductRepository,
    private val orderRepository: OrderRepository,
    private val pricingService: OrderPricingService
) {
    @RequiresApi(Build.VERSION_CODES.O)
    fun checkout(customer: Customer, cart: List<Pair<String, Int>>): Order {
        // 1) Convertir cart (code, qty) en drafts base (sin cálculos todavía)
        val drafts = cart.map { (code, qty) ->
            val product = productRepository.findByCode(code)
                ?: throw IllegalArgumentException("Producto no existe: $code")

            // 2) Verificar stock
            if (qty <= 0) throw IllegalArgumentException("Cantidad inválida para $code")
            if (product.stock < qty) throw IllegalStateException("Stock insuficiente para ${product.name}")

            OrderItemDraft(
                productCode = product.code,
                productName = product.name,
                category = product.category,
                unitPrice = product.unitPrice,
                quantity = qty,
                subtotal = 0.0,
                discountAmount = 0.0,
                taxAmount = 0.0,
                total = 0.0,
                createdAt = java.time.LocalDateTime.now()
            )
        }

        // 3) cálculos generales precios (subtotal, descuentos, impuestos, total)
        val pricing = pricingService.price(drafts)

        // 4) Descontar stock (después del cálculo y validación)
        cart.forEach { (code, qty) ->
            val product = productRepository.findByCode(code)!!
            productRepository.updateStock(code, product.stock - qty)
        }

        // 5) Convertir drafts a items finales
        val items = pricing.itemsDraft.map {
            OrderItem(
                productCode = it.productCode,
                productName = it.productName,
                category = it.category,
                unitPrice = it.unitPrice,
                quantity = it.quantity,
                subtotal = it.subtotal,
                discountAmount = it.discountAmount,
                taxAmount = it.taxAmount,
                total = it.total
            )
        }

        // 6) Crear orden y guardarla (historial)
        val order = Order(
            id = UUID.randomUUID().toString(),
            customer = customer,
            items = items,
            subtotal = pricing.subtotal,
            discountTotal = pricing.discountTotal,
            taxTotal = pricing.taxTotal,
            total = pricing.total
        )

        orderRepository.save(order)
        return order
    }
}