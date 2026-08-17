package com.example.restaurantapp

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import com.example.restaurantapp.databinding.ActivityMainBinding
import com.example.restaurantapp.model.Pedido
import java.text.NumberFormat
import java.util.Locale

@Suppress("DEPRECATION")
class MainActivity : AppCompatActivity() {

    // Conecto MainActivity con activity_main.xml
    private lateinit var binding: ActivityMainBinding

    // Objeto para realizar los cálculos
    private lateinit var pedido: Pedido

    // Peso chileno
    private val formato =
        NumberFormat.getCurrencyInstance(Locale("es", "CL"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Conector del XML con Kotlin
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        // Creamos el objeto Pedido
        pedido = Pedido()

        // Detectar cambios en la cantidad de Pastel de Choclo
        binding.etPastel.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {
            }

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {
                actualizar()
            }

            override fun afterTextChanged(s: Editable?) {
            }
        })

        // Detectar cambios en la cantidad de Cazuela
        binding.etCazuela.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {
            }

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {
            }

            override fun afterTextChanged(s: Editable?) {
                actualizar()
            }
        })

        // Detectar cuando se activa o desactiva la propina
        binding.swPropina.setOnCheckedChangeListener { _, _ ->
            actualizar()
        }

        // Mostrar valores iniciales
        actualizar()
    }

    private fun actualizar() {

        // Obtener cantidad de Pastel
        val cantidadPastel =
            if (binding.etPastel.text.toString().isEmpty()) {
                0
            } else {
                binding.etPastel.text.toString().toInt()
            }

        // Obtener cantidad de Cazuela
        val cantidadCazuela =
            if (binding.etCazuela.text.toString().isEmpty()) {
                0
            } else {
                binding.etCazuela.text.toString().toInt()
            }

        // Calcular subtotal del Pastel
        val subtotalPastel =
            pedido.subtotalPastel(cantidadPastel)

        // Calcular subtotal de la Cazuela
        val subtotalCazuela =
            pedido.subtotalCazuela(cantidadCazuela)

        // Mostrar subtotal del Pastel
        binding.tvSubtotalPastel.text =
            formato.format(subtotalPastel)

        // Mostrar subtotal de la Cazuela
        binding.tvSubtotalCazuela.text =
            formato.format(subtotalCazuela)

        // Calcular total de comida
        val total =
            pedido.totalSinPropina(
                cantidadPastel,
                cantidadCazuela
            )

        // Mostrar total sin propina
        binding.tvTotalComida.text =
            formato.format(total)

        // Comprobar si se seleccionó propina
        if (binding.swPropina.isChecked) {

            // Calcular propina del 10%
            val montoPropina =
                pedido.propina(total)

            // Mostrar propina
            binding.tvPropina.text =
                formato.format(montoPropina)

            // Mostrar total final
            binding.tvTotalFinal.text =
                formato.format(
                    pedido.totalConPropina(total)
                )

        } else {

            // Sin propina
            binding.tvPropina.text =
                formato.format(0)

// Total final igual al total de comida
            binding.tvTotalFinal.text =
                formato.format(total)
        }
    }
}
