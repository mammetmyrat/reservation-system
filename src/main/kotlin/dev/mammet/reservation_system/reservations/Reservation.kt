package dev.mammet.reservation_system.reservations

import jakarta.validation.constraints.Future
import jakarta.validation.constraints.FutureOrPresent
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Null
import java.time.LocalDate

data class  Reservation(
    @field:Null
    val id: Long? = null,
    @field:NotNull
    var userId: Long,
    @field:NotNull
    var roomId: Long,
    @field:FutureOrPresent
    @field:NotNull
    var startDate: LocalDate,
    @field:FutureOrPresent
    @field:NotNull
    var endDate: LocalDate,
    var status: ReservationStatus? = null,
)