package dev.mammet.reservation_system.reservations

import jakarta.persistence.*
import java.time.LocalDate

@Table(name = "reservations")
@Entity
data class ReservationEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    var id: Long = 0,

    @Column(name = "user_id", nullable = false)
    val userId: Long = 0,

    @Column(name = "room_id", nullable = false)
    val roomId: Long = 0,

    @Column(name = "start_date", nullable = false)
    val startDate: LocalDate = LocalDate.now(),

    @Column(name = "end_date", nullable = false)
    val endDate: LocalDate = LocalDate.now(),

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    var status: ReservationStatus = ReservationStatus.PENDING,
)

