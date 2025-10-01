package dev.mammet.reservation_system.reservations

import dev.mammet.reservation_system.web.Mapper
import org.springframework.stereotype.Component
import org.springframework.stereotype.Service

@Component
class ReservationMapper: Mapper<Reservation, ReservationEntity> {
    override fun mapToDomain(entity: ReservationEntity): Reservation {
       return entity.run {
           Reservation(
               id = id,
               userId = userId,
               roomId = roomId,
               startDate = startDate,
               endDate = endDate,
               status = status,
           )
        }
    }

    override fun mapToEntity(domain: Reservation): ReservationEntity {
        return domain.run {
            ReservationEntity(
                id = id?:0,
                userId = userId,
                roomId = roomId,
                startDate = startDate,
                endDate = endDate,
                status = status?: ReservationStatus.PENDING,
            )
        }
    }
}