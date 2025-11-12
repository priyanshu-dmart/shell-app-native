package com.example.shellapp.MVVM.model


data class UserResponse(
    val userID: String,
    val firstName: String,
    val mobile: String,
    val siteId: String,
    val email: String,
    val empID: String,
    val userAttributes: List<UserAttribute>?
)

data class UserAttribute(
    val attributeID: String,
    val name: String,
    val attributeValue: Any?,
    val multiValued: Boolean
)
