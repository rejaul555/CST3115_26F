package com.example.techfix.repository

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import java.security.MessageDigest

/** Local prototype authentication only. Production apps must validate credentials on a server. */
class AuthRepository(context: Context) {
    private val prefs = EncryptedSharedPreferences.create(
        context,
        "techfix_secure_auth",
        MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(),
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    fun register(name: String, email: String, password: String): Boolean {
        val normalized = email.trim().lowercase()
        if (name.isBlank() || normalized.isBlank() || password.length < 8 || prefs.contains("user_$normalized")) return false
        prefs.edit().putString("user_$normalized", hash(password)).putString("name_$normalized", name.trim()).apply()
        return true
    }

    fun login(email: String, password: String): Boolean {
        val normalized = email.trim().lowercase()
        val valid = prefs.getString("user_$normalized", null) == hash(password) && password.isNotBlank()
        if (valid) prefs.edit().putBoolean("logged_in", true).putString("active_email", normalized).apply()
        return valid
    }

    fun isLoggedIn() = prefs.getBoolean("logged_in", false)
    fun logout() { prefs.edit().putBoolean("logged_in", false).remove("active_email").apply() }
    private fun hash(value: String): String = MessageDigest.getInstance("SHA-256").digest(value.toByteArray()).joinToString("") { "%02x".format(it) }
}
