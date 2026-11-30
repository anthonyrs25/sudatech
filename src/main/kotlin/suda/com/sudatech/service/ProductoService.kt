package suda.com.sudatech.service

import org.springframework.stereotype.Service
import suda.com.sudatech.model.Producto
import suda.com.sudatech.repository.ProductoRepository

@Service
class ProductoService(private val productoRepository: ProductoRepository) {
    fun listar(): List<Producto> = productoRepository.findAll()
}