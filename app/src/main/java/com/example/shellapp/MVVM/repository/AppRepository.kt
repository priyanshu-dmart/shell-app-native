package com.example.shellapp.MVVM.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.liveData
import com.example.shellapp.MVVM.model.UserApp

class AppRepository(private val authRepository: AuthRepository) {

    fun getUserApps(): LiveData<List<UserApp>> = liveData {
        val jwt = authRepository.getJwt()
        if (jwt != null) {
            try {
                // Example of calling your API
                // val response = apiService.getUserApps("Bearer $jwt")
                // if (response.isSuccessful && response.body() != null) {
                //     emit(response.body()!!)
                // } else {
                //     emit(emptyList()) // or handle error appropriately
                // }

                // For now, emit a placeholder list
                emit(listOf(UserApp("1", "App1", "https://example.com")))

            } catch (e: Exception) {
                // Emit an empty list or handle as needed
                emit(emptyList())
            }
        } else {
            // JWT is missing; emit empty list
            emit(emptyList())
        }
    }
}
