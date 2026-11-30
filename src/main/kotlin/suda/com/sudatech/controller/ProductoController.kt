package suda.com.sudatech.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import suda.com.sudatech.model.Producto
import suda.com.sudatech.service.ProductoService

@RestController
@RequestMapping("/api/productos")
class ProductoController(private val productoService: ProductoService) {

    @GetMapping
    fun listar(): List<Producto> = productoService.listar()
}