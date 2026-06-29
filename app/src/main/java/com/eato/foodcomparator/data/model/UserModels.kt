package com.eato.foodcomparator.data.model

data class User(
    val name: String = "",
    val mobileNumber: String = "",
    val location: String = "",
    val email: String = "",
    val id: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

data class UserSession(
    val isLoggedIn: Boolean = false,
    val currentUser: User? = null,
    val token: String? = null
)
