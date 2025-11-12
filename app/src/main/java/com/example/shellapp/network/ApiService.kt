package com.example.shellapp.network

import com.example.shellapp.MVVM.model.AuthRequest
import com.example.shellapp.MVVM.model.AuthResponse
import com.example.shellapp.MVVM.model.PrecheckResponse
import com.example.shellapp.MVVM.model.UserResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface ApiService {

    // 🔹 1. Precheck API
    @POST("iam/login/precheck/v1")
    suspend fun precheck(
        @Header("username") username: String,
        @Header("Content-Type") contentType: String = "application/json"
    ): Response<PrecheckResponse>

    // 🔹 2. Authenticate API (authType in body, password in header)
    @POST("iam/authenticate/v1")
    suspend fun authenticateUser(
        @Header("username") username: String,
        @Header("password") password: String,
        @Body request: AuthRequest
    ): Response<AuthResponse>

    // 🔹 3. Get User Details (for testing token)
    @GET("iam/user/v1")
    suspend fun getUser(@Header("Authorization") token: String): Response<UserResponse>
}
