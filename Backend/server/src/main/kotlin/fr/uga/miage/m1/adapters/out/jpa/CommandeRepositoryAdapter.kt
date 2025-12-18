package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.domain.models.Commande
import fr.uga.miage.m1.domain.models.CommandeDetail
import fr.uga.miage.m1.domain.ports.out.CommandeRepositoryPort
import fr.uga.miage.m1.domain.models.CommandeWithEmploye
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Component
import reactor.core.publisher.Mono

@Component
class CommandeRepositoryAdapter(
    private val jpaCommandeRepositoryImpl: JpaCommandeRepositoryImpl
) : CommandeRepositoryPort {

    override fun findByEmployeEmail(email: String, pageable: Pageable, typeOnly: Boolean): Mono<Page<Commande>> {
        return jpaCommandeRepositoryImpl.findByEmployeEmail(email, pageable, typeOnly)
            .map { dtoPage: Page<CommandeDto> ->
                val domainContent = dtoPage.content.map { dto ->
                    Commande(
                        nCommande = dto.nCommande,
                        description = dto.description,
                        nomType = dto.nomType,
                        dateCommande = dto.dateCommande,
                        etat = dto.etat.name
                    )
                }
                PageImpl(domainContent, pageable, dtoPage.totalElements) as Page<Commande>
            }
    }

    override fun findDetailByIdAndEmployeEmail(id: Long, email: String): Mono<CommandeDetail?> {
        return jpaCommandeRepositoryImpl.findDetailByIdAndEmployeEmail(id, email)
    }
    override fun findByEtablissementSiret(siret: Long, pageable: Pageable): Mono<Page<CommandeWithEmploye>> {
        return jpaCommandeRepositoryImpl.findByEtablissementSiret(siret, pageable)
    }
}
