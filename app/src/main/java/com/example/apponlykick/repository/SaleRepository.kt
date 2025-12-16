package com.example.apponlykick.repository

import android.util.Log
import com.example.apponlykick.data.model.*
import com.example.apponlykick.data.remote.ApiService
import com.example.apponlykick.ui.screens.CartItemState
import com.example.apponlykick.ui.viewmodel.User

class SaleRepository(private val api: ApiService) {

    // Función de crear venta (se mantiene igual)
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
            if (response.isSuccessful) response.body() else null
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    suspend fun getSalesHistory(userEmail: String): List<SaleResponse> {
        return try {
            val response = api.getAllSales()
            if (response.isSuccessful) {
                val allSales = response.body() ?: emptyList()
                // Filtrar las ventas por el email del cliente de forma segura
                return allSales.filter { it.clienteEmail?.equals(userEmail, ignoreCase = true) == true }
            } else {
                Log.e("SaleRepository", "Error del servidor: Código ${response.code()}")
                emptyList()
            }
        } catch (e: Exception) {
            Log.e("SaleRepository", "Excepción crítica al obtener historial de ventas.", e)
            e.printStackTrace()
            emptyList()
        }
    }
}