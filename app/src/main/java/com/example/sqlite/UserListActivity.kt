package com.example.sqlite

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.sqlite.databinding.ActivityUserListBinding

class UserListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUserListBinding
    private lateinit var dbHelper: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUserListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dbHelper = DBHelper(this)
        binding.rvUsers.layoutManager = LinearLayoutManager(this)

        displayUsers()
    }

    private fun displayUsers() {
        val userList = mutableListOf<User>()
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM ${DBHelper.TABLE_USERS}", null)

        if (cursor.moveToFirst()) {
            do {
                val username = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_USERNAME))
                val email = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_EMAIL))
                userList.add(User(username, email))
            } while (cursor.moveToNext())
        }
        cursor.close()

        val adapter = UserAdapter(userList)
        binding.rvUsers.adapter = adapter
    }
}
