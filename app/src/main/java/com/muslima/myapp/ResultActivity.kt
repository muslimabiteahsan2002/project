package com.muslima.myapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.muslima.myapp.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val bmiData = intent.getFloatExtra(data, 0.0f)
        binding.showData.text = "BMI: $bmiData"
        bmiStatus(bmiData)
    }

    private fun bmiStatus(bmiData: Float) {
        val statusBmi = if (bmiData <= 18.4) {
            "Underweight"
        } else if (bmiData == 18.5f && bmiData <= 24.9) {
            "Normal"
        } else if (bmiData == 25.0f && bmiData <= 39.9) {
            "Overweight"
        } else {
            "Obese"
        }
        binding.showTv.text = "BMI status : $statusBmi"
    }

    companion object {
        const val data = "result"
    }
}