package dev.mammet.reservation_system.web

interface Mapper <Domain, Entity>{
    fun mapToDomain(entity: Entity): Domain
    fun mapToEntity(domain: Domain): Entity
}