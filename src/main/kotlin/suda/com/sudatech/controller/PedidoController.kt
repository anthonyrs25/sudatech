package suda.com.sudatech.controller

import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import suda.com.sudatech.dto.CodigoVerificacionRequest
import suda.com.sudatech.dto.PedidoRequest
import suda.com.sudatech.model.Pedido
import suda.com.sudatech.service.PedidoService

@RestController
@RequestMapping("/api/pedidos")
class PedidoController(private val pedidoService: PedidoService) {

    @GetMapping
    fun listar(): List<Pedido> = pedidoService.listar()

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // 201 en vez de 200
    fun crear(@Valid @RequestBody request: PedidoRequest): Pedido =
        pedidoService.crear(request)

    @PatchMapping("/{id}/enviar")
    fun enviar(@PathVariable id: Long): Pedido =
        pedidoService.marcarEnviado(id)

    @PatchMapping("/{id}/recibir")
    fun recibir(@PathVariable id: Long, @Valid @RequestBody request: CodigoVerificacionRequest): Pedido =
        pedidoService.marcarRecibido(id, request.codigoVerificacion)
}