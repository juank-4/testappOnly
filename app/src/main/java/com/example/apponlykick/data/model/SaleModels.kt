package com.example.apponlykick.data.model

import com.google.gson.annotations.SerializedName

// --- SOLICITUD DE VENTA (LO QUE ENVÍAS) ---

data class SaleRequest(
    @SerializedName("usuario") val usuario: UserId,
    @SerializedName("totalVenta") val totalVenta: Double,
    @SerializedName("productosVenta") val productosVenta: List<SaleProductRequest>,

    // IDs por defecto para simplificar la Beta (Asegúrate de que existan en tu BD con ID 1)
    @SerializedName("direccion") val direccion: DireccionId = DireccionId(1),
    @SerializedName("metodoPago") val metodoPago: MetodoPagoId = MetodoPagoId(1),
    @SerializedName("metodoEnvio") val metodoEnvio: MetodoEnvioId = MetodoEnvioId(1),
    @SerializedName("estadoVenta") val estadoVenta: EstadoVentaId = EstadoVentaId(1)
)

data class SaleProductRequest(
    @SerializedName("cantidad") val cantidad: Int,
    @SerializedName("precioUnitario") val precioUnitario: Double,

    // CORREGIDO: Ahora usamos objetos Wrapper en lugar de Int directo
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

data class SaleResponse(
    @SerializedName("idVenta") val idVenta: Int,
    @SerializedName("fechaVenta") val fechaVenta: String?,
    @SerializedName("totalVenta") val totalVenta: Double,
    @SerializedName("estadoVenta") val estadoVenta: EstadoVentaResponse?,
    @SerializedName("productosVenta") val productosVenta: List<SaleProductResponse>?
)

data class SaleProductResponse(
    @SerializedName("id_productos_venta") val id: Int,
    @SerializedName("cantidad") val cantidad: Int,
    @SerializedName("precioUnitario") val precioUnitario: Double,
    @SerializedName("producto") val producto: Product,
    @SerializedName("talla") val talla: TallaResponse?,
    @SerializedName("color") val color: ColorResponse?
)

data class EstadoVentaResponse(@SerializedName("nombre_estado") val nombre: String)
data class TallaResponse(@SerializedName("valor_talla") val nombre: String)
data class ColorResponse(@SerializedName("nombre_color") val nombre: String)