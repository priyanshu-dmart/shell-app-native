package com.example.shellapp.MVVM.view

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.example.shellapp.MVVM.repository.AuthRepository
import com.example.shellapp.MVVM.viewmodel.AuthViewModel
import com.example.shellapp.MVVM.viewmodel.AuthViewModelFactory

class LoginActivity : AppCompatActivity() {

    private lateinit var usernameEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var loginButton: Button
    private lateinit var statusText: TextView

    private val viewModel: AuthViewModel by viewModels {
        AuthViewModelFactory(
            AuthRepository(getSharedPreferences("app_prefs", Context.MODE_PRIVATE))
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(50, 50, 50, 50)
        }

        statusText = TextView(this).apply {
            text = "Enter your username to begin."
            textSize = 16f
            gravity = Gravity.CENTER
        }

        usernameEditText = EditText(this).apply {
            hint = "Username"
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { topMargin = 40 }
        }

        passwordEditText = EditText(this).apply {
            hint = "Password"
            inputType = android.text.InputType.TYPE_CLASS_TEXT or
                    android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { topMargin = 20 }
        }

        loginButton = Button(this).apply {
            text = "Login"
            isEnabled = false
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { topMargin = 40 }
        }

        layout.addView(statusText)
        layout.addView(usernameEditText)
        layout.addView(passwordEditText)
        layout.addView(loginButton)
        setContentView(layout)

        // 🔹 Step 1: Precheck when username loses focus
        usernameEditText.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus && usernameEditText.text.isNotEmpty()) {
                val username = usernameEditText.text.toString().trim()
                statusText.text = "Checking user access..."
                loginButton.isEnabled = false

                viewModel.preCheck(username).observe(this, Observer { result ->
                    result.onSuccess { response ->
                        if (response.responseStatus == "OK") {
                            val msg = response.response?.message ?: "Precheck successful"
                            statusText.text = msg
                            loginButton.isEnabled = true
                        } else {
                            val msg = response.response?.message ?: "Access not allowed."
                            statusText.text = msg
                            loginButton.isEnabled = false
                        }
                    }
                    result.onFailure { e ->
                        statusText.text = "Precheck failed: ${e.localizedMessage}"
                        loginButton.isEnabled = false
                    }
                })
            }
        }

        // 🔹 Step 2: Authenticate handler
        loginButton.setOnClickListener {
            val username = usernameEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()

            if (username.isBlank() || password.isBlank()) {
                Toast.makeText(this, "Please enter both username and password", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            statusText.text = "Authenticating..."
            loginButton.isEnabled = false

            viewModel.authenticate(username, password).observe(this, Observer { result ->
                result.onSuccess { authResponse ->
                    val token = authResponse.accessToken
                    Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show()
                    statusText.text = "Welcome! Token: $token"

                    startActivity(Intent(this, AppListActivity::class.java))
                    finish()
                }
                result.onFailure { e ->
                    Toast.makeText(this, "Login failed: ${e.localizedMessage}", Toast.LENGTH_SHORT)
                        .show()
                    statusText.text = "Login failed. Try again."
                    loginButton.isEnabled = true
                }
            })
        }
    }
}
