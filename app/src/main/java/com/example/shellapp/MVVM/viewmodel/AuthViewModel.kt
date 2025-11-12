package com.example.shellapp.MVVM.viewmodel

import androidx.lifecycle.ViewModel
import com.example.shellapp.MVVM.repository.AuthRepository

class AuthViewModel(private val repository: AuthRepository) : ViewModel() {

    // 🔹 Precheck (with username)
    fun preCheck(username: String) = repository.preCheck(username)

    // 🔹 Authenticate (with username & password)
    fun authenticate(username: String, password: String) =
        repository.authenticateUser(username, password)
}
