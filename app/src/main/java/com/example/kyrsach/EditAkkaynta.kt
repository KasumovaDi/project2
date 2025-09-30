package com.example.kyrsach

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditAkkaynta: AppCompatActivity()
{
    private lateinit var dbHelper: DbHelper
    private var userId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_akkaynta)

        dbHelper = DbHelper(this, null)

        val editUserName: EditText = findViewById(R.id.edit_name)
        val editUserSecondName: EditText = findViewById(R.id.edit_sname)
        val editUserLastName: EditText = findViewById(R.id.edit_lname)
        val saveButton: Button = findViewById(R.id.saveButton)

        userId = intent.getIntExtra("userId", -1)
        val user = dbHelper.getUserById(userId)

        if (user != null)
        {
            editUserName.setText(user.name)
            editUserSecondName.setText(user.secondName)
            editUserLastName.setText(user.lastName)
        }
        saveButton.setOnClickListener {
            val updatedName = editUserName.text.toString().trim()
            val updatedSecondName = editUserSecondName.text.toString().trim()
            val updatedLastName = editUserLastName.text.toString().trim()

            if (updatedName.isEmpty() || updatedSecondName.isEmpty() || updatedLastName.isEmpty())
            {
                Toast.makeText(this, "Все поля должны быть заполнены", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            dbHelper.updateUser(userId, updatedName, updatedSecondName, updatedLastName)
            Toast.makeText(this, "Данные обновлены", Toast.LENGTH_SHORT).show()
            finish()

            val intent = Intent(this, Akkaynt::class.java)
            startActivity(intent)
        }
    }
}
