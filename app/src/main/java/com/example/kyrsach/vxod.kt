package com.example.kyrsach

import android.content.Intent
import android.os.Build.VERSION_CODES.R
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class vxod: AppCompatActivity()
{
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_vxod)

        val userLogin: EditText = findViewById(R.id.user_login_voity)
        val userPass: EditText = findViewById(R.id.user_password_voity)
        val button: Button = findViewById(R.id.button_voity)
        val linkToReg: TextView = findViewById(R.id.text_reg)


        linkToReg.setOnClickListener{
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
        button.setOnClickListener {
            val login = userLogin.text.toString().trim()
            val pass = userPass.text.toString().trim()

            if (login == "" || pass == "")
            {
                Toast.makeText(this, "Не все поля заполнены", Toast.LENGTH_LONG).show()
            }
            else
            {
                val db = DbHelper(this, null)
                val vxod = db.getUser(login, pass)

                if (vxod)
                {
                    Toast.makeText(this, "Пользователь $login вошел", Toast.LENGTH_LONG).show()
                    userLogin.text.clear()
                    userPass.text.clear()

                    val intent = Intent(this, Glavnia::class.java)
                    startActivity(intent)

                }
                else
                {
                    Toast.makeText(this, "Пользователь $login не найден", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
