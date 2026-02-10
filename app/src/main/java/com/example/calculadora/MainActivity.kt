package com.example.calculadora

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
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

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //Cajas de Comentario
        val numero1 = findViewById<EditText>(R.id.CAJA1)
        val numero2 = findViewById<EditText>(R.id.CAJA2)
        //Botones de Multiplicacion; Divicion; Suma y Resta
        val botonSumar = findViewById<Button>(R.id.BtnSum)
        val botonRestar = findViewById<Button>(R.id.BtnRest)
        val botonMultiplicar = findViewById<Button>(R.id.BtnMult)
        val botonDividir = findViewById<Button>(R.id.BtnDiv)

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

        botonSumar.setOnClickListener {
            val nums = obtenerNumeros() ?: return@setOnClickListener
            enviarResultado(nums.first + nums.second)
        }

        botonRestar.setOnClickListener {
            val nums = obtenerNumeros() ?: return@setOnClickListener
            enviarResultado(nums.first - nums.second)
        }

        botonMultiplicar.setOnClickListener {
            val nums = obtenerNumeros() ?: return@setOnClickListener
            enviarResultado(nums.first * nums.second)
        }

        botonDividir.setOnClickListener {
            val nums = obtenerNumeros() ?: return@setOnClickListener
            if (nums.second == 0.0) {
                Toast.makeText(this, "No se puede dividir entre 0", Toast.LENGTH_SHORT).show()
            } else {
                enviarResultado(nums.first / nums.second)
            }
        }
    }

    private fun enviarResultado(valor: Double) {
        val intent = Intent(this, ResultadoActivity::class.java)
        intent.putExtra("resultado", valor)
        startActivity(intent)
    }
}
