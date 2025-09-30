package com.example.kyrsach

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        val userName: EditText = findViewById(R.id.user_name)
        val userSecondName: EditText = findViewById(R.id.user_second_name)
        val userLastName: EditText = findViewById(R.id.user_lastName)
        val button: Button = findViewById(R.id.button_reg)

        button.setOnClickListener {
            val name = userName.text.toString().trim()
            val secondName = userSecondName.text.toString().trim()
            val lastName = userLastName.text.toString().trim()

            if (name.isEmpty() || secondName.isEmpty() || lastName.isEmpty()) {
                Toast.makeText(this, "Не все поля заполнены", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val db = DbHelper(this, null)
            val login = Storage.getInstance().userLogin.toString()
            val pass = Storage.getInstance().userPassword.toString()
            val email = Storage.getInstance().userEmail.toString()

            val user = User(login, pass, email, name, secondName, lastName)
            db.addUser(user)
            Toast.makeText(this, "Пользователь $login добавлен", Toast.LENGTH_LONG).show()

            userName.text.clear()
            userSecondName.text.clear()
            userLastName.text.clear()

            val intent = Intent(this, Glavnia::class.java)
            startActivity(intent)
        }
    }
}