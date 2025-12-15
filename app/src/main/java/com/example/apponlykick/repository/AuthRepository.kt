package com.example.apponlykick.repository

import com.example.apponlykick.data.model.UserDto
import com.example.apponlykick.data.remote.ApiService
import com.example.apponlykick.ui.viewmodel.User

// 1. El repositorio ahora depende de ApiService y SettingsRepository
class AuthRepository(private val api: ApiService, private val settingsRepository: SettingsRepository) {

    suspend fun registerUser(name: String, email: String, pass: String): User? {
        return try {
            val request = UserDto(name = name, email = email, pass = pass)
            val response = api.register(request)
            if (response.isSuccessful && response.body() != null) {
                val backendUser = response.body()!!
                User(
                    id = backendUser.id?.toString() ?: "0",
                    email = backendUser.email,
                    name = backendUser.name ?: name
                )
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    suspend fun loginUser(email: String, pass: String): User? {
        return try {
            val request = UserDto(name = "", email = email, pass = pass)
            val response = api.login(request)

            if (response.isSuccessful && response.body() != null) {
                val loginResponse = response.body()!!

                // 2. Guardar el token de forma segura
                settingsRepository.saveAuthToken(loginResponse.token)

                val backendUser = loginResponse.user
                User(
                    id = backendUser.id?.toString() ?: "0",
                    email = backendUser.email,
                    name = backendUser.name ?: "Usuario"
                )
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    // 3. Nueva función para limpiar el token al cerrar sesión
    suspend fun logout() {
        settingsRepository.clearAuthToken()
    }
}
