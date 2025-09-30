package com.example.kyrsach

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class orgItem: AppCompatActivity()
{
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_org_item)

        var titleOrg: TextView = findViewById(R.id.name_org)
        var descriptionOrg: TextView = findViewById(R.id.description_org)
        var textCayt: TextView = findViewById(R.id.text_cayt)
        val buttonOrg: Button = findViewById(R.id.button_org)
        val nazad: ImageView = findViewById(R.id.image_nazad)

        val orgTitle = intent.getStringExtra("org_title")
        val orgDescription = intent.getStringExtra("description_org")
        val orgLink = intent.getStringExtra("social_link")
        val accountNumber = intent.getStringExtra("account_number")
        val bankName = intent.getStringExtra("bank_name")
        val swiftCode = intent.getStringExtra("swift_code")

        titleOrg.text = orgTitle
        descriptionOrg.text = orgDescription
        textCayt.text = orgLink

        buttonOrg.setOnClickListener {
            val paymentIntent = Intent(this, Payment::class.java)
            paymentIntent.putExtra("org_name", orgTitle)
            paymentIntent.putExtra("account_number", accountNumber)
            paymentIntent.putExtra("bank_name", bankName)
            paymentIntent.putExtra("swift_code", swiftCode)
            startActivity(paymentIntent)
        }
        nazad.setOnClickListener {
            val intent = Intent(this, OrgList::class.java)
            startActivity(intent)
        }
    }
}
