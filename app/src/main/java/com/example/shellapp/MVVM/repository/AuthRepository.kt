package com.example.shellapp.MVVM.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.liveData
import com.example.shellapp.MVVM.model.AuthResponse
import com.example.shellapp.MVVM.model.PrecheckResponse
import com.example.shellapp.MVVM.model.LoginRequest
import com.example.shellapp.network.ApiService
import com.example.shellapp.network.RetrofitClient
import retrofit2.HttpException

class AuthRepository(private val prefs: android.content.SharedPreferences) {

    private val api: ApiService = RetrofitClient.api
    fun getJwt(): String? {
        return prefs.getString("accessToken", null)
    }
    // 🔹 Step 1: Precheck call
    fun preCheck(username: String): LiveData<Result<PrecheckResponse>> = liveData {
        try {
            val response = api.precheck(username = username)
            if (response.isSuccessful && response.body() != null) {
                emit(Result.success(response.body()!!))
            } else {
                emit(Result.failure(Exception("Precheck failed with ${response.code()}")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    // 🔹 Step 2: Authenticate call
    fun authenticateUser(username: String, password: String): LiveData<Result<AuthResponse>> =
        liveData {
            try {
                // Create body payload
                val request = com.example.shellapp.MVVM.model.AuthRequest(authType = "PASSWORDBASED")

                // ✅ Pass all required parameters
                val response = api.authenticateUser(
                    username = username,
                    password = password,
                    request = request
                )

                if (response.isSuccessful && response.body() != null) {
                    val authResponse = response.body()!!
                    // Save token
                    prefs.edit().putString("accessToken", authResponse.accessToken).apply()
                    emit(Result.success(authResponse))
                } else {
                    emit(Result.failure(HttpException(response)))
                }
            } catch (e: Exception) {
                emit(Result.failure(e))
            }
        }

}
