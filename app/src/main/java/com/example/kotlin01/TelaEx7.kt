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

class TelaEx7 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tela_ex7)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var velocidadeInicial = findViewById<EditText>(R.id.editVelocidadeInicial);
        var aceleracao = findViewById<EditText>(R.id.editAceleracao);
        var deltaS = findViewById<EditText>(R.id.editDeltaS);
        var btnCalc = findViewById<Button>(R.id.btnCalcTorri);
        var textResult = findViewById<TextView>(R.id.textResultTorri);

        btnCalc.setOnClickListener {
            try {
                val veloIn = velocidadeInicial.text.toString().toDouble();
                val a = aceleracao.text.toString().toDouble();
                val deltaS = deltaS.text.toString().toDouble();
                // v^2 = v0^2 + 2 * a * Δs
                var result = veloIn.pow(2) + 2 * a * deltaS;
                result = sqrt(result);
                textResult.text = "Resultado de V Final: " + String.format("%.2f", result);
            }
            catch (e: Exception) {
                Toast.makeText(this, "Digite um valor válido", Toast.LENGTH_SHORT).show()
            }
        }
    }
}