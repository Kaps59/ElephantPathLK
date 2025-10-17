package com.example.elephantpathlk

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class AuthActivity : AppCompatActivity() {

    private var isLoginMode = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (isLoginMode) {
            showLoginScreen()
        } else {
            showSignUpScreen()
        }
    }

    private fun showLoginScreen() {
        setContentView(R.layout.activity_login)

        val tabLogin = findViewById<TextView>(R.id.tabLogin)
        val tabSignUp = findViewById<TextView>(R.id.tabSignUp)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val forgottenPassword = findViewById<TextView>(R.id.forgottenPassword)

        tabSignUp.setOnClickListener {
            isLoginMode = false
            recreate()
        }

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                // Save login status
                val sharedPref = getSharedPreferences("ElephantPathPrefs", MODE_PRIVATE)
                sharedPref.edit().putBoolean("isLoggedIn", true).apply()

                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        forgottenPassword.setOnClickListener {
            Toast.makeText(this, "Password reset functionality", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showSignUpScreen() {
        setContentView(R.layout.activity_signup)

        val tabLogin = findViewById<TextView>(R.id.tabLogin)
        val tabSignUp = findViewById<TextView>(R.id.tabSignUp)
        val etName = findViewById<EditText>(R.id.etName)
        val etAddress = findViewById<EditText>(R.id.etAddress)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnSignUp = findViewById<Button>(R.id.btnSignUp)

        tabLogin.setOnClickListener {
            isLoginMode = true
            recreate()
        }

        btnSignUp.setOnClickListener {
            val name = etName.text.toString()
            val address = etAddress.text.toString()
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()

            if (name.isNotEmpty() && address.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
                // Save login status
                val sharedPref = getSharedPreferences("ElephantPathPrefs", MODE_PRIVATE)
                sharedPref.edit().putBoolean("isLoggedIn", true).apply()

                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }
}