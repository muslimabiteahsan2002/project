package com.muslima.myapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.muslima.myapp.databinding.ActivityShowSingleUserBinding
import com.muslima.myapp.room_db.ageKey
import com.muslima.myapp.room_db.emailKey
import com.muslima.myapp.room_db.nameKey
import com.muslima.myapp.room_db.phoneKey

class ShowSingleUserActivity : AppCompatActivity() {
    private lateinit var binding: ActivityShowSingleUserBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShowSingleUserBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val name = intent.getStringExtra(nameKey)
        val email = intent.getStringExtra(emailKey)
        val phone = intent.getStringExtra(phoneKey)
        val age = intent.getIntExtra(ageKey, 0)
        binding.nameTv.text = name
        binding.emailTv.text = email
        binding.phoneTv.text = phone
        binding.ageTv.text = "$age years old"
    }
}