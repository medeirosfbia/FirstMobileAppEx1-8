package com.example.kotlin01

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.pow

class TelaEx3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tela_ex3)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var massa = findViewById<EditText>(R.id.editM2);
        var velocidade = findViewById<EditText>(R.id.editV);
        var btnCalc = findViewById<Button>(R.id.btnCalcE);
        var textResult = findViewById<TextView>(R.id.textResultE);

        btnCalc.setOnClickListener {
            try {
                val n1Double = massa.text.toString().toDouble();
                val n2Double = velocidade.text.toString().toDouble();
                val result = (n1Double * n2Double.pow(2)) / 2;
                textResult.text = "Resultado: " + result.toString() + " J";
            }
            catch (e: Exception) {
                Toast.makeText(this, "Digite um valor válido", Toast.LENGTH_SHORT).show()
            }
        }
    }
}