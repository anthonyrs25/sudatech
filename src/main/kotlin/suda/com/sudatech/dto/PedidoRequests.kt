package suda.com.sudatech.dto

import jakarta.validation.Valid
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotEmpty
import suda.com.sudatech.model.ItemPedido

// Body de POST /api/pedidos
data class PedidoRequest(
    @field:NotBlank(message = "El nombre del cliente es obligatorio")
    val nombreCliente: String = "",

    @field:NotEmpty(message = "El pedido debe tener al menos un producto")
    @field:Valid // valida cada ItemPedido de la lista
    val productos: List<ItemPedido> = emptyList(),
)

// Body de PATCH /api/pedidos/{id}/recibir
data class CodigoVerificacionRequest(
    @field:NotBlank(message = "El código de verificación es obligatorio")
    val codigoVerificacion: String = "",
)