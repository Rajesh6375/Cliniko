package com.example.cliniko
import android.content.Intent
import androidx.cardview.widget.CardView
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class appointment : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_appointment)





                val xrayCard = findViewById<CardView>(R.id.xrayCard)
                val bloodTestCard = findViewById<CardView>(R.id.bloodTestCard)
                val sonographyCard = findViewById<CardView>(R.id.sonographyCard)

                // Set click listeners
                xrayCard.setOnClickListener {
                    goToDayPage("X-Ray")
                }

                bloodTestCard.setOnClickListener {
                    goToDayPage("Blood Test")
                }

                sonographyCard.setOnClickListener {
                    goToDayPage("Sonography")
                }
            }

            private fun goToDayPage(category: String) {
                val intent = Intent(this, day::class.java)
                intent.putExtra("category", category)
                startActivity(intent)
            }
        }



