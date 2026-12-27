package com.example.restaurante.util

import java.text.NumberFormat
import java.util.Locale

/**
 * Da formato de pesos chilenos a los montos, por ejemplo $12.000.
 */
object FormatoPesos {

    private val formatoChileno: NumberFormat =
        NumberFormat.getCurrencyInstance(Locale("es", "CL"))

    fun formatear(monto: Int): String = formatoChileno.format(monto)
}