package com.example.cliniko

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import android.widget.*
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val emailEditText = findViewById<EditText>(R.id.le)


        val r= findViewById<Button>(R.id.sign)
        r.setOnClickListener{
            val intent = Intent(this, register::class.java)
            startActivity(intent)
        }

        val l= findViewById<Button>(R.id.log)
        l.setOnClickListener{
            val intent = Intent(this, appointment::class.java)
            startActivity(intent)



        }

    }
}