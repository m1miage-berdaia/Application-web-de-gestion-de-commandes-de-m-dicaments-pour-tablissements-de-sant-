package fr.uga.miage.m1.adapters.out.jpa

import com.htech.data.jpa.reactive.repository.ReactiveJpaRepository
import fr.uga.miage.m1.models.EtablissementEntity
import reactor.core.publisher.Mono

interface JpaEtablissementRepository : ReactiveJpaRepository<EtablissementEntity, Long> {
    fun findBySiret(siret: Long): Mono<EtablissementEntity>
}
