package com.example.elephantpathlk

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2


class OnboardingActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private var currentPage = 0

    // Define a key for saving the current page state
    private val KEY_CURRENT_PAGE = "currentPage"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Restore the current page from the saved instance state, if available
        currentPage = savedInstanceState?.getInt(KEY_CURRENT_PAGE, 0) ?: 0

        // For simplicity, we'll handle each onboarding screen separately
        when (currentPage) {
            0 -> showOnboardingScreen1()
            1 -> showOnboardingScreen2() // Corrected this line
            2 -> showOnboardingScreen3()
        }
    }

    private fun showOnboardingScreen1() {
        setContentView(R.layout.activity_onboarding_1)
        val btnNext = findViewById<Button>(R.id.btnNext)
        btnNext.setOnClickListener {
            currentPage = 1
            showOnboardingScreen2() // Navigate to the next screen directly
        }
    }

    private fun showOnboardingScreen2() {
        setContentView(R.layout.activity_onboarding_2)
        val btnNext = findViewById<Button>(R.id.btnNext)
        btnNext.setOnClickListener {
            currentPage = 2
            showOnboardingScreen3() // Navigate to the next screen directly
        }
    }

    private fun showOnboardingScreen3() {
        setContentView(R.layout.activity_onboarding_3)
        val btnStart = findViewById<Button>(R.id.btnStart)
        btnStart.setOnClickListener {
            // Mark first time as complete
            val sharedPref = getSharedPreferences("ElephantPathPrefs", MODE_PRIVATE)
            sharedPref.edit().putBoolean("isFirstTime", false).apply()

            // Intent to navigate to Login/Sign Up Activity (AuthActivity)
            val intent = Intent(this, AuthActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        // Save the current page state
        outState.putInt(KEY_CURRENT_PAGE, currentPage)
    }
}