package com.example.calculadora

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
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

            //Instanciamos los Componentes de la Actividad
            val Numero1 = findViewById<EditText>(R.id.CAJA1)
            val Numero2 = findViewById<EditText>(R.id.CAJA2)
            val BotonSumar = findViewById<Button>(R.id.BtnSum)
            val BotonRestar  = findViewById<Button>(R.id.BtnRest)
            val BotonMultiplicar  = findViewById<Button>(R.id.BtnMult)
            val BotonDividir = findViewById<Button>(R.id.BtnDiv)
            val BotonResultado = findViewById<Button>(R.id.BtnDiv)
        }
    }
}