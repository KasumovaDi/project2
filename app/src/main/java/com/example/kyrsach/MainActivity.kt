package com.example.kyrsach

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity()
{
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val userLogin: EditText = findViewById(R.id.user_login)
        val userPass: EditText = findViewById(R.id.user_password)
        val userEmail: EditText = findViewById(R.id.user_email)
        val button: Button = findViewById(R.id.button_forward)
        val linkToVoity: TextView = findViewById(R.id.text_voity)

        linkToVoity.setOnClickListener {
            val intent = Intent(this, vxod::class.java)
            startActivity(intent)
        }
        button.setOnClickListener {
            val login = userLogin.text.toString().trim()
            val pass = userPass.text.toString().trim()
            val email = userEmail.text.toString().trim()

            if (login.isEmpty() || pass.isEmpty() || email.isEmpty())
            {
                Toast.makeText(this, "Не все поля заполнены", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            val db = DbHelper(this, null)

            if (db.userReg(login))
            {
                Toast.makeText(this, "Пользователь с таким логином уже существует", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!isPasswordValid(pass))
            {
                Toast.makeText(this, "Пароль не надежный. Пароль должен быть длиной 4-16 символов, содержать цифру и заглавную букву.", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            Storage.getInstance().userLogin = login
            Storage.getInstance().userPassword = pass
            Storage.getInstance().userEmail = email

            userLogin.text.clear()
            userPass.text.clear()
            userEmail.text.clear()

            val intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)
        }
    }
    private fun isPasswordValid(password: String): Boolean
    {
        return password.length in 4..16 && password.any {it.isUpperCase()} && password.any {it.isDigit()}
    }
}
