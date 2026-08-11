package com.example.project4.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.project4.databinding.ActivityLoginBinding
import com.example.project4.utils.SharedPreferencesHelper

/**
 * LoginActivity handles student authentication and session persistence.
 * Demonstrates: Field validation, SharedPreferences, Toast, and Explicit Intent.
 */
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var prefsHelper: SharedPreferencesHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Demonstrating Activity Context: 'this'
        prefsHelper = SharedPreferencesHelper(this)

        // CHECK AUTO-LOGIN REQUIREMENT (#1):
        // If user is already logged in and checked Remember Me, skip login screen
        if (prefsHelper.isLoggedIn() && prefsHelper.isRememberMeEnabled()) {
            navigateToMainScreen(prefsHelper.getUserName())
            return
        }

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            validateAndLogin()
        }
    }

    private fun validateAndLogin() {
        val name = binding.etName.text?.toString()?.trim() ?: ""
        val email = binding.etEmail.text?.toString()?.trim() ?: ""
        val password = binding.etPassword.text?.toString()?.trim() ?: ""
        val rememberMe = binding.cbRememberMe.isChecked

        // Field Validation
        if (name.isEmpty()) {
            binding.tilName.error = "Please enter your full name"
            return
        } else {
            binding.tilName.error = null
        }

        if (email.isEmpty() || !email.contains("@")) {
            binding.tilEmail.error = "Please enter a valid email address"
            return
        } else {
            binding.tilEmail.error = null
        }

        if (password.length < 4) {
            binding.tilPassword.error = "Password must be at least 4 characters"
            return
        } else {
            binding.tilPassword.error = null
        }

        // SAVE SESSION IN SHARED PREFERENCES (#24)
        prefsHelper.saveLoginSession(name, email, rememberMe)

        // TOAST NOTIFICATION (#15)
        Toast.makeText(this, "Login Successful! Welcome, $name 👋", Toast.LENGTH_SHORT).show()

        // EXPLICIT INTENT (#16)
        navigateToMainScreen(name)
    }

    private fun navigateToMainScreen(userName: String) {
        val intent = Intent(this, MainActivity::class.java).apply {
            putExtra("EXTRA_USER_NAME", userName)
        }
        startActivity(intent)
        finish() // Close LoginActivity so pressing back won't return to login screen
    }
}
