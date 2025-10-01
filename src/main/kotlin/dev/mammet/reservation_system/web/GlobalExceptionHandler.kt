package dev.mammet.reservation_system.web

import jakarta.persistence.EntityNotFoundException
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler
import java.time.LocalDateTime

@ControllerAdvice
class GlobalExceptionHandler {

    private val logger = LoggerFactory.getLogger(GlobalExceptionHandler::class.java)

    @ExceptionHandler(Exception::class)
    fun handleGenericException(e: Exception): ResponseEntity<ErrorResponseDTO> {
        logger.error("Handling exception", e)
        val errorResponseDTO = ErrorResponseDTO(
            error = e.message.toString(),
            message = "Internal Server Error",
            errorTime = LocalDateTime.now()
        )
        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(errorResponseDTO)
    }

    @ExceptionHandler(EntityNotFoundException::class)
    fun handleNotFoundException(e: EntityNotFoundException): ResponseEntity<ErrorResponseDTO> {
        logger.error("Handling handleNotFoundException", e)
        val errorResponseDTO = ErrorResponseDTO(
            error = e.message.toString(),
            message = "Entity not found",
            errorTime = LocalDateTime.now()
        )
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(errorResponseDTO)
    }

    @ExceptionHandler(
        exception = [
            IllegalArgumentException::class,
            IllegalStateException::class,
            MethodArgumentNotValidException::class,
        ]
    )
    fun handleBadResuest(e: Exception): ResponseEntity<ErrorResponseDTO> {
        logger.error("Handling handleBadResuest", e)
        val errorResponseDTO = ErrorResponseDTO(
            error = e.message.toString(),
            message = "Bad Resuest",
            errorTime = LocalDateTime.now()
        )
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(errorResponseDTO)
    }
}