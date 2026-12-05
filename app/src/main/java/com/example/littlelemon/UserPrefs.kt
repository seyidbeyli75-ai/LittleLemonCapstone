package com.example.littlelemon

import android.content.Context

class UserPrefs(context: Context) {
    private val prefs = context.getSharedPreferences("little_lemon_prefs", Context.MODE_PRIVATE)

    fun saveUser(firstName: String, lastName: String, email: String) {
        prefs.edit()
            .putString("first_name", firstName.trim())
            .putString("last_name", lastName.trim())
            .putString("email", email.trim())
            .putBoolean("is_logged_in", true)
            .apply()
    }

    fun getFirstName(): String = prefs.getString("first_name", "") ?: ""
    fun getLastName(): String = prefs.getString("last_name", "") ?: ""
    fun getEmail(): String = prefs.getString("email", "") ?: ""
    fun isLoggedIn(): Boolean = prefs.getBoolean("is_logged_in", false)

    fun clearUser() {
        prefs.edit().clear().apply()
    }
}