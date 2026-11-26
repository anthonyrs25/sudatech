package suda.com.sudatech.model

// Estados del pedido, en el orden del flujo
enum class EstadoPedido {
    PENDIENTE,
    ENVIADO,   // aquí se genera el código
    RECIBIDO   // exige el código correcto
}