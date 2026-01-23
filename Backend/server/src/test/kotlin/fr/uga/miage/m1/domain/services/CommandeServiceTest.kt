package fr.uga.miage.m1.domain.services

import fr.uga.miage.m1.domain.models.*
import fr.uga.miage.m1.domain.ports.out.CommandeRepositoryPort
import fr.uga.miage.m1.domain.ports.out.LigneCommandeRepositoryPort
import fr.uga.miage.m1.domain.ports.out.LivraisonRepositoryPort
import fr.uga.miage.m1.domain.ports.out.ReferenceRepositoryPort
import fr.uga.miage.m1.exeptions.rest.CommandeNotFoundException
import fr.uga.miage.m1.exeptions.rest.InvalidOperationException
import fr.uga.miage.m1.exeptions.rest.ReferenceNotFoundException
import io.mockk.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.PageRequest
import reactor.core.publisher.Mono
import reactor.test.StepVerifier
import java.time.LocalDate

@DisplayName("Tests pour CommandeService")
class CommandeServiceTest {

    private lateinit var commandeRepository: CommandeRepositoryPort
    private lateinit var ligneCommandeRepository: LigneCommandeRepositoryPort
    private lateinit var referenceRepository: ReferenceRepositoryPort
    private lateinit var livraisonRepository: LivraisonRepositoryPort
    private lateinit var service: CommandeService

    @BeforeEach
    fun setup() {
        commandeRepository = mockk()
        ligneCommandeRepository = mockk()
        referenceRepository = mockk()
        livraisonRepository = mockk()
        service = CommandeService(
            commandeRepository,
            ligneCommandeRepository,
            referenceRepository,
            livraisonRepository
        )
    }

    // ========== Tests pour getCommandesByEmployeEmail() ==========

    @Test
    fun `getCommandesByEmployeEmail devrait retourner une page de commandes`() {
        val email = "employe@test.fr"
        val page = 0
        val size = 10
        val pageable = PageRequest.of(page, size)

        val commande = Commande(
            nCommande = 1L,
            description = "Commande test",
            nomType = null,
            dateCommande = LocalDate.now(),
            etat = "EN_COURS"
        )
        val commandesPage: Page<Commande> = PageImpl(listOf(commande), pageable, 1)

        every {
            commandeRepository.findByEmployeEmail(email, pageable, false)
        } returns Mono.just(commandesPage)

        val result = service.getCommandesByEmployeEmail(email, page, size, false)

        StepVerifier.create(result)
            .assertNext { resultPage ->
                assertEquals(1, resultPage.content.size)
                assertEquals(1L, resultPage.content[0].nCommande)
            }
            .verifyComplete()
    }

    @Test
    fun `getCommandesByEmployeEmail devrait utiliser typeOnly`() {
        val email = "employe@test.fr"
        val pageable = PageRequest.of(0, 10)
        val emptyPage: Page<Commande> = PageImpl(emptyList(), pageable, 0)

        every {
            commandeRepository.findByEmployeEmail(email, pageable, true)
        } returns Mono.just(emptyPage)

        val result = service.getCommandesByEmployeEmail(email, 0, 10, true)

        StepVerifier.create(result)
            .expectNext(emptyPage)
            .verifyComplete()

        verify { commandeRepository.findByEmployeEmail(email, pageable, true) }
    }

    // ========== Tests pour getCommandeDetailById() ==========



    @Test
    fun `getCommandesByEtablissementSiret devrait retourner les commandes de l'établissement`() {
        val siret = 12345678901234L
        val pageable = PageRequest.of(0, 10)
        val commandeWithEmploye = CommandeWithEmploye(
            nCommande = 1L,
            description = "Commande test",
            nomType = null,
            dateCommande = LocalDate.now(),
            etat = "EN_COURS",
            employeNom = "Dupont",
            employePrenom = "Jean"
        )
        val page: Page<CommandeWithEmploye> = PageImpl(listOf(commandeWithEmploye), pageable, 1)

        every {
            commandeRepository.findByEtablissementSiret(siret, pageable)
        } returns Mono.just(page)

        val result = service.getCommandesByEtablissementSiret(siret, 0, 10)

        StepVerifier.create(result)
            .expectNext(page)
            .verifyComplete()
    }

