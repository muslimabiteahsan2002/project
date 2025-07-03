package com.muslima.myapp.room_db

import android.content.Context
import androidx.room.Room

var db: UserDatabase? = null
fun userCon(context: Context): UserDatabase {
    if (db == null) {
        db = Room.databaseBuilder(
            context,
            UserDatabase::class.java, "user_db"
        ).allowMainThreadQueries().build()
    }
    return db as UserDatabase
}

const val idKey = "id"
const val nameKey = "name"
const val emailKey = "email"
const val phoneKey = "phone"
const val ageKey = "age"