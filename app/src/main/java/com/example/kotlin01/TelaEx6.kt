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

class TelaEx6 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tela_ex6)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var largura = findViewById<EditText>(R.id.editLargura);
        var comprimento = findViewById<EditText>(R.id.editComprimento);
        var altura = findViewById<EditText>(R.id.editAltura);
        var btnCalc = findViewById<Button>(R.id.btnCalcVolume);
        var textResult = findViewById<TextView>(R.id.textResultVolume);

        btnCalc.setOnClickListener {
            try {
                val l = largura.text.toString().toDouble();
                val c = comprimento.text.toString().toDouble();
                val h = altura.text.toString().toDouble();
                val result = l * c * h;
                textResult.text = "Resultado: " + result.toString() + " de Volume";
            }
            catch (e: Exception) {
                Toast.makeText(this, "Digite um valor válido", Toast.LENGTH_SHORT).show()
            }
        }
    }
}