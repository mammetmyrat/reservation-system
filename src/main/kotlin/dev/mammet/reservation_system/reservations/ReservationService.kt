package dev.mammet.reservation_system.reservations

import dev.mammet.reservation_system.reservations.availability.ReservationAvailabilityService
import jakarta.persistence.EntityNotFoundException
import jakarta.transaction.Transactional
import org.slf4j.LoggerFactory
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service

@Service
class ReservationService(
    private val repository: ReservationRepository,
    private val mapper: ReservationMapper,
    private val availabilityService: ReservationAvailabilityService
) {
    private val logger = LoggerFactory.getLogger(ReservationService::class.java)

    fun getReservationById(id: Long): Reservation {
        val entity = repository.findById(id).orElseThrow {
            throw EntityNotFoundException("Not found reservation by id = $id")
        }
        return mapper.mapToDomain(entity)
    }

    fun searchAllByFilter(
        filter: ReservationSearchFilter
    ): List<Reservation> {
        val pageable = Pageable.ofSize(filter.pageSize).withPage(filter.pageNumber)
        val reservations = repository.searchAllByFilter(
            roomId = filter.roomId,
            userId = filter.userId,
            pageable = pageable
        )
        return reservations.map(mapper::mapToDomain)
    }

    fun createReservation(reservation: Reservation): Reservation {
        if (reservation.status != null) {
            throw IllegalArgumentException("Status should be empty")
        }
        if (!reservation.endDate.isAfter(reservation.startDate)) {
            throw IllegalArgumentException("End date should be after start date")
        }
        val reservationEntity = mapper.mapToEntity(reservation)
        reservationEntity.status = ReservationStatus.PENDING
        val savedEntity = repository.save(reservationEntity)
        return mapper.mapToDomain(savedEntity)
    }

    fun updateReservation(id: Long, reservationToUpdate: Reservation): Reservation? {
        val reservationEntity = repository.findById(id)
            .orElseThrow { throw EntityNotFoundException("Not found reservation by id = $id") }
        if (reservationEntity.status != ReservationStatus.PENDING) {
            throw IllegalStateException("Cannot modify reservation status ${reservationEntity.status}")
        }
        if (!reservationToUpdate.endDate.isAfter(reservationToUpdate.startDate)) {
            throw IllegalArgumentException("End date should be after start date")
        }
        val reservationToSave = mapper.mapToEntity(reservationToUpdate)
        reservationToSave.id = reservationEntity.id
        reservationToSave.status = ReservationStatus.PENDING
        val updatedReservation = repository.save(reservationToSave)
        return mapper.mapToDomain(updatedReservation)
    }

    @Transactional
    fun cancelReservation(id: Long) {
        val reservationEntity = repository.findById(id)
            .orElseThrow { throw EntityNotFoundException("Not found reservation by id = $id") }
        if (reservationEntity.status == ReservationStatus.APPROVED) {
            throw IllegalStateException("Cannot cancel approved reservation")
        }
        if (reservationEntity.status == ReservationStatus.CANCELLED) {
            throw IllegalStateException("Cannot cancel reservation. Reservation was already cancelled")
        }
        repository.setStatus(id, ReservationStatus.CANCELLED)
        logger.info("Successfully cancelled reservation with id = $id")
    }

    fun approveReservation(id: Long): Reservation? {
        val reservationEntity = repository.findById(id)
            .orElseThrow { throw EntityNotFoundException("Not found reservation by id = $id") }
        if (reservationEntity.status != ReservationStatus.PENDING) {
            throw IllegalStateException("Cannot approve reservation status = ${reservationEntity.status}")
        }
        val isAvailable = availabilityService.isReservationAvailable(
            roomId = reservationEntity.roomId,
            startDate = reservationEntity.startDate,
            endDate = reservationEntity.endDate,
        )
        if (isAvailable) {
            throw IllegalStateException("Cannot approve reservation because of conflict")
        }
        reservationEntity.status = ReservationStatus.APPROVED
        repository.save(reservationEntity)
        return mapper.mapToDomain(reservationEntity)
    }


}