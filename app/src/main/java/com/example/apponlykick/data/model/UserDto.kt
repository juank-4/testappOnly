package com.example.apponlykick.data.model

import com.google.gson.annotations.SerializedName

data class UserDto(
    @SerializedName("nombreUsuario")
    val name: String,

    @SerializedName("email")
    val email: String,

    @SerializedName("passwordHash")
    val pass: String,

    // ¡CORREGIDO! Anotación añadida para leer el ID correctamente
    @SerializedName("idUsuario")
    val id: Int? = null
)
