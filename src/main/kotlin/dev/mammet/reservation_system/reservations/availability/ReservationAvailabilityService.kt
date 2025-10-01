package dev.mammet.reservation_system.reservations.availability

import dev.mammet.reservation_system.reservations.ReservationRepository
import dev.mammet.reservation_system.reservations.ReservationService
import dev.mammet.reservation_system.reservations.ReservationStatus
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import java.time.LocalDate

@Service
class ReservationAvailabilityService(
    private val repository: ReservationRepository
) {
    private val logger = LoggerFactory.getLogger(ReservationAvailabilityService::class.java)

    fun isReservationAvailable(
        roomId: Long,
        startDate: LocalDate,
        endDate: LocalDate,
    ): Boolean {
        if (!endDate.isAfter(startDate)) {
            throw IllegalArgumentException("End date should be after start date")
        }
        val conflictEntityIds = repository.findConflictReservationIds(
            roomId, startDate, endDate, ReservationStatus.APPROVED
        )
        if (conflictEntityIds.isEmpty()) {
            return false
        }
        logger.info("Conflict with ids $conflictEntityIds")
        return true
    }
}