    // ========== Tests pour addToCart() ==========

    @Test
    fun `addToCart devrait ajouter un produit au panier existant`() {
        val email = "employe@test.fr"
        val cip = 3400123456789L
        val quantite = 10
        val commandeId = 1L
        val ligneId = 5L

        val reference = ReferenceSimple(cip = cip, prix = 12.99)
        val panier = PanierInfo(nCommande = commandeId)

        every { referenceRepository.findReferenceByCip(cip) } returns Mono.just(reference)
        every { commandeRepository.findOrCreatePanierByEmployeEmail(email) } returns Mono.just(panier)
        every {
            ligneCommandeRepository.findByCommandeIdAndCip(commandeId, cip)
        } returns Mono.empty()
        every {
            ligneCommandeRepository.createLigneCommande(commandeId, cip, quantite, 12.99)
        } returns Mono.just(ligneId)

        val result = service.addToCart(email, cip, quantite)

        StepVerifier.create(result)
            .assertNext { (cmdId, lnId) ->
                assertEquals(commandeId, cmdId)
                assertEquals(ligneId, lnId)
            }
            .verifyComplete()
    }




    @Test
    fun `addToCart devrait échouer si la référence n'existe pas`() {
        val email = "employe@test.fr"
        val cip = 3400123456789L
        val quantite = 10

        every { referenceRepository.findReferenceByCip(cip) } returns Mono.empty()

        val result = service.addToCart(email, cip, quantite)

        StepVerifier.create(result)
            .expectError(ReferenceNotFoundException::class.java)
            .verify()
    }

    // ========== Tests pour setCommandeType() ==========

    @Test
    fun `setCommandeType devrait mettre à jour le type de commande`() {
        val commandeId = 1L
        val email = "employe@test.fr"
        val nomType = "Commande Hebdomadaire"

        every {
            commandeRepository.updateCommandeType(commandeId, email, nomType)
        } returns Mono.just(Unit)

        val result = service.setCommandeType(commandeId, email, nomType)

        StepVerifier.create(result)
            .expectNext(Unit)
            .verifyComplete()
    }

    @Test
    fun `setCommandeType devrait échouer si la commande n'existe pas`() {
        val commandeId = 1L
        val email = "employe@test.fr"
        val nomType = "Commande Hebdomadaire"

        every {
            commandeRepository.updateCommandeType(commandeId, email, nomType)
        } returns Mono.empty()

        val result = service.setCommandeType(commandeId, email, nomType)

        StepVerifier.create(result)
            .expectError(CommandeNotFoundException::class.java)
            .verify()
    }





    @Test
    fun `fillPanierFromCommandeType devrait échouer si la commande n'existe pas`() {
        val email = "employe@test.fr"
        val commandeTypeId = 2L

        every {
            commandeRepository.findDetailByIdAndEmployeEmail(commandeTypeId, email)
        } returns Mono.empty()

        val result = service.fillPanierFromCommandeType(email, commandeTypeId)

        StepVerifier.create(result)
            .expectError(CommandeNotFoundException::class.java)
            .verify()
    }

    // ========== Tests pour validatePanier() ==========

