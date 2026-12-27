package com.example.restaurante

import android.os.Bundle
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import com.example.restaurante.modelo.CartaRestaurante
import com.example.restaurante.modelo.Cuenta
import com.example.restaurante.modelo.ItemPedido
import com.example.restaurante.util.FormatoPesos

class MainActivity : AppCompatActivity() {

    // Un ItemPedido por cada platillo de la carta
    private val itemPastelDeChoclo = ItemPedido(CartaRestaurante.pastelDeChoclo)
    private val itemCazuela = ItemPedido(CartaRestaurante.cazuela)

    // La cuenta de la mesa reúne los platillos consumidos
    private val cuentaMesa = Cuenta(listOf(itemPastelDeChoclo, itemCazuela))

    // Referencias a las vistas (se buscan solo cuando se necesitan)
    private val etCantidadPastel by lazy { findViewById<EditText>(R.id.etCantidadPastel) }
    private val etCantidadCazuela by lazy { findViewById<EditText>(R.id.etCantidadCazuela) }
    private val tvSubtotalPastel by lazy { findViewById<TextView>(R.id.tvSubtotalPastel) }
    private val tvSubtotalCazuela by lazy { findViewById<TextView>(R.id.tvSubtotalCazuela) }
    private val swPropina by lazy { findViewById<Switch>(R.id.swPropina) }
    private val tvTotalSinPropina by lazy { findViewById<TextView>(R.id.tvTotalSinPropina) }
    private val tvMontoPropina by lazy { findViewById<TextView>(R.id.tvMontoPropina) }
    private val tvTotalConPropina by lazy { findViewById<TextView>(R.id.tvTotalConPropina) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }

        mostrarPreciosDeLaCarta()
        configurarEventos()
        actualizarPantalla()
    }

    /** Muestra el precio unitario de cada platillo con formato de pesos. */
    private fun mostrarPreciosDeLaCarta() {
        findViewById<TextView>(R.id.tvPrecioPastel).text =
            FormatoPesos.formatear(CartaRestaurante.pastelDeChoclo.precioUnitario)
        findViewById<TextView>(R.id.tvPrecioCazuela).text =
            FormatoPesos.formatear(CartaRestaurante.cazuela.precioUnitario)
    }

    /** Registra los eventos que actualizan los montos en tiempo real. */
    private fun configurarEventos() {
        etCantidadPastel.doAfterTextChanged {
            itemPastelDeChoclo.cantidad = leerCantidad(etCantidadPastel.text.toString())
            actualizarPantalla()
        }

        etCantidadCazuela.doAfterTextChanged {
            itemCazuela.cantidad = leerCantidad(etCantidadCazuela.text.toString())
            actualizarPantalla()
        }

        swPropina.setOnCheckedChangeListener { _, _ ->
            actualizarPantalla()
        }
    }

    /** Convierte el texto ingresado en una cantidad; si no es válido, es 0. */
    private fun leerCantidad(texto: String): Int = texto.toIntOrNull() ?: 0

    /** Recalcula y muestra todos los montos de la pantalla. */
    private fun actualizarPantalla() {
        val incluirPropina = swPropina.isChecked

        tvSubtotalPastel.text = FormatoPesos.formatear(itemPastelDeChoclo.calcularSubtotal())
        tvSubtotalCazuela.text = FormatoPesos.formatear(itemCazuela.calcularSubtotal())

        val totalSinPropina = cuentaMesa.calcularSubtotal()
        val montoPropina = cuentaMesa.calcularPropina(incluirPropina)
        val totalConPropina = cuentaMesa.calcularTotal(incluirPropina)

        tvTotalSinPropina.text =
            "Total sin propina: ${FormatoPesos.formatear(totalSinPropina)}"
        tvMontoPropina.text =
            "Propina: ${FormatoPesos.formatear(montoPropina)}"
        tvTotalConPropina.text =
            "Total a pagar: ${FormatoPesos.formatear(totalConPropina)}"
    }
}
