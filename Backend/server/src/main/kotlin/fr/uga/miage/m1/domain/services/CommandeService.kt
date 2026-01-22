package fr.uga.miage.m1.domain.services

import fr.uga.miage.m1.common.extensions.orElseThrow
import fr.uga.miage.m1.domain.models.*
import fr.uga.miage.m1.domain.ports.`in`.CommandeUseCases
import fr.uga.miage.m1.domain.ports.out.CommandeRepositoryPort
import fr.uga.miage.m1.domain.ports.out.LigneCommandeRepositoryPort
import fr.uga.miage.m1.domain.ports.out.LivraisonRepositoryPort
import fr.uga.miage.m1.domain.ports.out.ReferenceRepositoryPort
import fr.uga.miage.m1.exeptions.rest.CommandeNotFoundException
import fr.uga.miage.m1.exeptions.rest.InvalidOperationException
import fr.uga.miage.m1.exeptions.rest.ReferenceNotFoundException
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Service
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono
import org.springframework.transaction.annotation.Isolation
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDate


@Service
class CommandeService(
    private val commandeRepository: CommandeRepositoryPort,
    private val ligneCommandeRepository: LigneCommandeRepositoryPort,
    private val referenceRepository: ReferenceRepositoryPort,
    private val livraisonRepository: LivraisonRepositoryPort
) : CommandeUseCases {

    override fun getCommandesByEmployeEmail(
        email: String,
        page: Int,
        size: Int,
        typeOnly: Boolean
    ): Mono<Page<Commande>> {
        val pageable = PageRequest.of(page, size)
        return commandeRepository.findByEmployeEmail(email, pageable, typeOnly)
    }

    override fun getCommandeDetailById(id: Long, employeEmail: String): Mono<CommandeDetail> {
        return commandeRepository.findDetailByIdAndEmployeEmail(id, employeEmail)
    }

    override fun getCommandesByEtablissementSiret(
        siret: Long,
        page: Int,
        size: Int
    ): Mono<Page<CommandeWithEmploye>> {
        val pageable = PageRequest.of(page, size)
        return commandeRepository.findByEtablissementSiret(siret, pageable)
    }

    override fun addToCart(employeEmail: String, cip: Long, quantite: Int): Mono<Pair<Long, Long>> {
        return referenceRepository.findReferenceByCip(cip)
            .orElseThrow { ReferenceNotFoundException(cip) }
            .flatMap { reference ->
                commandeRepository.findOrCreatePanierByEmployeEmail(employeEmail)
                    .flatMap { panier -> addOrUpdateCartLine(panier.nCommande, cip, quantite, reference.prix) }
            }
    }

    override fun setCommandeType(commandeId: Long, employeEmail: String, nomType: String): Mono<Unit> {
        return commandeRepository.updateCommandeType(commandeId, employeEmail, nomType)
            .orElseThrow { CommandeNotFoundException(commandeId) }
    }

    override fun getPanierByEmployeEmail(email: String): Mono<CommandeDetail> {
        return commandeRepository.findPanierDetailByEmployeEmail(email)
    }

    override fun fillPanierFromCommandeType(
        employeEmail: String,
        commandeTypeId: Long
    ): Mono<FillPanierResult> {
        return fetchAndValidateCommandeType(commandeTypeId, employeEmail)
            .flatMap { commandeType ->
                commandeRepository.findOrCreatePanierByEmployeEmail(employeEmail)
                    .flatMap { panier -> copyLinesToPanier(panier, commandeType) }
            }
    }


    private fun addOrUpdateCartLine(
        commandeId: Long,
        cip: Long,
        quantite: Int,
        prix: Double
    ): Mono<Pair<Long, Long>> {
        return ligneCommandeRepository.findByCommandeIdAndCip(commandeId, cip)
            .flatMap { existingLigne ->
                ligneCommandeRepository.updateQuantite(
                    existingLigne.idLigneCommande,
                    existingLigne.quantite + quantite
                ).map { commandeId to existingLigne.idLigneCommande }
            }
            .switchIfEmpty(
                ligneCommandeRepository.createLigneCommande(
                    commandeId = commandeId,
                    cip = cip,
                    quantite = quantite,
                    prixAchat = prix
                ).map { newLigneId -> commandeId to newLigneId }
            )
    }

    private fun fetchAndValidateCommandeType(
        commandeTypeId: Long,
        employeEmail: String
    ): Mono<CommandeDetail> {
        return commandeRepository.findDetailByIdAndEmployeEmail(commandeTypeId, employeEmail)
            .orElseThrow { CommandeNotFoundException(commandeTypeId) }
            .flatMap { commandeType ->
                if (commandeType.nomType == null) {
                    Mono.error(InvalidOperationException("Cette commande n'est pas un type de commande"))
                } else {
                    Mono.just(commandeType)
                }
            }
    }

    private fun copyLinesToPanier(
        panier: PanierInfo,
        commandeType: CommandeDetail
    ): Mono<FillPanierResult> {
        return Flux.fromIterable(commandeType.lignes)
            .concatMap { ligne -> copyLineToCart(panier.nCommande, ligne) }
            .collectList()
            .map { lignesCopied ->
                FillPanierResult(
                    nPanier = panier.nCommande,
                    commandeTypeId = commandeType.nCommande,
                    commandeTypeNom = commandeType.nomType!!,
                    lignesCopiees = lignesCopied
                )
            }
    }

    private fun copyLineToCart(
        panierId: Long,
        ligne: LigneCommandeDetail
    ): Mono<LigneCopied> {
        return ligneCommandeRepository.upsertLigneCommande(
            commandeId = panierId,
            cip = ligne.referenceCip,
            quantite = ligne.quantite,
            prixAchat = ligne.prixDAchat
        ).map { action ->
            LigneCopied(
                cip = ligne.referenceCip,
                nomReference = ligne.referenceLibelle,
                quantite = ligne.quantite,
                action = action
            )
        }
    }
    @Transactional(isolation = Isolation.SERIALIZABLE)
    override fun validatePanier(employeEmail: String): Mono<ValidatePanierResult> {
        return commandeRepository.findPanierWithLignesAndReferences(employeEmail)
            .switchIfEmpty(Mono.error(CommandeNotFoundException(0)))
            .flatMap { panier ->
                if (panier.lignes.isEmpty()) {
                    return@flatMap Mono.error<ValidatePanierResult>(
                        InvalidOperationException("Le panier est vide")
                    )
                }

                Flux.fromIterable(panier.lignes)
                    .concatMap { ligne ->
                        referenceRepository.decreaseStockLogique(ligne.referenceCip, ligne.quantite)
                            .map { rowsAffected ->
                                val stockWasUpdated = rowsAffected > 0
                                val livrable = if (stockWasUpdated) {
                                    minOf(ligne.quantite, ligne.referenceStockPhysique)
                                } else {
                                    0
                                }

                                val status = when {
                                    livrable == 0 -> LigneValidationStatus.OUT_OF_STOCK
                                    livrable < ligne.quantite -> LigneValidationStatus.PARTIAL
                                    else -> LigneValidationStatus.COMPLETE
                                }

                                LigneValideeDetail(
                                    idLigneCommande = ligne.idLigneCommande,
                                    cip = ligne.referenceCip,
                                    libelle = ligne.referenceLibelle,
                                    quantiteCommandee = ligne.quantite,
                                    quantiteLivrable = livrable,
                                    statut = status
                                )
                            }
                            .flatMap { ligneResult ->
                                ligneCommandeRepository.updateLivrableByLigneId(
                                    ligneResult.idLigneCommande,
                                    ligneResult.quantiteLivrable
                                ).thenReturn(ligneResult)
                            }
                    }
                    .collectList()
                    .flatMap { lignesValidees ->
                        val dateLivraison = LocalDate.now().plusDays(7)
                        val ligneIds = lignesValidees.map { it.idLigneCommande }

                        livraisonRepository.createLivraison(dateLivraison, ligneIds)
                            .flatMap { livraisonId ->
                                commandeRepository.updateCommandeEtat(panier.nCommande, "EN_COURS")
                                    .thenReturn(
                                        ValidatePanierResult(
                                            nCommande = panier.nCommande,
                                            etat = "EN_COURS",
                                            dateLivraison = dateLivraison,
                                            lignesValidees = lignesValidees,
                                            warnings = buildWarnings(lignesValidees)
                                        )
                                    )
                            }
                    }
            }
    }

    private fun buildWarnings(lignes: List<LigneValideeDetail>): List<String> {
        val warnings = mutableListOf<String>()

        val outOfStock = lignes.filter { it.statut == LigneValidationStatus.OUT_OF_STOCK }
        if (outOfStock.isNotEmpty()) {
            warnings.add("${outOfStock.size} produit(s) en rupture de stock")
        }

        val partial = lignes.filter { it.statut == LigneValidationStatus.PARTIAL }
        if (partial.isNotEmpty()) {
            warnings.add("${partial.size} produit(s) avec livraison partielle")
        }

        return warnings
    }

}
