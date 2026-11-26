package suda.com.sudatech.model

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Positive

// Renglón del pedido. No es tabla: se guarda dentro de pedidos.productos
data class ItemPedido(
    @field:NotBlank(message = "El nombre del producto es obligatorio") // @field: para que el validador lo lea
    val nombreProducto: String = "",

    @field:Positive(message = "La cantidad debe ser mayor a 0")
    val cantidad: Int = 0,
)