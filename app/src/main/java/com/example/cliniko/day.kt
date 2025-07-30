package com.example.cliniko

import android.os.Bundle
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import java.util.*
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class day : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_day)

        val category = intent.getStringExtra("category") ?: "Unknown"

        val headerText = findViewById<TextView>(R.id.dayPageHeader)
        headerText.text = "Selected Category: $category"




                val b = findViewById<Button>(R.id.bookBtn)
                b.setOnClickListener {
                    val intent = Intent(this, done::class.java)
                    startActivity(intent)
                }

                val tvDate = findViewById<TextView>(R.id.d)
                val tvTime = findViewById<TextView>(R.id.t)

                // Show Date Picker
                tvDate.setOnClickListener {
                    val c = Calendar.getInstance()
                    val year = c.get(Calendar.YEAR)
                    val month = c.get(Calendar.MONTH)
                    val day = c.get(Calendar.DAY_OF_MONTH)

                    val datePickerDialog = DatePickerDialog(this, { _, y, m, d ->
                        tvDate.text = "$d/${m + 1}/$y"
                    }, year, month, day)
                    datePickerDialog.datePicker.minDate = c.timeInMillis



                    datePickerDialog.show()
                }

                // Show Time Picker
                tvTime.setOnClickListener {
                    val c = Calendar.getInstance()
                    val hour = c.get(Calendar.HOUR_OF_DAY)
                    val minute = c.get(Calendar.MINUTE)

                    val timePickerDialog = TimePickerDialog(this, { _, h, m ->
                        tvTime.text = String.format("%02d:%02d", h, m)
                    }, hour, minute, false)

                    timePickerDialog.show()
                }
            }
        }

