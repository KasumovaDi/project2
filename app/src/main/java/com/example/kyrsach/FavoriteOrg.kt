package com.example.kyrsach

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class FavoriteOrg: AppCompatActivity()
{
    private lateinit var orgAdapter: orgAdapter
    private lateinit var dbHelper: DbHelper

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favorite)

        dbHelper = DbHelper(this, null)
        val recyclerView: RecyclerView = findViewById(R.id.org_favorite)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val favoriteOrgs = dbHelper.getFavoriteOrganizations()
        if (favoriteOrgs.isNotEmpty()) {
            if (!::orgAdapter.isInitialized) {
                orgAdapter = orgAdapter(favoriteOrgs, this)
                recyclerView.adapter = orgAdapter
            } else {
                orgAdapter.updateData(favoriteOrgs)
            }
        } else {
            Toast.makeText(this, "Нет избранных организаций", Toast.LENGTH_SHORT).show()
        }

    }
}


