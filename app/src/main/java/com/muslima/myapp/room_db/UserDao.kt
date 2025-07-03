package com.muslima.myapp.room_db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface UserDao {
    @Query("SELECT * FROM user")
    fun showAllUsers():List<User>
    @Insert
    fun userAdd(user: User)
    @Update
    fun userEdit(user: User)
    @Delete
    fun userRemove(user: User)
}