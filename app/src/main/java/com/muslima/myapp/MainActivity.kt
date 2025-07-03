package com.muslima.myapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import com.muslima.myapp.databinding.ActivityMainBinding
import com.muslima.myapp.room_db.User
import com.muslima.myapp.room_db.UserAdapter
import com.muslima.myapp.room_db.UserDao
import com.muslima.myapp.room_db.ageKey
import com.muslima.myapp.room_db.emailKey
import com.muslima.myapp.room_db.idKey
import com.muslima.myapp.room_db.nameKey
import com.muslima.myapp.room_db.phoneKey
import com.muslima.myapp.room_db.userCon

class MainActivity : AppCompatActivity(), UserAdapter.UserClickListener {
    private lateinit var binding: ActivityMainBinding
    private lateinit var db: UserDao
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db = userCon(this).userDao()
        binding.addBtn.setOnClickListener {
            val add = Intent(this, AddActivity::class.java)
            startActivity(add)
        }
    }

    override fun onResume() {
        super.onResume()
        val userAdapter = UserAdapter(this)
        binding.showDataRcv.adapter = userAdapter
        val userAll = db.showAllUsers()
        userAdapter.submitList(userAll)

    }

    override fun userEditListener(user: User) {
        val edit = Intent(this, AddActivity::class.java)
        edit.putExtra(idKey, user.id)
        edit.putExtra(nameKey, user.name)
        edit.putExtra(emailKey, user.email)
        edit.putExtra(phoneKey, user.phone)
        edit.putExtra(ageKey, user.age)
        startActivity(edit)
    }

    override fun userRemoveListener(user: User) {
        val builder=AlertDialog.Builder(this)
        builder.setTitle("Do you want to delete user?")
        builder.setMessage("Are you sure?")
        builder.setIcon(R.drawable.round_warning_amber_24)
        builder.setPositiveButton("Yes"){_,_->
            db.userRemove(user)
        }
        builder.setNegativeButton("No"){_,_->}
        val alert=builder.create()
        alert.show()
    }

    override fun userListener(user: User) {
        val show = Intent(this, ShowSingleUserActivity::class.java)
        show.putExtra(idKey, user.id)
        show.putExtra(nameKey, user.name)
        show.putExtra(emailKey, user.email)
        show.putExtra(phoneKey, user.phone)
        show.putExtra(ageKey, user.age)
        startActivity(show)
    }

}