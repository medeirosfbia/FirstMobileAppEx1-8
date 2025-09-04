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

class TelaEx1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tela_ex1)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var dist = findViewById<EditText>(R.id.editD);
        var time = findViewById<EditText>(R.id.editT);
        var btnCalc = findViewById<Button>(R.id.btnCalc);
        var textResult = findViewById<TextView>(R.id.textResult);

        btnCalc.setOnClickListener {
            try {
                val distDouble = dist.text.toString().toDouble();
                val timeDouble = time.text.toString().toDouble();
                val result = distDouble / timeDouble;
                textResult.text = "Resultado: " + result.toString();
            }
            catch (e: Exception) {
                Toast.makeText(this, "Digite um valor válido", Toast.LENGTH_SHORT).show()
            }
        }

    }
}