package com.eato.foodcomparator.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eato.foodcomparator.data.model.User
import com.eato.foodcomparator.data.model.UserSession
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    private val _userSession = mutableStateOf(UserSession())
    val userSession: State<UserSession> = _userSession

    // In-memory storage for registered users (in real app, use database)
    private val registeredUsers = mutableMapOf<String, User>()

    init {
        // Check if user is already logged in (in real app, check local storage)
        checkExistingSession()
    }

    private fun checkExistingSession() {
        // In a real app, this would check SharedPreferences or secure storage
        // For demo purposes, we'll start with logged out state
        _userSession.value = UserSession(isLoggedIn = false)
    }

    fun login(mobileNumber: String): Boolean {
        return if (registeredUsers.containsKey(mobileNumber)) {
            // User exists, allow login
            val user = registeredUsers[mobileNumber]!!
            _userSession.value = UserSession(
                isLoggedIn = true,
                currentUser = user,
                token = "token_${mobileNumber}_${System.currentTimeMillis()}"
            )
            true
        } else {
            // User not registered
            false
        }
    }

    fun signUp(user: User) {
        viewModelScope.launch {
            // Simulate API call
            delay(1500)
            
            // Register user
            val userWithId = user.copy(
                id = "user_${user.mobileNumber}"
            )
            
            // Add to registered users
            registeredUsers[user.mobileNumber] = userWithId
            
            // Create user session
            _userSession.value = UserSession(
                isLoggedIn = true,
                currentUser = userWithId,
                token = "token_${user.mobileNumber}_${System.currentTimeMillis()}"
            )
        }
    }

    fun logout() {
        viewModelScope.launch {
            // Simulate API call
            delay(500)
            
            _userSession.value = UserSession(isLoggedIn = false)
        }
    }

    fun updateUserProfile(updatedUser: User) {
        val currentUser = _userSession.value.currentUser
        if (currentUser != null) {
            _userSession.value = _userSession.value.copy(
                currentUser = currentUser.copy(
                    name = updatedUser.name,
                    location = updatedUser.location,
                    email = updatedUser.email
                )
            )
        }
    }
}
