package com.example.bimbingankonseling

data class LoginResponse(
    val success: Boolean,
    val message: String,
    val data: LoginUserData? = null
)

data class LoginUserData(
    val id: Int? = null,
    val name: String? = null,
    val role: String? = null
)
