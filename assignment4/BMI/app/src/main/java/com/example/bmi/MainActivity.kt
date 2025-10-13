package com.example.bmi

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var etHeight: TextInputEditText
    private lateinit var etWeight: TextInputEditText
    private lateinit var btnHeightPlus: MaterialButton
    private lateinit var btnHeightMinus: MaterialButton
    private lateinit var btnWeightPlus: MaterialButton
    private lateinit var btnWeightMinus: MaterialButton
    private lateinit var btnCalculate: MaterialButton
    private lateinit var tvResult: TextView

    private val KEY_VIS = "k_vis"
    private val KEY_TEXT = "k_text"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        etHeight = findViewById(R.id.etHeight)
        etWeight = findViewById(R.id.etWeight)
        btnHeightPlus = findViewById(R.id.btnHeightPlus)
        btnHeightMinus = findViewById(R.id.btnHeightMinus)
        btnWeightPlus = findViewById(R.id.btnWeightPlus)
        btnWeightMinus = findViewById(R.id.btnWeightMinus)
        btnCalculate = findViewById(R.id.btnCalculate)
        tvResult = findViewById(R.id.tvResult)

        btnHeightPlus.setOnClickListener { adjust(etHeight, +1) }
        btnHeightMinus.setOnClickListener { adjust(etHeight, -1) }
        btnWeightPlus.setOnClickListener { adjust(etWeight, +1) }
        btnWeightMinus.setOnClickListener { adjust(etWeight, -1) }

        btnCalculate.setOnClickListener {
            val heightCm = etHeight.text?.toString()?.toDoubleOrNull()
            val weightKg = etWeight.text?.toString()?.toDoubleOrNull()

            if (heightCm == null || heightCm <= 0) {
                toast("키를 올바르게 입력하세요(cm)."); return@setOnClickListener
            }
            if (weightKg == null || weightKg <= 0) {
                toast("체중을 올바르게 입력하세요(kg)."); return@setOnClickListener
            }

            val h = heightCm / 100.0
            val bmi = weightKg / (h * h)

            toast("$bmi")

            val (judge, desc) = judgeBmi(bmi)
            val result = buildString {
                appendLine(String.format("당신의 BMI는 %.2f", bmi))
                appendLine("$judge")
                append("$desc")
            }
            tvResult.text = result
            tvResult.visibility = View.VISIBLE
        }

        savedInstanceState?.let {
            tvResult.text = it.getString(KEY_TEXT, "")
            tvResult.visibility = if (it.getBoolean(KEY_VIS, false)) View.VISIBLE else View.GONE
        }
    }

    private fun adjust(edit: TextInputEditText, delta: Int) {
        val cur = edit.text?.toString()?.toDoubleOrNull() ?: 0.0
        val next = (cur + delta).coerceAtLeast(0.0)
        edit.setText(if (next % 1.0 == 0.0) next.toInt().toString() else next.toString())
        edit.setSelection(edit.text?.length ?: 0)
    }

    private fun judgeBmi(bmi: Double): Pair<String, String> = when {
        bmi < 18.5 -> "저체중" to "식사량을 늘리세요."
        bmi < 25.0 -> "정상" to "축하합니다. 현재 상태를 유지하세요."
        bmi < 30.0 -> "과체중" to "운동과 식사량을 조절하세요."
        else -> "비만" to "위험한 단계입니다. 다이어트와 운동이 필요합니다."
    }

    private fun toast(msg: String) = Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean(KEY_VIS, tvResult.visibility == View.VISIBLE)
        outState.putString(KEY_TEXT, tvResult.text?.toString() ?: "")
    }
}