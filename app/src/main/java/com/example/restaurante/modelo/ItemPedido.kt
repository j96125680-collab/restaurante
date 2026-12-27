package com.example.restaurante.modelo

/**
 * Un platillo consumido por la mesa, junto con la cantidad pedida.
 */
class ItemPedido(val platillo: Platillo) {

    // La cantidad nunca puede ser negativa
    var cantidad: Int = 0
        set(valor) {
            field = valor.coerceAtLeast(0)
        }

    /** Subtotal del item: precio unitario por cantidad. */
    fun calcularSubtotal(): Int = platillo.precioUnitario * cantidad
}