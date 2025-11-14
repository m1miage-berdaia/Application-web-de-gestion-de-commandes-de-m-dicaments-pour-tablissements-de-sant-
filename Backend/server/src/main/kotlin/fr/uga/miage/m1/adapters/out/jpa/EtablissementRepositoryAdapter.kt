package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.domain.models.Etablissement
import fr.uga.miage.m1.domain.ports.out.EtablissementRepositoryPort
import fr.uga.miage.m1.mappers.EtablissementMapper
import org.springframework.stereotype.Component

@Component
class EtablissementRepositoryAdapter(
    private val jpaEtablissementRepository: JpaEtablissementRepository,
    private val mapper: EtablissementMapper
) : EtablissementRepositoryPort {

    override fun findById(nSiret: Long): Etablissement? =
        jpaEtablissementRepository.findBySiret(nSiret)?.let(mapper::toDomain)

    override fun existsById(nSiret: Long): Boolean =
        jpaEtablissementRepository.existsById(nSiret)

    override fun findAll(): Collection<Etablissement> =
        jpaEtablissementRepository.findAll().map(mapper::toDomain)

    override fun deleteById(nSiret: Long) {
        jpaEtablissementRepository.deleteById(nSiret)
    }
}
