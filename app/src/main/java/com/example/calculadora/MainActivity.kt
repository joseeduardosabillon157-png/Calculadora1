package com.example.calculadora

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Ajuste de márgenes del sistema (opcional)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Definir Variables
        val numero1 = findViewById<EditText>(R.id.CAJA1)
        val numero2 = findViewById<EditText>(R.id.CAJA2)
        val botonSumar = findViewById<Button>(R.id.BtnSum)
        val botonRestar = findViewById<Button>(R.id.BtnRest)
        val botonMultiplicar = findViewById<Button>(R.id.BtnMult)
        val botonDividir = findViewById<Button>(R.id.BtnDiv)
        val resultado = findViewById<TextView>(R.id.Resultado) // <-- TextView

        // Función para obtener números y validar
        fun obtenerNumeros(): Pair<Double, Double>? {
            if (numero1.text.isEmpty() || numero2.text.isEmpty()) {
                Toast.makeText(this, "Ingrese ambos números", Toast.LENGTH_SHORT).show()
                return null
            }
            return Pair(
                numero1.text.toString().toDouble(),
                numero2.text.toString().toDouble()
            )
        }

        // Botón Sumar
        botonSumar.setOnClickListener {
            val nums = obtenerNumeros() ?: return@setOnClickListener
            resultado.text = "Resultado: ${nums.first + nums.second}"
        }

        // Botón Restar
        botonRestar.setOnClickListener {
            val nums = obtenerNumeros() ?: return@setOnClickListener
            resultado.text = "Resultado: ${nums.first - nums.second}"
        }

        // Botón Multiplicar
        botonMultiplicar.setOnClickListener {
            val nums = obtenerNumeros() ?: return@setOnClickListener
            resultado.text = "Resultado: ${nums.first * nums.second}"
        }

        // Botón Dividir
        botonDividir.setOnClickListener {
            val nums = obtenerNumeros() ?: return@setOnClickListener
            if (nums.second == 0.0) {
                Toast.makeText(this, "No se puede dividir entre 0", Toast.LENGTH_SHORT).show()
            } else {
                resultado.text = "Resultado: ${nums.first / nums.second}"
            }
        }
    }
}