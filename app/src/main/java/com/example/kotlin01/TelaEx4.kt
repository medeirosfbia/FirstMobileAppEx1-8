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

class TelaEx4 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tela_ex4)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var temperatureF = findViewById<EditText>(R.id.editTemperature);
        var btnCalc = findViewById<Button>(R.id.btnCalcCelsius);
        var textResult = findViewById<TextView>(R.id.textResultCelsius);

        btnCalc.setOnClickListener {
            try {
                val n1Double = temperatureF.text.toString().toDouble();
                val result = (5 * (n1Double - 32) / 9);
                textResult.text = "Resultado: " + result.toString() + " °C";
            }
            catch (e: Exception) {
                Toast.makeText(this, "Digite um valor válido", Toast.LENGTH_SHORT).show()
            }
        }
    }
}