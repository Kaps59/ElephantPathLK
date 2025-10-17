package com.example.elephantpathlk

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Check if user is logged in
        val sharedPref = getSharedPreferences("ElephantPathPrefs", MODE_PRIVATE)
        val isLoggedIn = sharedPref.getBoolean("isLoggedIn", false)
        val isFirstTime = sharedPref.getBoolean("isFirstTime", true)

        when {
            isFirstTime -> {
                startActivity(Intent(this, WelcomeActivity::class.java))
            }
            !isLoggedIn -> {
                startActivity(Intent(this, AuthActivity::class.java))
            }
            else -> {
                startActivity(Intent(this, HomeActivity::class.java))
            }
        }
        finish()
    }
}