package suda.com.sudatech.cliente

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

// Entidad de la base sudatech_clientes
@Entity
@Table(name = "clientes")
class Cliente(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false, unique = true, length = 100)
    var nombre: String = "",

    @Column(length = 15)
    var telefono: String? = null,
)