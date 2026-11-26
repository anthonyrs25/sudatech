package suda.com.sudatech.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

// Entidad mapeada a la tabla "productos"
@Entity
@Table(name = "productos")
class Producto(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // lo genera PostgreSQL (BIGSERIAL)
    var id: Long? = null,

    @Column(nullable = false, unique = true, length = 100)
    var nombre: String = "",

    var descripcion: String? = null,

    @Column(nullable = false)
    var stock: Int = 0, // var: el service lo descuenta
)