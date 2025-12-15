package com.example.apponlykick.repository

import com.example.apponlykick.data.model.*
import com.example.apponlykick.data.remote.ApiService
import com.example.apponlykick.ui.screens.CartItemState
import com.example.apponlykick.ui.viewmodel.User

class SaleRepository(private val api: ApiService) {

    suspend fun createSale(user: User, cartItems: List<CartItemState>, total: Double): SaleResponse? {
        return try {
            val saleProducts = cartItems.map { item ->
                SaleProductRequest(
                    cantidad = item.quantity,
                    precioUnitario = item.product.price,
                    producto = ProductId(item.product.id),
                    talla = TallaId(1),
                    color = ColorId(1)
                )
            }

            val request = SaleRequest(
                usuario = UserId(user.id.toInt()),
                totalVenta = total,
                productosVenta = saleProducts
            )

            val response = api.createSale(request)

            if (response.isSuccessful) {
                response.body()
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    suspend fun getSalesHistory(userId: Int): List<SaleResponse> {
        return try {
            val response = api.getSalesHistory(userId)
            if (response.isSuccessful) {
                response.body() ?: emptyList()
            } else {
                emptyList()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}