package dev.mammet.reservation_system.reservations.availability

data class CheckAvailabilityResponse(
    val message: String,
    val availabilityStatus: AvailabilityStatus,
)