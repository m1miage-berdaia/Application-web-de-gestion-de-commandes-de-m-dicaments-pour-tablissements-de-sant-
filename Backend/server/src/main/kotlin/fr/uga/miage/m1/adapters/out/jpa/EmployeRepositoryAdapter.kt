package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.common.extensions.orElseThrow
import fr.uga.miage.m1.domain.models.Employe
import fr.uga.miage.m1.domain.models.EmployeInfo
import fr.uga.miage.m1.domain.ports.out.EmployeRepositoryPort
import fr.uga.miage.m1.exeptions.rest.EmployeNotFoundException
import fr.uga.miage.m1.exeptions.rest.EtablissementNotFoundException
import fr.uga.miage.m1.mappers.EmployeMapper
import fr.uga.miage.m1.models.EmployeEntity
import fr.uga.miage.m1.models.EtablissementEntity
import org.springframework.stereotype.Component
import reactor.core.publisher.Mono

@Component
class EmployeRepositoryAdapter(
    private val jpaEmployeRepository: JpaEmployeRepository,
    private val etablissementRepo: JpaEtablissementRepository,
    private val mapper: EmployeMapper
) : EmployeRepositoryPort {

    override fun save(employe: Employe): Mono<Employe> {
        return etablissementRepo.findById<EtablissementEntity>(employe.etablissementSiret)
            .orElseThrow { EtablissementNotFoundException(employe.etablissementSiret) }
            .flatMap { etab ->
                val entityToSave = with(mapper) { employe.toEntity(etab) }
                jpaEmployeRepository.save<EmployeEntity>(entityToSave)
            }
            .map { with(mapper) { it.toDomain() } }
    }

    override fun findByEmail(email: String): Mono<Employe> {
        return jpaEmployeRepository.findByEmail(email)
            .map { with(mapper) { it.toDomain() } }
    }

    override fun existsByEmail(email: String): Mono<Boolean> {
        return jpaEmployeRepository.existsByEmail(email)
    }

    override fun findInfoByEmail(email: String): Mono<EmployeInfo> {
        return jpaEmployeRepository.findByEmailWithEtablissement(email)
            .map { with(mapper) { it.toEmployeInfo() } }
    }

    override fun updateInfoByEmail(
        email: String,
        nom: String?,
        prenom: String?,
        telephone: Int?
    ): Mono<EmployeInfo> {
        return jpaEmployeRepository.updateInfoByEmail(email, nom, prenom, telephone)
            .flatMap { updatedRows ->
                if (updatedRows == 0) {
                    Mono.error(EmployeNotFoundException(email))
                } else {
                    jpaEmployeRepository.findByEmailWithEtablissement(email)
                }
            }
            .map { with(mapper) { it.toEmployeInfo() } }
    }


    private fun applyUpdates(
        entity: EmployeEntity,
        nom: String?,
        prenom: String?,
        telephone: Int?
    ) {
        nom?.takeIfNotBlank()?.let { entity.nomEmploye = it }
        prenom?.takeIfNotBlank()?.let { entity.prenomEmploye = it }
        telephone?.let { entity.telephone = it }
    }

    private fun String.takeIfNotBlank(): String? = trim().takeIf { it.isNotEmpty() }
}