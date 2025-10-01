package dev.mammet.reservation_system.web

import java.time.LocalDateTime

data class ErrorResponseDTO(
    val error: String,
    val message: String,
    val errorTime: LocalDateTime
)
