package suda.com.sudatech.exception

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

// Atrapa las excepciones de cualquier controller y las convierte en JSON
@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(RecursoNoEncontradoException::class)
    fun noEncontrado(ex: RecursoNoEncontradoException): ResponseEntity<Map<String, String?>> =
        ResponseEntity.status(HttpStatus.NOT_FOUND).body(mapOf("error" to ex.message))

    @ExceptionHandler(ReglaNegocioException::class)
    fun reglaNegocio(ex: ReglaNegocioException): ResponseEntity<Map<String, String?>> =
        ResponseEntity.status(HttpStatus.BAD_REQUEST).body(mapOf("error" to ex.message))

    // Errores de @NotBlank, @Positive, etc. -> { "campo": "mensaje" }
    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun validacion(ex: MethodArgumentNotValidException): ResponseEntity<Map<String, String?>> =
        ResponseEntity.badRequest().body(
            ex.bindingResult.fieldErrors.associate { it.field to it.defaultMessage }
        )
}