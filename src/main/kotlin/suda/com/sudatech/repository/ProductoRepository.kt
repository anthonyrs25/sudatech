package suda.com.sudatech.repository

import org.springframework.data.jpa.repository.JpaRepository
import suda.com.sudatech.model.Producto

interface ProductoRepository : JpaRepository<Producto, Long> {
    // Devuelve null si no existe
    fun findByNombreIgnoreCase(nombre: String): Producto?
}