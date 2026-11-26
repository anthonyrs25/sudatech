package suda.com.sudatech.model

import jakarta.persistence.Column
import jakarta.persistence.Convert
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

// Entidad mapeada a la tabla "pedidos"
@Entity
@Table(name = "pedidos")
class Pedido(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(name = "nombre_cliente", nullable = false, length = 100)
    var nombreCliente: String = "",

    @Convert(converter = ItemsPedidoConverter::class) // lista <-> texto
    @Column(nullable = false)
    var productos: List<ItemPedido> = emptyList(),

    @Enumerated(EnumType.STRING) // guarda "PENDIENTE", no un número
    @Column(nullable = false, length = 20)
    var estado: EstadoPedido = EstadoPedido.PENDIENTE,

    @Column(name = "codigo_verificacion", length = 6)
    var codigoVerificacion: String? = null, // null hasta que se envía
)