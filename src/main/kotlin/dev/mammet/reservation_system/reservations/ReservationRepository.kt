package dev.mammet.reservation_system.reservations

import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Modifying
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.time.LocalDate

interface ReservationRepository: JpaRepository<ReservationEntity, Long> {

    @Modifying
    @Query("""
        update ReservationEntity r
        set r.status = :status
        where r.id = :id
    """)
    fun setStatus(id: Long, status: ReservationStatus)

    @Query("""
        select r.id from ReservationEntity r 
        where r.roomId = :roomId
        and :startDate < r.endDate
        and r.startDate <= :endDate
        and r.status = :status
    """)
    fun findConflictReservationIds(
        @Param("roomId") roomId: Long,
        @Param("startDate") startDate: LocalDate,
        @Param("endDate") endDate: LocalDate,
        @Param("status") status: ReservationStatus
    ): List<Long>

    @Query("""
        select r from ReservationEntity r 
        where (:roomId is null or r.roomId = :roomId)
        and (:userId is null or r.userId = :userId)
    """)
    fun searchAllByFilter(
        @Param("roomId") roomId: Long?,
        @Param("userId") userId: Long?,
        pageable: Pageable,
    ): List<ReservationEntity>

}