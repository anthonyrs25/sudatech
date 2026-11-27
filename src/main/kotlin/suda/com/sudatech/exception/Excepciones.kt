package suda.com.sudatech.exception

// Algo que se busca y no existe -> 404
class RecursoNoEncontradoException(mensaje: String) : RuntimeException(mensaje)

// Se rompe una regla del negocio -> 400
class ReglaNegocioException(mensaje: String) : RuntimeException(mensaje)