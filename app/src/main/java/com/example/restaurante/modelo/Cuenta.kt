package com.example.restaurante.modelo

/**
 * Cuenta de la mesa: agrupa los platillos consumidos
 * y calcula los montos con y sin propina.
 */
class Cuenta(private val itemsConsumidos: List<ItemPedido>) {

    /** Suma de los subtotales de todos los platillos (sin propina). */
    fun calcularSubtotal(): Int =
        itemsConsumidos.sumOf { it.calcularSubtotal() }

    /** Monto de la propina del 10%, solo si el cliente la incluye. */
    fun calcularPropina(incluirPropina: Boolean): Int =
        if (incluirPropina) calcularSubtotal() * PORCENTAJE_PROPINA / 100 else 0

    /** Total a pagar, con o sin propina. */
    fun calcularTotal(incluirPropina: Boolean): Int =
        calcularSubtotal() + calcularPropina(incluirPropina)

    companion object {
        const val PORCENTAJE_PROPINA = 10
    }
}