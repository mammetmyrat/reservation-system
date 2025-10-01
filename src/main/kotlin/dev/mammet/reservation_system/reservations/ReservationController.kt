package dev.mammet.reservation_system.reservations

import jakarta.validation.Valid
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/reservation")
class ReservationController(
    private val reservationService: ReservationService
) {
    private val logger = LoggerFactory.getLogger(ReservationController::class.java)

    @GetMapping("/{id}")
    fun getReservationById(
        @PathVariable("id") id: Long
    ): ResponseEntity<Reservation> {
        logger.info("Called getReservationById id = $id")
        return ResponseEntity
                .ok(reservationService.getReservationById(id))


    }

    @GetMapping()
    fun getAllReservations(
        @RequestParam(name = "roomId", required = false) roomId: Long?,
        @RequestParam(name = "userId", required = false) userId: Long?,
        @RequestParam(name = "pageSize") pageSize: Int,
        @RequestParam(name = "pageNumber") pageNumber: Int,
    ): ResponseEntity<List<Reservation>> {
        logger.info("Called getAllReservations")
        return ResponseEntity.ok(reservationService.searchAllByFilter(
            ReservationSearchFilter(roomId, userId, pageSize, pageNumber),
        ))
    }

    @PostMapping
    fun createReservation(
        @RequestBody  @Valid reservation: Reservation
    ): ResponseEntity<Reservation> {
        logger.info("Called createReservation $reservation")
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(reservationService.createReservation(reservation))
    }

    @PutMapping("/{id}")
    fun updateReservation(
        @PathVariable("id") id: Long,
        @RequestBody @Valid reservationToUpdate: Reservation
    ): ResponseEntity<Reservation> {
        logger.info("Called updateReservation id = $id, reservationToUpdate = $reservationToUpdate")
        val updatedReservation = reservationService.updateReservation(id, reservationToUpdate)
        return ResponseEntity.ok(updatedReservation)
    }

    @DeleteMapping("/{id}/cancel")
    fun cancelReservation(
        @PathVariable("id") id: Long,
    ): ResponseEntity<Void> {
        logger.info("Called deleteReservation id = $id")
            reservationService.cancelReservation(id)
            return ResponseEntity.ok()
                .build()
    }

    @PostMapping("/{id}/approve")
    fun approveReservation(
        @PathVariable("id") id: Long
    ): ResponseEntity<Reservation>{
        logger.info("Called approveReservation id = $id" )
        val reservation = reservationService.approveReservation(id)
        return ResponseEntity.ok(reservation)
    }
}