package com.example.apponlykick.data.model

import com.google.gson.annotations.SerializedName

// --- SOLICITUD DE VENTA (LO QUE ENVÍAS AL COMPRAR) ---
// (Esta parte NO cambia, la necesitamos para crear ventas)

data class SaleRequest(
    @SerializedName("usuario") val usuario: UserId,
    @SerializedName("totalVenta") val totalVenta: Double,
    @SerializedName("productosVenta") val productosVenta: List<SaleProductRequest>,

    // IDs por defecto (Asegúrate de que existan en tu BD con ID 1)
    @SerializedName("direccion") val direccion: DireccionId = DireccionId(1),
    @SerializedName("metodoPago") val metodoPago: MetodoPagoId = MetodoPagoId(1),
    @SerializedName("metodoEnvio") val metodoEnvio: MetodoEnvioId = MetodoEnvioId(1),
    @SerializedName("estadoVenta") val estadoVenta: EstadoVentaId = EstadoVentaId(1)
)

data class SaleProductRequest(
    @SerializedName("cantidad") val cantidad: Int,
    @SerializedName("precioUnitario") val precioUnitario: Double,
    @SerializedName("producto") val producto: ProductId,
    @SerializedName("talla") val talla: TallaId = TallaId(1),
    @SerializedName("color") val color: ColorId = ColorId(1)
)

data class UserId(@SerializedName("idUsuario") val id: Int)
data class ProductId(@SerializedName("idProducto") val id: Int)
data class DireccionId(@SerializedName("idDireccion") val id: Int)
data class MetodoPagoId(@SerializedName("idMetodoPago") val id: Int)
data class MetodoEnvioId(@SerializedName("idMetodoEnvio") val id: Int)
data class EstadoVentaId(@SerializedName("idEstado") val id: Int)
data class TallaId(@SerializedName("idTalla") val id: Int)
data class ColorId(@SerializedName("idColor") val id: Int)


// --- RESPUESTA DE VENTA (HISTORIAL) ---
// (ESTA ES LA PARTE NUEVA QUE COINCIDE CON TU BACKEND)

data class SaleResponse(
    @SerializedName("idVenta") val idVenta: Int,
    @SerializedName("clienteEmail") val clienteEmail: String?,
    @SerializedName("fecha") val fecha: String?,       // Coincide con CompraDTO.fecha
    @SerializedName("total") val total: Double,        // Coincide con CompraDTO.total
    @SerializedName("estado") val estado: String?,     // Coincide con CompraDTO.estado (String directo)
    @SerializedName("items") val items: List<SaleItemResponse>? // Coincide con CompraDTO.items
)

data class SaleItemResponse(
    @SerializedName("nombreProducto") val nombreProducto: String,
    @SerializedName("marca") val marca: String?,
    @SerializedName("talla") val talla: String?,       // String directo (ej: "40")
    @SerializedName("color") val color: String?,       // String directo (ej: "Negro")
    @SerializedName("cantidad") val cantidad: Int,
    @SerializedName("precioUnitario") val precioUnitario: Double,
    @SerializedName("subtotal") val subtotal: Double,
    @SerializedName("urlImagen") val urlImagen: String?
)