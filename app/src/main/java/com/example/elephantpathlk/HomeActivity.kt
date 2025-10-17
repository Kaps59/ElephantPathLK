package com.example.elephantpathlk

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val btnSettings = findViewById<ImageView>(R.id.btnSettings)
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        // Open SettingsActivity when settings icon is clicked
        btnSettings.setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }

        //  Handle bottom navigation clicks
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    // Already on home
                    true
                }
                R.id.nav_deaths -> {
                    startActivity(Intent(this, DeathsActivity::class.java))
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
