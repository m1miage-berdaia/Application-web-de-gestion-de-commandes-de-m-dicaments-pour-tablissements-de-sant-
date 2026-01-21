package fr.uga.miage.m1.domain.services

import fr.uga.miage.m1.domain.models.Commande
import fr.uga.miage.m1.domain.models.CommandeDetail
import fr.uga.miage.m1.domain.models.CommandeWithEmploye
import fr.uga.miage.m1.domain.ports.`in`.CommandeUseCases
import fr.uga.miage.m1.domain.ports.out.CommandeRepositoryPort
import fr.uga.miage.m1.domain.ports.out.LigneCommandeRepositoryPort
import fr.uga.miage.m1.domain.ports.out.ReferenceRepositoryPort
import fr.uga.miage.m1.exeptions.rest.CommandeNotFoundException
import fr.uga.miage.m1.exeptions.rest.ReferenceNotFoundException
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Service
import reactor.core.publisher.Mono

@Service
class CommandeService(
    private val commandeRepository: CommandeRepositoryPort,
    private val ligneCommandeRepository: LigneCommandeRepositoryPort,
    private val referenceRepository: ReferenceRepositoryPort
) : CommandeUseCases {

    override fun getCommandesByEmployeEmail(email: String, page: Int, size: Int, typeOnly: Boolean): Mono<Page<Commande>> {
        val pageable = PageRequest.of(page, size)
        return commandeRepository.findByEmployeEmail(email, pageable, typeOnly)
    }

    override fun getCommandeDetailById(id: Long, employeEmail: String): Mono<CommandeDetail> {
        return commandeRepository.findDetailByIdAndEmployeEmail(id, employeEmail)
    }

    override fun getCommandesByEtablissementSiret(siret: Long, page: Int, size: Int): Mono<Page<CommandeWithEmploye>> {
        val pageable = PageRequest.of(page, size)
        return commandeRepository.findByEtablissementSiret(siret, pageable)
    }

    override fun addToCart(employeEmail: String, cip: Long, quantite: Int): Mono<Pair<Long, Long>> {
        return referenceRepository.findReferenceByCip(cip)
            .switchIfEmpty(Mono.error(ReferenceNotFoundException(cip)))
            .flatMap { reference ->
                commandeRepository.findOrCreatePanierByEmployeEmail(employeEmail)
                    .flatMap { panier ->
                        ligneCommandeRepository.findByCommandeIdAndCip(panier.nCommande, cip)
                            .flatMap { existingLigne ->
                                // Update existing line
                                ligneCommandeRepository.updateQuantite(
                                    existingLigne.idLigneCommande,
                                    existingLigne.quantite + quantite
                                ).map { panier.nCommande to existingLigne.idLigneCommande }
                            }
                            .switchIfEmpty(
                                // Create new line
                                ligneCommandeRepository.createLigneCommande(
                                    commandeId = panier.nCommande,
                                    cip = cip,
                                    quantite = quantite,
                                    prixAchat = reference.prix
                                ).map { newLigneId -> panier.nCommande to newLigneId }
                            )
                    }
            }
    }

    override fun setCommandeType(commandeId: Long, employeEmail: String, nomType: String): Mono<Unit> {
        return commandeRepository.updateCommandeType(commandeId, employeEmail, nomType)
            .switchIfEmpty(Mono.error(CommandeNotFoundException(commandeId)))
    }
}
