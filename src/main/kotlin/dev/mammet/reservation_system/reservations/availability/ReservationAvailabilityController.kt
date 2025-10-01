package dev.mammet.reservation_system.reservations.availability

import dev.mammet.reservation_system.reservations.ReservationController
import jakarta.validation.Valid
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/reservation/availability")
class ReservationAvailabilityController(
    private val service: ReservationAvailabilityService
) {
    private val logger = LoggerFactory.getLogger(ReservationAvailabilityController::class.java)


    @PostMapping("/check")
    fun checkAvailability(
        @Valid request: CheckAvailabilityRequest,
    ): ResponseEntity<CheckAvailabilityResponse> {
        logger.info("Called checkAvailability: request=$request")
        val isAvailable = service.isReservationAvailable(
            roomId = request.roomId,
            startDate = request.startDate,
            endDate = request.endDate,
        )
        val message = if (isAvailable) "Room available to reservation" else "Room not available to reservation"
        val status = if (isAvailable) AvailabilityStatus.AVAILABLE else AvailabilityStatus.RESERVED
        return ResponseEntity.status(HttpStatus.OK)
            .body(CheckAvailabilityResponse(message = message, availabilityStatus = status))
    }
}