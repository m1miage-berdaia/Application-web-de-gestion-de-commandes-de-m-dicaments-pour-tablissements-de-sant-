package fr.uga.miage.m1.adapters.out.jpa

import com.htech.data.jpa.reactive.repository.ReactiveJpaRepository
import fr.uga.miage.m1.models.EmployeEntity
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import reactor.core.publisher.Mono

interface JpaEmployeRepository : ReactiveJpaRepository<EmployeEntity, Long> {

    fun findByEmail(email: String): Mono<EmployeEntity>

    fun existsByEmail(email: String): Mono<Boolean>

    @Query("""
        SELECT e FROM EmployeEntity e
        JOIN FETCH e.etablissement et
        WHERE e.email = :email
    """)
    fun findByEmailWithEtablissement(@Param("email") email: String): Mono<EmployeEntity>
}
