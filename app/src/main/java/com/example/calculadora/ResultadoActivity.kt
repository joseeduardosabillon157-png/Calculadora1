package com.example.calculadora

import android.os.Bundle
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class ResultadoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)
        //Resultado
        val Resultado = findViewById<EditText>(R.id.Resultado)
        //Resultado
        val valor = intent.getDoubleExtra("resultado", 0.0)

        Resultado.setText(valor.toString())
    }
}
