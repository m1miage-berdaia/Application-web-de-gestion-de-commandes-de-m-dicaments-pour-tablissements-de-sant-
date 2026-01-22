package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.common.Constants
import fr.uga.miage.m1.common.extensions.orElseThrow
import fr.uga.miage.m1.common.utils.PageUtils
import fr.uga.miage.m1.domain.models.Commande
import fr.uga.miage.m1.domain.models.CommandeDetail
import fr.uga.miage.m1.domain.models.CommandeWithEmploye
import fr.uga.miage.m1.domain.models.PanierInfo
import fr.uga.miage.m1.domain.ports.out.CommandeRepositoryPort
import fr.uga.miage.m1.exeptions.rest.EmployeNotFoundException
import fr.uga.miage.m1.mappers.CommandeMapper
import fr.uga.miage.m1.models.CommandeEntity
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Component
import fr.uga.miage.m1.domain.models.CommandeWithLignesAndReferences
import fr.uga.miage.m1.domain.models.LigneWithReference
import fr.uga.miage.m1.models.enums.EtatCommande
import reactor.core.publisher.Mono
import java.time.LocalDate

@Component
class CommandeRepositoryAdapter(
    private val jpaCommandeRepository: JpaCommandeRepository,
    private val jpaEmployeRepository: JpaEmployeRepository,
    private val commandeMapper: CommandeMapper
) : CommandeRepositoryPort {

    override fun findByEmployeEmail(
        email: String,
        pageable: Pageable,
        typeOnly: Boolean
    ): Mono<Page<Commande>> {
        val contentFlux = jpaCommandeRepository.findByEmployeEmailFiltered(email, typeOnly)
        val countMono = jpaCommandeRepository.countByEmployeEmailFiltered(email, typeOnly)

        return PageUtils.createPage(contentFlux, countMono, pageable) { entity ->
            with(commandeMapper) { entity.toDomain() }
        }
    }

    override fun findDetailByIdAndEmployeEmail(id: Long, email: String): Mono<CommandeDetail> {
        return jpaCommandeRepository
            .findDetailByIdAndEmployeEmail(id, email)
            .map { with(commandeMapper) { it.toDetailDomain() } }
    }

    override fun findByEtablissementSiret(siret: Long, pageable: Pageable): Mono<Page<CommandeWithEmploye>> {
        val contentFlux = jpaCommandeRepository.findByEtablissementSiret(siret)
        val countMono = jpaCommandeRepository.countByEtablissementSiret(siret)

        return PageUtils.createPage(contentFlux, countMono, pageable) { entity ->
            with(commandeMapper) { entity.toWithEmployeDomain() }
        }
    }

    override fun findOrCreatePanierByEmployeEmail(email: String): Mono<PanierInfo> {
        return jpaCommandeRepository.findPanierByEmployeEmail(email)
            .map { PanierInfo(nCommande = it.nCommande) }
            .switchIfEmpty(createNewPanier(email))
    }

    override fun updateCommandeType(commandeId: Long, employeEmail: String, nomType: String): Mono<Unit> {
        return jpaCommandeRepository.updateNomType(commandeId, employeEmail, nomType)
            .flatMap { rowsAffected ->
                if (rowsAffected > 0) Mono.just(Unit)
                else Mono.empty()
            }
    }

    override fun findPanierDetailByEmployeEmail(email: String): Mono<CommandeDetail> {
        return jpaCommandeRepository.findPanierDetailByEmployeEmail(email)
            .map { with(commandeMapper) { it.toDetailDomain() } }
    }

    private fun createNewPanier(email: String): Mono<PanierInfo> {
        return jpaEmployeRepository.findByEmail(email)
            .orElseThrow { EmployeNotFoundException(email) }
            .flatMap { employe ->
                jpaCommandeRepository.findMaxId()
                    .flatMap { maxId ->
                        val newPanier = CommandeEntity(
                            nCommande = maxId + 1,
                            description = Constants.Command.CART_DESCRIPTION,
                            nomType = null,
                            dateCommande = LocalDate.now(),
                            etat = EtatCommande.PANIER,
                            employe = employe,
                            lignes = emptySet()
                        )
                        jpaCommandeRepository.save(newPanier)
                            .map { PanierInfo(nCommande = it.nCommande) }
                    }
            }
    }
    override fun updateCommandeEtat(commandeId: Long, etat: String): Mono<Unit> {
        val etatEnum = EtatCommande.valueOf(etat)
        return jpaCommandeRepository.updateEtat(commandeId, etatEnum)
            .flatMap { rowsAffected ->
                if (rowsAffected > 0) Mono.just(Unit)
                else Mono.empty()
            }
    }

    override fun findPanierWithLignesAndReferences(employeEmail: String): Mono<CommandeWithLignesAndReferences> {
        return jpaCommandeRepository.findPanierWithLignesAndReferences(employeEmail)
            .map { commandeEntity ->
                CommandeWithLignesAndReferences(
                    nCommande = commandeEntity.nCommande,
                    lignes = commandeEntity.lignes.map { ligne ->
                        LigneWithReference(
                            idLigneCommande = ligne.idLigneCommande,
                            quantite = ligne.quantite,
                            prixDAchat = ligne.prixDAchat,
                            referenceCip = ligne.reference.cip,
                            referenceLibelle = ligne.reference.libelleReference,
                            referenceStockPhysique = ligne.reference.stockPhysique
                        )
                    }
                )
            }
    }

}
