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

class TelaEx2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tela_ex2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var massa = findViewById<EditText>(R.id.editM);
        var acel = findViewById<EditText>(R.id.editA);
        var btnCalcF = findViewById<Button>(R.id.btnCalcF);
        var textResultF = findViewById<TextView>(R.id.textResultF);

        btnCalcF.setOnClickListener {
            try {
                val massaDouble = massa.text.toString().toDouble();
                val acelDouble = acel.text.toString().toDouble();
                val result = massaDouble * acelDouble;
                textResultF.text = "Resultado: " + result.toString();
            }
            catch (e: Exception) {
                Toast.makeText(this, "Digite um valor válido", Toast.LENGTH_SHORT).show()
            }
        }
    }
}