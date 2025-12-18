package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.domain.models.Employe
import fr.uga.miage.m1.domain.models.EmployeInfo
import fr.uga.miage.m1.domain.ports.out.EmployeRepositoryPort
import fr.uga.miage.m1.mappers.EmployeMapper
import fr.uga.miage.m1.models.EmployeEntity
import fr.uga.miage.m1.models.EtablissementEntity
import org.springframework.stereotype.Component
import reactor.core.publisher.Mono

@Component
class EmployeRepositoryAdapter(
    private val jpaEmployeRepository: JpaEmployeRepository,
    private val etablissementRepo: JpaEtablissementRepository,
    private val mapper: EmployeMapper,
    private val jpaEmployeRepositoryImpl: JpaEmployeRepositoryImpl
) : EmployeRepositoryPort {

    override fun save(employe: Employe): Mono<Employe> {
        return etablissementRepo.findById<EtablissementEntity>(employe.etablissementSiret)
            .switchIfEmpty(
                Mono.error(IllegalArgumentException("Etablissement with SIRET ${employe.etablissementSiret} not found"))
            )
            .flatMap { etab: EtablissementEntity ->
                val entityToSave: EmployeEntity = mapper.toEntity(employe, etab)
                jpaEmployeRepository.save<EmployeEntity>(entityToSave)
            }
            .map { saved: EmployeEntity -> mapper.toDomain(saved) }
    }

    override fun findByEmail(email: String): Mono<Employe> =
        jpaEmployeRepository.findByEmail(email)
            .map { entity: EmployeEntity -> mapper.toDomain(entity) }

    override fun existsByEmail(email: String): Mono<Boolean> =
        jpaEmployeRepository.existsByEmail(email)
    override fun findInfoByEmail(email: String): Mono<EmployeInfo?> {
        return jpaEmployeRepositoryImpl.findInfoByEmail(email)
    }
}
