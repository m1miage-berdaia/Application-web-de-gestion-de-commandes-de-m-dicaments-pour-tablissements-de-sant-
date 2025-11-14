package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.domain.models.Employe
import fr.uga.miage.m1.domain.ports.out.EmployeRepositoryPort
import fr.uga.miage.m1.mappers.EmployeMapper
import fr.uga.miage.m1.models.EtablissementEntity
import org.springframework.stereotype.Component

@Component
class EmployeRepositoryAdapter(
    private val jpaEmployeRepository: JpaEmployeRepository,
    private val etablissementRepo: JpaEtablissementRepository,
    private val mapper: EmployeMapper
) : EmployeRepositoryPort {

    override fun save(employe: Employe): Employe {
        val etab = etablissementRepo.findById(employe.etablissementSiret)
            .orElseThrow {
                IllegalArgumentException("Etablissement with SIRET ${employe.etablissementSiret} not found")
            }
        val entityToSave = mapper.toEntity(employe, etab)
        val saved = jpaEmployeRepository.save(entityToSave)
        return mapper.toDomain(saved)
    }


    override fun findByEmail(email: String): Employe? =
        jpaEmployeRepository.findByEmail(email)?.let { mapper.toDomain(it) }

    override fun existsByEmail(email: String): Boolean =
        jpaEmployeRepository.existsByEmail(email)
}
