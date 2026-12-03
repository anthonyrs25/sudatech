package suda.com.sudatech.service

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import suda.com.sudatech.cliente.ClienteRepository
import suda.com.sudatech.dto.PedidoRequest
import suda.com.sudatech.exception.RecursoNoEncontradoException
import suda.com.sudatech.exception.ReglaNegocioException
import suda.com.sudatech.model.EstadoPedido
import suda.com.sudatech.model.ItemPedido
import suda.com.sudatech.model.Pedido
import suda.com.sudatech.repository.PedidoRepository
import suda.com.sudatech.repository.ProductoRepository
import java.security.SecureRandom

@Service
class PedidoService(
    private val pedidoRepository: PedidoRepository,
    private val productoRepository: ProductoRepository,
    private val clienteRepository: ClienteRepository, // viene de la base sudatech_clientes
) {
    private val random = SecureRandom()

    fun listar(): List<Pedido> = pedidoRepository.findAll()

    // Si algo falla, se deshace todo (incluido el stock ya descontado)
    @Transactional
    fun crear(request: PedidoRequest): Pedido {
        // Regla: el cliente debe existir en la base de clientes (no hay FK entre bases)
        val cliente = clienteRepository.findByNombreIgnoreCase(request.nombreCliente.trim())?.nombre
            ?: throw RecursoNoEncontradoException("El cliente '${request.nombreCliente}' no está registrado")

        // Regla: el cliente no puede tener otro pedido PENDIENTE
        if (pedidoRepository.existsByNombreClienteIgnoreCaseAndEstado(cliente, EstadoPedido.PENDIENTE)) {
            throw ReglaNegocioException("El cliente $cliente ya tiene un pedido pendiente")
        }

        val items = mutableListOf<ItemPedido>()
        for (item in request.productos) {
            // Regla: el producto debe existir
            val producto = productoRepository.findByNombreIgnoreCase(item.nombreProducto.trim())
                ?: throw RecursoNoEncontradoException("El producto '${item.nombreProducto}' no existe")

            // Regla: debe haber stock suficiente
            if (producto.stock < item.cantidad) {
                throw ReglaNegocioException(
                    "Stock insuficiente de ${producto.nombre}: hay ${producto.stock}, se pidieron ${item.cantidad}"
                )
            }

            // Regla: al hacer el pedido, el stock baja
            producto.stock -= item.cantidad
            productoRepository.save(producto)

            items.add(ItemPedido(producto.nombre, item.cantidad)) // guarda el nombre oficial
        }

        return pedidoRepository.save(Pedido(nombreCliente = cliente, productos = items))
    }

    @Transactional
    fun marcarEnviado(id: Long): Pedido {
        val pedido = buscarPorId(id)

        // Regla: solo un PENDIENTE puede pasar a ENVIADO
        if (pedido.estado != EstadoPedido.PENDIENTE) {
            throw ReglaNegocioException(
                "Solo un pedido PENDIENTE puede marcarse como ENVIADO (estado actual: ${pedido.estado})"
            )
        }

        pedido.estado = EstadoPedido.ENVIADO
        pedido.codigoVerificacion = "%06d".format(random.nextInt(1_000_000)) // 000000 a 999999
        return pedidoRepository.save(pedido)
    }

    @Transactional
    fun marcarRecibido(id: Long, codigo: String): Pedido {
        val pedido = buscarPorId(id)

        // Regla: antes de RECIBIDO tiene que estar ENVIADO
        if (pedido.estado != EstadoPedido.ENVIADO) {
            throw ReglaNegocioException(
                "El pedido debe estar ENVIADO antes de marcarse como RECIBIDO (estado actual: ${pedido.estado})"
            )
        }

        // Regla: solo con el código correcto
        if (pedido.codigoVerificacion != codigo.trim()) {
            throw ReglaNegocioException("Código de verificación incorrecto")
        }

        pedido.estado = EstadoPedido.RECIBIDO
        return pedidoRepository.save(pedido)
    }

    private fun buscarPorId(id: Long): Pedido =
        pedidoRepository.findById(id).orElseThrow {
            RecursoNoEncontradoException("No existe el pedido con id $id")
        }
}