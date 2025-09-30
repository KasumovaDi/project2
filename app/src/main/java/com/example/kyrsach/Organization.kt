package com.example.kyrsach

class Organization(
    val id: Int, val title: String, val description: String, val image: String, val website: String, val category: String, var favorite: Boolean = false,
    val accountNumber: String, val bankName: String, val swiftCode: String)
