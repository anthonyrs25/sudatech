package suda.com.sudatech.cliente

import org.springframework.data.jpa.repository.JpaRepository

interface ClienteRepository : JpaRepository<Cliente, Long> {
    fun findByNombreIgnoreCase(nombre: String): Cliente?
}