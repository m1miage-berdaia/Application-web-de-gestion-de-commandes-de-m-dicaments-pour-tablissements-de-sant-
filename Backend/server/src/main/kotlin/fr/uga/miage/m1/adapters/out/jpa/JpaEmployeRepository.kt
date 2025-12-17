package fr.uga.miage.m1.adapters.out.jpa

import com.htech.data.jpa.reactive.repository.ReactiveJpaRepository
import fr.uga.miage.m1.models.EmployeEntity
import reactor.core.publisher.Mono

interface JpaEmployeRepository : ReactiveJpaRepository<EmployeEntity, Long> {
    fun findByEmail(email: String): Mono<EmployeEntity>
    fun existsByEmail(email: String): Mono<Boolean>
}
