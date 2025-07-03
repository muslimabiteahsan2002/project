package com.muslima.myapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.muslima.myapp.databinding.ActivityAddBinding
import com.muslima.myapp.room_db.User
import com.muslima.myapp.room_db.UserDao
import com.muslima.myapp.room_db.ageKey
import com.muslima.myapp.room_db.emailKey
import com.muslima.myapp.room_db.idKey
import com.muslima.myapp.room_db.nameKey
import com.muslima.myapp.room_db.phoneKey
import com.muslima.myapp.room_db.userCon

class AddActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddBinding
    private lateinit var db: UserDao
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db = userCon(this).userDao()
        if (intent.hasExtra(idKey)) {
            binding.abdBtn.text = "Edit Data"
            val idData = intent.getIntExtra(idKey, 0)
            val nameData = intent.getStringExtra(nameKey)
            val emailData = intent.getStringExtra(emailKey)
            val phoneData = intent.getStringExtra(phoneKey)
            val ageData = intent.getIntExtra(ageKey, 0)
            editData(idData, nameData, emailData, phoneData, ageData)
        } else {
            addData()
        }
    }

    private fun editData(
        idData: Int,
        nameData: String?,
        emailData: String?,
        phoneData: String?,
        ageData: Int
    ) {
        binding.nameEt.setText(nameData)
        binding.emailEt.setText(emailData)
        binding.phoneEt.setText(phoneData)
        binding.ageEt.setText(ageData.toString())
        binding.abdBtn.setOnClickListener {
            val name = binding.nameEt.text.toString().trim()
            val email = binding.emailEt.text.toString().trim()
            val phone = binding.phoneEt.text.toString().trim()
            val age = binding.ageEt.text.toString().trim()
            val user = User(idData, name, email, phone, age.toInt())
            db.userEdit(user)
            val goToShowUsers = Intent(this@AddActivity, MainActivity::class.java)
            startActivity(goToShowUsers)
        }
    }

    private fun addData() {
        binding.abdBtn.setOnClickListener {
            val name = binding.nameEt.text.toString().trim()
            val email = binding.emailEt.text.toString().trim()
            val phone = binding.phoneEt.text.toString().trim()
            val age = binding.ageEt.text.toString().trim()
            if (name.isEmpty()) {
                binding.nameEt.error = "Enter your name"
            } else if (email.isEmpty()) {
                binding.emailEt.error = "Enter your email"
            } else if (phone.isEmpty()) {
                binding.phoneEt.error = "Enter your phone"
            } else if (age.isEmpty()) {
                binding.ageEt.error = "Enter your age"
            } else {
                val user = User(0, name, email, phone, age.toInt())
                db.userAdd(user)
                val goToShowUsers = Intent(this@AddActivity, MainActivity::class.java)
                startActivity(goToShowUsers)
            }
        }
    }
}