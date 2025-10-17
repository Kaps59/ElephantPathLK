package com.example.elephantpathlk

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView


class LiveMapActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_live_map)

        val btnSettings = findViewById<ImageView>(R.id.btnSettings)
        val btnReportSighting = findViewById<Button>(R.id.btnReportSighting)
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        btnSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        btnReportSighting.setOnClickListener {
            Toast.makeText(this, "Report Sighting Form", Toast.LENGTH_SHORT).show()
            // TODO: Implement report sighting form
        }

        bottomNavigation.selectedItemId = R.id.nav_map
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    true
                }
                R.id.nav_deaths -> {
                    startActivity(Intent(this, DeathsActivity::class.java))
                    true
                }
                R.id.nav_map -> {
                    // Already on map
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}