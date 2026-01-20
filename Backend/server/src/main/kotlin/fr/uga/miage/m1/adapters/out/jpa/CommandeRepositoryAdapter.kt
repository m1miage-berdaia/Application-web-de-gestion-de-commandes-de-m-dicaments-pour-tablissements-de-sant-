package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.domain.models.Commande
import fr.uga.miage.m1.domain.models.CommandeDetail
import fr.uga.miage.m1.domain.models.CommandeWithEmploye
import fr.uga.miage.m1.domain.ports.out.CommandeRepositoryPort
import fr.uga.miage.m1.mappers.CommandeMapper
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Component
import reactor.core.publisher.Mono

@Component
class CommandeRepositoryAdapter(
    private val jpaCommandeRepository: JpaCommandeRepository,
    private val commandeMapper: CommandeMapper
) : CommandeRepositoryPort {

    override fun findByEmployeEmail(
        email: String,
        pageable: Pageable,
        typeOnly: Boolean
    ): Mono<Page<Commande>> {
        val contentMono = jpaCommandeRepository
            .findByEmployeEmailFiltered(email, typeOnly)
            .skip(pageable.offset)
            .take(pageable.pageSize.toLong())
            .map { entity -> with(commandeMapper) { entity.toDomain() } }
            .collectList()

        val countMono = jpaCommandeRepository
            .countByEmployeEmailFiltered(email, typeOnly)

        return contentMono.zipWith(countMono)
            .map { tuple ->
                PageImpl(tuple.t1, pageable, tuple.t2)
            }
    }

    override fun findDetailByIdAndEmployeEmail(id: Long, email: String): Mono<CommandeDetail> {
        return jpaCommandeRepository
            .findDetailByIdAndEmployeEmail(id, email)
            .map { entity -> with(commandeMapper) { entity.toDetailDomain() } }
    }

    override fun findByEtablissementSiret(siret: Long, pageable: Pageable): Mono<Page<CommandeWithEmploye>> {
        val contentMono = jpaCommandeRepository
            .findByEtablissementSiret(siret)
            .skip(pageable.offset)
            .take(pageable.pageSize.toLong())
            .map { entity -> with(commandeMapper) { entity.toWithEmployeDomain() } }
            .collectList()

        val countMono = jpaCommandeRepository.countByEtablissementSiret(siret)

        return contentMono.zipWith(countMono)
            .map { tuple ->
                PageImpl(tuple.t1, pageable, tuple.t2)
            }
    }
}
