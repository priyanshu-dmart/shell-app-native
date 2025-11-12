package com.example.shellapp.MVVM.model

data class PrecheckResponse(
    val response: PrecheckInnerResponse?,
    val responseStatus: String?
)

data class PrecheckInnerResponse(
    val hasEmail: String?,
    val message: String?
)