    @Test
    fun `validatePanier devrait valider un panier avec stock suffisant`() {
        val email = "employe@test.fr"
        val commandeId = 1L
        val ligneId = 10L
        val cip = 3400123456789L

        val ligne = LigneWithReference(
            idLigneCommande = ligneId,
            quantite = 10,
            prixDAchat = 12.99,
            referenceCip = cip,
            referenceLibelle = "Doliprane 1000mg",
            referenceStockPhysique = 100
        )

        val panier = CommandeWithLignesAndReferences(
            nCommande = commandeId,
            lignes = listOf(ligne)
        )

        every {
            commandeRepository.findPanierWithLignesAndReferences(email)
        } returns Mono.just(panier)
        every {
            referenceRepository.decreaseStockLogique(cip, 10)
        } returns Mono.just(1)
        every {
            ligneCommandeRepository.updateLivrableByLigneId(ligneId, 10)
        } returns Mono.just(Unit)
        every {
            livraisonRepository.createLivraison(any(), any())
        } returns Mono.just(1L)
        every {
            commandeRepository.updateCommandeEtat(commandeId, "EN_COURS")
        } returns Mono.just(Unit)

        val result = service.validatePanier(email)

        StepVerifier.create(result)
            .assertNext { validationResult ->
                assertEquals(commandeId, validationResult.nCommande)
                assertEquals("EN_COURS", validationResult.etat)
                assertEquals(1, validationResult.lignesValidees.size)
                assertEquals(LigneValidationStatus.COMPLETE, validationResult.lignesValidees[0].statut)
                assertEquals(10, validationResult.lignesValidees[0].quantiteLivrable)
                assertTrue(validationResult.warnings.isEmpty())
            }
            .verifyComplete()

        verify { referenceRepository.decreaseStockLogique(cip, 10) }
        verify { ligneCommandeRepository.updateLivrableByLigneId(ligneId, 10) }
        verify { commandeRepository.updateCommandeEtat(commandeId, "EN_COURS") }
    }

    @Test
    fun `validatePanier devrait gérer une livraison partielle`() {
        val email = "employe@test.fr"
        val commandeId = 1L
        val ligneId = 10L
        val cip = 3400123456789L

        val ligne = LigneWithReference(
            idLigneCommande = ligneId,
            quantite = 100,
            prixDAchat = 12.99,
            referenceCip = cip,
            referenceLibelle = "Doliprane 1000mg",
            referenceStockPhysique = 50
        )

        val panier = CommandeWithLignesAndReferences(
            nCommande = commandeId,
            lignes = listOf(ligne)
        )

        every {
            commandeRepository.findPanierWithLignesAndReferences(email)
        } returns Mono.just(panier)
        every {
            referenceRepository.decreaseStockLogique(cip, 100)
        } returns Mono.just(1)
        every {
            ligneCommandeRepository.updateLivrableByLigneId(ligneId, 50)
        } returns Mono.just(Unit)
        every {
            livraisonRepository.createLivraison(any(), any())
        } returns Mono.just(1L)
        every {
            commandeRepository.updateCommandeEtat(commandeId, "EN_COURS")
        } returns Mono.just(Unit)

        val result = service.validatePanier(email)

        StepVerifier.create(result)
            .assertNext { validationResult ->
                assertEquals(LigneValidationStatus.PARTIAL, validationResult.lignesValidees[0].statut)
                assertEquals(50, validationResult.lignesValidees[0].quantiteLivrable)
                assertEquals(1, validationResult.warnings.size)
                assertTrue(validationResult.warnings[0].contains("partielle"))
            }
            .verifyComplete()
    }

    @Test
    fun `validatePanier devrait gérer une rupture de stock`() {
        val email = "employe@test.fr"
        val commandeId = 1L
        val ligneId = 10L
        val cip = 3400123456789L

        val ligne = LigneWithReference(
            idLigneCommande = ligneId,
            quantite = 10,
            prixDAchat = 12.99,
            referenceCip = cip,
            referenceLibelle = "Doliprane 1000mg",
            referenceStockPhysique = 0
        )

        val panier = CommandeWithLignesAndReferences(
            nCommande = commandeId,
            lignes = listOf(ligne)
        )

        every {
            commandeRepository.findPanierWithLignesAndReferences(email)
        } returns Mono.just(panier)
        every {
            referenceRepository.decreaseStockLogique(cip, 10)
        } returns Mono.just(0)
        every {
            ligneCommandeRepository.updateLivrableByLigneId(ligneId, 0)
        } returns Mono.just(Unit)
        every {
            livraisonRepository.createLivraison(any(), any())
        } returns Mono.just(1L)
        every {
            commandeRepository.updateCommandeEtat(commandeId, "EN_COURS")
        } returns Mono.just(Unit)

        val result = service.validatePanier(email)

        StepVerifier.create(result)
            .assertNext { validationResult ->
                assertEquals(LigneValidationStatus.OUT_OF_STOCK, validationResult.lignesValidees[0].statut)
                assertEquals(0, validationResult.lignesValidees[0].quantiteLivrable)
                assertEquals(1, validationResult.warnings.size)
                assertTrue(validationResult.warnings[0].contains("rupture de stock"))
            }
            .verifyComplete()
    }

