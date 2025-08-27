package com.muslima.myapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.muslima.myapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var n=0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.plusBtn.setOnClickListener {
            n++
            binding.numberTv.text="$n"
        }
        binding.minusBtn.setOnClickListener {
            n--
            binding.numberTv.text="$n"
        }
    }
}