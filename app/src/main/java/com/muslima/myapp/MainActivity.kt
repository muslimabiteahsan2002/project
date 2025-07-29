package com.muslima.myapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import com.muslima.myapp.ResultActivity.Companion.data
import com.muslima.myapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val metric = "Metric units"
    private val english = "English units"
    private val unitList = listOf(metric, english)
    private var isMetric = true
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, unitList)
        binding.bmiSpinner.adapter = adapter
        binding.bmiSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                when (unitList[position]) {
                    metric -> {
                        binding.weightTv.text = "KG"
                        binding.heightTv.text = "M"
                        isMetric = true
                    }

                    english -> {
                        binding.weightTv.text = "LBS"
                        binding.heightTv.text = "IN"
                        isMetric = false
                    }
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
        binding.showResult.setOnClickListener {
            val weightStr = binding.weightET.text.toString().trim()
            val heightStr = binding.heightET.text.toString().trim()
            if (weightStr.isEmpty()) {
                binding.weightET.error = "Please, enter the weight"
            } else if (heightStr.isEmpty()) {
                binding.heightET.error = "Please, Enter the height"
            } else {
                val weight = weightStr.toFloat()
                val height = heightStr.toFloat()
                setBMICalculator(weight, height)
            }
        }
    }

    private fun setBMICalculator(weight: Float, height: Float) {
        val bmi=if (isMetric) {
            weight / (height * height)
        } else {
            (703 * weight) / (height * height)
        }
        val myBmiResult=Intent(this,ResultActivity::class.java)
        myBmiResult.putExtra(data,bmi)
        startActivity(myBmiResult)
    }
}