package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.domain.models.Employe
import fr.uga.miage.m1.domain.models.EmployeInfo
import fr.uga.miage.m1.domain.ports.out.EmployeRepositoryPort
import fr.uga.miage.m1.exeptions.rest.EtablissementNotFoundException
import fr.uga.miage.m1.mappers.EmployeMapper
import fr.uga.miage.m1.models.EmployeEntity
import fr.uga.miage.m1.models.EtablissementEntity
import org.springframework.stereotype.Component
import reactor.core.publisher.Mono
import fr.uga.miage.m1.exeptions.rest.EmployeNotFoundException

@Component
class EmployeRepositoryAdapter(
    private val jpaEmployeRepository: JpaEmployeRepository,
    private val etablissementRepo: JpaEtablissementRepository,
    private val mapper: EmployeMapper
) : EmployeRepositoryPort {

    override fun save(employe: Employe): Mono<Employe> {
        return etablissementRepo.findById<EtablissementEntity>(employe.etablissementSiret)
            .switchIfEmpty(Mono.error(EtablissementNotFoundException(employe.etablissementSiret)))
            .flatMap { etab ->
                val entityToSave = with(mapper) { employe.toEntity(etab) }
                jpaEmployeRepository.save<EmployeEntity>(entityToSave)
            }
            .map { savedEntity -> with(mapper) { savedEntity.toDomain() } }
    }

    override fun findByEmail(email: String): Mono<Employe> {
        return jpaEmployeRepository.findByEmail(email)
            .map { entity -> with(mapper) { entity.toDomain() } }
    }

    override fun existsByEmail(email: String): Mono<Boolean> {
        return jpaEmployeRepository.existsByEmail(email)
    }

    override fun findInfoByEmail(email: String): Mono<EmployeInfo> {
        return jpaEmployeRepository.findByEmailWithEtablissement(email)
            .map { entity -> with(mapper) { entity.toEmployeInfo() } }
    }

    override fun updateInfoByEmail(
        email: String,
        nom: String?,
        prenom: String?,
        telephone: Int?
    ): Mono<EmployeInfo> {

        return jpaEmployeRepository.findByEmailWithEtablissement(email)
            .switchIfEmpty(Mono.error(EmployeNotFoundException(email)))
            .flatMap { entity ->

                nom?.trim()?.takeIf { it.isNotEmpty() }?.let {
                    entity.nomEmploye = it
                }

                prenom?.trim()?.takeIf { it.isNotEmpty() }?.let {
                    entity.prenomEmploye = it
                }

                telephone?.let {
                    entity.telephone = it
                }


                Mono.just(entity)
            }
            .map { mapper.run { it.toEmployeInfo() } }
    }




}
