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
import kotlin.math.sqrt

class TelaEx8 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tela_ex8)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var c1Text = findViewById<EditText>(R.id.editC1);
        var v1Text = findViewById<EditText>(R.id.editV1);
        var c2Text = findViewById<EditText>(R.id.editC2);
        var v2Text = findViewById<EditText>(R.id.editV2);
        var btnCalc = findViewById<Button>(R.id.btnCalcDiluicao);
        var textResult = findViewById<TextView>(R.id.textResultDiluicao);

        btnCalc.setOnClickListener {
            try {
                val c1 = c1Text.text.toString().toDoubleOrNull();
                val v1 = v1Text.text.toString().toDoubleOrNull();
                val c2 = c2Text.text.toString().toDoubleOrNull();
                val v2 = v2Text.text.toString().toDoubleOrNull();

                var result = 0.00;
                var resultText = "";
                when {
                    c1 == null && c2 != null && v2 != null && v1 != null -> {
                        result = (c2 * v2) / v1;
                        resultText = "C1 = ${String.format("%.2f", result)}";
                    }
                    c1 != null && c2 == null && v2 != null && v1 != null -> {
                        result = (c1 * v1) / v2;
                        resultText = "C2 = ${String.format("%.2f", result)}";
                    }
                    c1 != null && c2 != null && v2 == null && v1 != null -> {
                        result = (c1 * v1) / c2
                        resultText = "V2 = ${String.format("%.2f", result)}";
                    }
                    c1 != null && c2 != null && v2 != null && v1 == null -> {
                        result = (c2 * v2) / c1;
                        resultText = "V1 = ${String.format("%.2f", result)}";
                    }
                }
                textResult.text = resultText
            }
            catch (e: Exception) {
                Toast.makeText(this, "Digite um valor válido", Toast.LENGTH_SHORT).show()
            }

        }
    }
}