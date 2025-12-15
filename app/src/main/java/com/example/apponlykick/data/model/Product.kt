package com.example.apponlykick.data.model

import com.google.gson.annotations.SerializedName

data class Product(
    @SerializedName("idProducto")
    val id: Int,

    @SerializedName("nombreProducto")
    val name: String,

    @SerializedName("precioBase")
    val precioDouble: Double? = null,

    @SerializedName("descripcion")
    val description: String = "",

    @SerializedName("marca")
    val marcaObj: MarcaDto? = null,

    @SerializedName("imagenes")
    val imagenesList: List<ImagenDto>? = emptyList()
) {
    val brand: String
        get() = marcaObj?.nombre ?: "Sin Marca"

    val price: Double
        get() = precioDouble ?: 0.0

    val imageUrl: String?
        get() {
            if (!imagenesList.isNullOrEmpty()) {
                return imagenesList[0].url
            }
            return null
        }
}

data class MarcaDto(
    @SerializedName("nombreMarca") val nombre: String
)

data class ImagenDto(
    @SerializedName("urlImagen") val url: String
)