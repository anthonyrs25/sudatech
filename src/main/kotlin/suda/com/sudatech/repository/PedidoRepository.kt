package suda.com.sudatech.repository

import org.springframework.data.jpa.repository.JpaRepository
import suda.com.sudatech.model.EstadoPedido
import suda.com.sudatech.model.Pedido

interface PedidoRepository : JpaRepository<Pedido, Long> {
    // ¿El cliente ya tiene un pedido en ese estado?
    fun existsByNombreClienteIgnoreCaseAndEstado(nombreCliente: String, estado: EstadoPedido): Boolean
}