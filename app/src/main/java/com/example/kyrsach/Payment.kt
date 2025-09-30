package com.example.kyrsach

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Payment: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)
        val orgName = intent.getStringExtra("org_name")
        val accountNumber = intent.getStringExtra("account_number")
        val bankName = intent.getStringExtra("bank_name")
        val swiftCode = intent.getStringExtra("swift_code")

        findViewById<TextView>(R.id.org_name).text = orgName
        findViewById<TextView>(R.id.account_number).text = accountNumber
        findViewById<TextView>(R.id.bank_name).text = bankName
        findViewById<TextView>(R.id.swift_code).text = swiftCode
        val nazad = findViewById<ImageView>(R.id.image_nazad)

        nazad.setOnClickListener {
            val intent = Intent(this, orgItem::class.java)
            startActivity(intent)
        }
    }

}
