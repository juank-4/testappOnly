package com.example.apponlykick.repository

import com.example.apponlykick.data.model.SaleProductRequest
import com.example.apponlykick.data.model.SaleRequest
import com.example.apponlykick.data.model.SaleResponse
import com.example.apponlykick.data.model.UserId
import com.example.apponlykick.data.remote.ApiService
import com.example.apponlykick.ui.screens.CartItemState
import com.example.apponlykick.ui.viewmodel.User
import java.io.IOException

class SaleRepository(private val api: ApiService) {

    suspend fun createSale(user: User, cartItems: List<CartItemState>, total: Double): SaleResponse {
        val saleProducts = cartItems.map {
            SaleProductRequest(
                cantidad = it.quantity,
                precioUnitario = it.product.price,
                producto = it.product.id
            )
        }

        val saleRequest = SaleRequest(
            usuario = UserId(user.id.toInt()),
            totalVenta = total,
            productosVenta = saleProducts
        )

        val response = api.createSale(saleRequest)

        if (response.isSuccessful) {
            return response.body()!!
        } else {
            val errorBody = response.errorBody()?.string()
            throw IOException(errorBody ?: "Error desconocido al procesar la compra")
        }
    }

    suspend fun getSalesHistory(userId: Int): List<SaleResponse> {
        val response = api.getSalesHistory(userId)
        if (response.isSuccessful) {
            return response.body() ?: emptyList()
        } else {
            val errorBody = response.errorBody()?.string()
            throw IOException(errorBody ?: "Error desconocido al obtener el historial")
        }
    }
}
