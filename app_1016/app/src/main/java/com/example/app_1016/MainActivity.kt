package com.example.app_1016

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {
    private lateinit var startDateBtn: Button
    private lateinit var endDateBtn: Button
    private lateinit var resultText: TextView
    private var startDate: Calendar? = null
    private var endDate: Calendar? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        startDateBtn = findViewById(R.id.startDateBtn)
        endDateBtn = findViewById(R.id.endDateBtn)
        resultText = findViewById(R.id.resultText)
        startDateBtn.setOnClickListener {
            showDatePicker { date ->
                startDate = date
                startDateBtn.text = formatDate(date)
                calculateDays()
            }
        }
        endDateBtn.setOnClickListener {
            showDatePicker { date ->
                endDate = date
                endDateBtn.text = formatDate(date)
                calculateDays()
            }
        }
        val changeActivityButton: Button = findViewById(R.id.changeActivity)
        val number = 22.33

        changeActivityButton.setOnClickListener {

            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("numberValue", number)
            startActivity(intent)
        }
    }



    private fun showDatePicker(onDateSelected: (Calendar) -> Unit) {
        val now = Calendar.getInstance()
        DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                val selectedDate = Calendar.getInstance()
                selectedDate.set(year, month, dayOfMonth)
                onDateSelected(selectedDate)
            },
            now.get(Calendar.YEAR),
            now.get(Calendar.MONTH),
            now.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun formatDate(date: Calendar): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return sdf.format(date.time)
    }

    private fun calculateDays() {
        if (startDate != null && endDate != null) {
            val diffMillis = endDate!!.timeInMillis - startDate!!.timeInMillis
            val days = (diffMillis / (1000 * 60 * 60 * 24)).toInt()
            resultText.text =
                "두 날짜 사이의 일수: ${days}일"
        }
    }
}