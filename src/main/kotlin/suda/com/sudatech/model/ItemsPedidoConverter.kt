package suda.com.sudatech.model

import jakarta.persistence.AttributeConverter
import jakarta.persistence.Converter

// Traduce List<ItemPedido> <-> texto de la columna pedidos.productos
@Converter
class ItemsPedidoConverter : AttributeConverter<List<ItemPedido>, String> {

    // Al guardar: lista -> "iPhone 18 Pro:2;iPhone 18 Pro Max:1"
    override fun convertToDatabaseColumn(items: List<ItemPedido>?): String =
        items.orEmpty().joinToString(";") { "${it.nombreProducto}:${it.cantidad}" }

    // Al leer: texto -> lista
    override fun convertToEntityAttribute(texto: String?): List<ItemPedido> =
        if (texto.isNullOrBlank()) emptyList()
        else texto.split(";").map { parte ->
            val (nombre, cantidad) = parte.split(":")
            ItemPedido(nombre, cantidad.toInt())
        }
}