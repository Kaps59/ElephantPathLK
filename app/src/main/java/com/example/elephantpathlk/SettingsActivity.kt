package com.example.elephantpathlk

import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Switch
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val switchAlerts = findViewById<Switch>(R.id.switchAlerts)
        val switchUpdates = findViewById<Switch>(R.id.switchUpdates)
        val layoutProfileVisibility = findViewById<LinearLayout>(R.id.layoutProfileVisibility)
        val layoutDataManagement = findViewById<LinearLayout>(R.id.layoutDataManagement)
        val layoutAbout = findViewById<LinearLayout>(R.id.layoutAbout)
        val layoutTerms = findViewById<LinearLayout>(R.id.layoutTerms)
        val layoutPrivacyPolicy = findViewById<LinearLayout>(R.id.layoutPrivacyPolicy)

        // ✅ Handle back button click in header
        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        switchAlerts.setOnCheckedChangeListener { _, isChecked ->
            val status = if (isChecked) "enabled" else "disabled"
            Toast.makeText(this, "Alerts $status", Toast.LENGTH_SHORT).show()
        }

        switchUpdates.setOnCheckedChangeListener { _, isChecked ->
            val status = if (isChecked) "enabled" else "disabled"
            Toast.makeText(this, "App updates $status", Toast.LENGTH_SHORT).show()
        }

        layoutProfileVisibility.setOnClickListener {
            Toast.makeText(this, "Profile Visibility Settings", Toast.LENGTH_SHORT).show()
        }

        layoutDataManagement.setOnClickListener {
            Toast.makeText(this, "Data Management", Toast.LENGTH_SHORT).show()
        }

        layoutAbout.setOnClickListener {
            Toast.makeText(this, "About Elephant Path LK", Toast.LENGTH_SHORT).show()
        }

        layoutTerms.setOnClickListener {
            Toast.makeText(this, "Terms of Service", Toast.LENGTH_SHORT).show()
        }

        layoutPrivacyPolicy.setOnClickListener {
            Toast.makeText(this, "Privacy Policy", Toast.LENGTH_SHORT).show()
        }
    }

    // ✅ Handle system back key as well
    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}
