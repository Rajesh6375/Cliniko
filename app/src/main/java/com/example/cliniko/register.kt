package com.example.cliniko

import android.content.Intent
import android.os.Bundle
import android.widget.*
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class register : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)


        val r= findViewById<Button>(R.id.re)
        r.setOnClickListener{
            val intent = Intent(this, appointment::class.java)
            startActivity(intent)


            val emailEditText = findViewById<EditText>(R.id.e)
            val mobileEditText = findViewById<EditText>(R.id.n)
            val passwordEditText = findViewById<EditText>(R.id.p)
            val rePasswordEditText = findViewById<EditText>(R.id.pr)
            val registerButton = findViewById<Button>(R.id.re)

            registerButton.setOnClickListener {
                val email = emailEditText.text.toString().trim()
                val mobile = mobileEditText.text.toString().trim()
                val password = passwordEditText.text.toString()
                val rePassword = rePasswordEditText.text.toString()

                when {
                    !email.contains("@") -> {
                        emailEditText.error = "Invalid email (must contain @)"
                    }
                    mobile.length != 10 || !mobile.all { it.isDigit() } -> {
                        mobileEditText.error = "Enter valid 10-digit mobile number"
                    }
                    password != rePassword -> {
                        rePasswordEditText.error = "Passwords do not match"
                    }
                    else -> {
                        Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show()
                        // Add your further code (like saving user or moving to next screen)
                    }
                }
            }
        }
        }
    }
