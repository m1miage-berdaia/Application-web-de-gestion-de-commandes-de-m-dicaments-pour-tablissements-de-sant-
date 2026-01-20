package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.domain.models.Etablissement
import fr.uga.miage.m1.domain.ports.out.EtablissementRepositoryPort
import fr.uga.miage.m1.mappers.EtablissementMapper
import fr.uga.miage.m1.models.EtablissementEntity
import org.springframework.stereotype.Component
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono

@Component
class EtablissementRepositoryAdapter(
    private val jpaEtablissementRepository: JpaEtablissementRepository,
    private val mapper: EtablissementMapper
) : EtablissementRepositoryPort {

    override fun findById(nSiret: Long): Mono<Etablissement> {
        return jpaEtablissementRepository.findBySiret(nSiret)
            .map { entity -> with(mapper) { entity.toDomain() } }
    }

    override fun existsById(nSiret: Long): Mono<Boolean> {
        return jpaEtablissementRepository.existsById(nSiret)
    }

    override fun findAll(): Flux<Etablissement> {
        return jpaEtablissementRepository.findAll<EtablissementEntity>()
            .map { entity -> with(mapper) { entity.toDomain() } }
    }

    override fun deleteById(nSiret: Long): Mono<Unit> {
        return jpaEtablissementRepository.deleteById(nSiret)
            .thenReturn(Unit)
    }
}
