package com.example.kyrsach

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Akkaynt: AppCompatActivity()
{
    private lateinit var dbHelper: DbHelper

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_akkaynt)

        dbHelper = DbHelper(this, null)
        val userName: TextView = findViewById(R.id.userName)
        val userEmail: TextView = findViewById(R.id.userEmail)
        val editProfileButton: Button = findViewById(R.id.editProfileButton)
        val favoriteButton: Button = findViewById(R.id.favorite_button)
        val ExitButton: Button = findViewById(R.id.exit_button)
        val deleteAkkaynt: TextView = findViewById(R.id.delete_akkaynt)

        val userId = Storage.getInstance().userId
        if (userId == null)
        {
            Log.e("Akkaynt", "User ID is null.")
            userName.text = "Имя не найдено"
            userEmail.text = "Почта не найдена"
            return
        }

        val user = dbHelper.getUserById(userId.toInt())
        if (user != null)
        {
            userName.text = "${user.secondName} ${user.name} ${user.lastName}"
            userEmail.text = user.email
        }
        else
        {
            userName.text = "Имя не найдено"
            userEmail.text = "Почта не найдена"
        }

        editProfileButton.setOnClickListener {
            val intent = Intent(this, EditAkkaynta::class.java)
            intent.putExtra("userId", userId)
            startActivity(intent)
        }
        favoriteButton.setOnClickListener {
            val intent = Intent(this, FavoriteOrg::class.java)
            startActivity(intent)
        }
        ExitButton.setOnClickListener {
            val storage = Storage.getInstance()
            storage.userId = null
            storage.userLogin = null
            storage.userPassword = null
            storage.userEmail = null
            storage.orgId = null

            val intent = Intent(this, vxod::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        val dbHelper = DbHelper(this, null)
        val idUser = Storage.getInstance().userId
        deleteAkkaynt.setOnClickListener {
            if (idUser != null)
            {
                val isDeleted = dbHelper.deleteAccount(userId)
                if (isDeleted)
                {
                    Toast.makeText(this, "Аккаунт успешно удалён", Toast.LENGTH_SHORT).show()

                    Storage.getInstance().userId = null
                    Storage.getInstance().userLogin = null
                    Storage.getInstance().userPassword = null
                    Storage.getInstance().userEmail = null

                    val intent = Intent(this, MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }
                else
                {
                    Toast.makeText(this, "Ошибка удаления аккаунта", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}