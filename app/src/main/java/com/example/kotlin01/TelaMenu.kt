package com.example.kotlin01

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class TelaMenu : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tela_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var btnEx1 = findViewById<Button>(R.id.btnEx1);
        var btnEx2 = findViewById<Button>(R.id.btnEx2);
        var btnEx3 = findViewById<Button>(R.id.btnEx3);
        var btnEx4 = findViewById<Button>(R.id.btnEx4);
        var btnEx5 = findViewById<Button>(R.id.btnEx5);
        var btnEx6 = findViewById<Button>(R.id.btnEx6);
        var btnEx7 = findViewById<Button>(R.id.btnEx7);
        var btnEx8 = findViewById<Button>(R.id.btnEx8);

        btnEx1.setOnClickListener {
            val int = Intent(this, TelaEx1::class.java);
            startActivity(int);
        }
        btnEx2.setOnClickListener {
            val int = Intent(this, TelaEx2::class.java);
            startActivity(int);
        }
        btnEx3.setOnClickListener {
            val int = Intent(this, TelaEx3::class.java);
            startActivity(int);
        }
        btnEx4.setOnClickListener {
            val int = Intent(this, TelaEx4::class.java);
            startActivity(int);
        }
        btnEx5.setOnClickListener {
            val int = Intent(this, TelaEx5::class.java);
            startActivity(int);
        }
        btnEx6.setOnClickListener {
            val int = Intent(this, TelaEx6::class.java);
            startActivity(int);
        }
        btnEx7.setOnClickListener {
            val int = Intent(this, TelaEx7::class.java);
            startActivity(int);
        }
        btnEx8.setOnClickListener {
            val int = Intent(this, TelaEx8::class.java);
            startActivity(int);
        }


    }
}