    @Test
    fun `validatePanier devrait échouer si le panier est vide`() {
        val email = "employe@test.fr"
        val commandeId = 1L

        val panierVide = CommandeWithLignesAndReferences(
            nCommande = commandeId,
            lignes = emptyList()
        )

        every {
            commandeRepository.findPanierWithLignesAndReferences(email)
        } returns Mono.just(panierVide)

        val result = service.validatePanier(email)

        StepVerifier.create(result)
            .expectErrorMatches { error ->
                error is InvalidOperationException &&
                        error.message == "Le panier est vide"
            }
            .verify()
    }

    @Test
    fun `validatePanier devrait échouer si aucun panier trouvé`() {
        val email = "employe@test.fr"

        every {
            commandeRepository.findPanierWithLignesAndReferences(email)
        } returns Mono.empty()

        val result = service.validatePanier(email)

        StepVerifier.create(result)
            .expectError(CommandeNotFoundException::class.java)
            .verify()
    }

    @Test
    fun `validatePanier devrait gérer plusieurs lignes avec différents statuts`() {
        val email = "employe@test.fr"
        val commandeId = 1L

        val ligne1 = LigneWithReference(
            idLigneCommande = 10L,
            quantite = 10,
            prixDAchat = 12.99,
            referenceCip = 3400111111111L,
            referenceLibelle = "Produit 1",
            referenceStockPhysique = 100
        )

        val ligne2 = LigneWithReference(
            idLigneCommande = 11L,
            quantite = 100,
            prixDAchat = 8.99,
            referenceCip = 3400222222222L,
            referenceLibelle = "Produit 2",
            referenceStockPhysique = 50
        )

        val ligne3 = LigneWithReference(
            idLigneCommande = 12L,
            quantite = 10,
            prixDAchat = 15.99,
            referenceCip = 3400333333333L,
            referenceLibelle = "Produit 3",
            referenceStockPhysique = 0
        )

        val panier = CommandeWithLignesAndReferences(
            nCommande = commandeId,
            lignes = listOf(ligne1, ligne2, ligne3)
        )

        every {
            commandeRepository.findPanierWithLignesAndReferences(email)
        } returns Mono.just(panier)

        every { referenceRepository.decreaseStockLogique(3400111111111L, 10) } returns Mono.just(1)
        every { referenceRepository.decreaseStockLogique(3400222222222L, 100) } returns Mono.just(1)
        every { referenceRepository.decreaseStockLogique(3400333333333L, 10) } returns Mono.just(0)

        every { ligneCommandeRepository.updateLivrableByLigneId(10L, 10) } returns Mono.just(Unit)
        every { ligneCommandeRepository.updateLivrableByLigneId(11L, 50) } returns Mono.just(Unit)
        every { ligneCommandeRepository.updateLivrableByLigneId(12L, 0) } returns Mono.just(Unit)

        every { livraisonRepository.createLivraison(any(), any()) } returns Mono.just(1L)
        every { commandeRepository.updateCommandeEtat(commandeId, "EN_COURS") } returns Mono.just(Unit)

        val result = service.validatePanier(email)

        StepVerifier.create(result)
            .assertNext { validationResult ->
                assertEquals(3, validationResult.lignesValidees.size)

                assertEquals(LigneValidationStatus.COMPLETE, validationResult.lignesValidees[0].statut)
                assertEquals(LigneValidationStatus.PARTIAL, validationResult.lignesValidees[1].statut)
                assertEquals(LigneValidationStatus.OUT_OF_STOCK, validationResult.lignesValidees[2].statut)

                assertEquals(2, validationResult.warnings.size)
            }
            .verifyComplete()
    }
}
