package com.example.elephantpathlk


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView


class DeathsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_deaths)

        val btnSettings = findViewById<ImageView>(R.id.btnSettings)
        val btnReportDeath = findViewById<Button>(R.id.btnReportDeath)
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        btnSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        btnReportDeath.setOnClickListener {
            Toast.makeText(this, "Report Death Form", Toast.LENGTH_SHORT).show()
            // TODO: Implement report death form
        }

        bottomNavigation.selectedItemId = R.id.nav_deaths
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    true
                }
                R.id.nav_deaths -> {
                    // Already on deaths
                    true
                }
                R.id.nav_map -> {
                    startActivity(Intent(this, LiveMapActivity::class.java))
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