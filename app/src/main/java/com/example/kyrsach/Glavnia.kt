package com.example.kyrsach

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.view.View

class Glavnia : AppCompatActivity()
{
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_glavnia)

        val help: TextView = findViewById(R.id.text_help)
        val helpNew: TextView = findViewById(R.id.text_help_new)
        val akkaynt: ImageView = findViewById(R.id.image_akkaunt)
        val katalog: ImageView = findViewById(R.id.image_katalog)

        help.setOnClickListener{
            help.visibility = View.GONE
            helpNew.visibility = View.VISIBLE
            helpNew.textSize = 20f
        }

        katalog.setOnClickListener{
            val intent = Intent(this, OrgList::class.java)
            startActivity(intent)
        }

        akkaynt.setOnClickListener{
            val intent = Intent(this, Akkaynt::class.java)
            startActivity(intent)
        }
    }
}
