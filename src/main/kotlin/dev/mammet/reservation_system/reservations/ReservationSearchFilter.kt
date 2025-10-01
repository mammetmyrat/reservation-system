package dev.mammet.reservation_system.reservations

data class ReservationSearchFilter(
    val roomId: Long? = null,
    val userId: Long? = null,
    val pageSize: Int,
    val pageNumber: Int,
)