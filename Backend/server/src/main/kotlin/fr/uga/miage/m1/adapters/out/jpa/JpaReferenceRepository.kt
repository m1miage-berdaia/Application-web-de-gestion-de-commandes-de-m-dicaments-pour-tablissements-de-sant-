package fr.uga.miage.m1.adapters.out.jpa

import com.htech.data.jpa.reactive.repository.ReactiveJpaRepository
import fr.uga.miage.m1.models.ReferenceEntity
import io.smallrye.mutiny.Uni
import jakarta.persistence.EntityManager
import org.hibernate.reactive.stage.Stage
import org.springframework.stereotype.Repository
import reactor.core.publisher.Mono

interface JpaReferenceRepository : ReactiveJpaRepository<ReferenceEntity, Long> {

    fun findByIdWithDetails(cip: Long): Mono<ReferenceEntity>
}
