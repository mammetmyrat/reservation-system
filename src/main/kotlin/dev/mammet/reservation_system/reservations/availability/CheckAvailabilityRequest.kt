package dev.mammet.reservation_system.reservations.availability

import java.time.LocalDate

data class CheckAvailabilityRequest(
    val roomId: Long,
    val startDate: LocalDate,
    val endDate: LocalDate,
)
