package fr.uga.miage.m1.adapters.out.jpa


import fr.uga.miage.m1.models.CommandeEntity
import fr.uga.miage.m1.models.LigneCommandeEntity
import fr.uga.miage.m1.models.ReferenceEntity
import io.mockk.*
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.DisplayName
import reactor.core.publisher.Mono
import reactor.test.StepVerifier
import kotlin.test.assertEquals

@DisplayName("Tests pour LigneCommandeRepositoryAdapter")
class LigneCommandeRepositoryAdapterTest {

    private lateinit var jpaLigneCommandeRepository: JpaLigneCommandeRepository
    private lateinit var jpaCommandeRepository: JpaCommandeRepository
    private lateinit var jpaReferenceRepository: JpaReferenceRepository
    private lateinit var adapter: LigneCommandeRepositoryAdapter

    @BeforeEach
    fun setup() {
        jpaLigneCommandeRepository = mockk()
        jpaCommandeRepository = mockk()
        jpaReferenceRepository = mockk()
        adapter = LigneCommandeRepositoryAdapter(
            jpaLigneCommandeRepository,
            jpaCommandeRepository,
            jpaReferenceRepository
        )
    }

    @AfterEach
    fun tearDown() {
        clearAllMocks()
    }

    // ========== Tests pour findByCommandeIdAndCip ==========

    @Test
    fun `findByCommandeIdAndCip devrait retourner LigneCommandeSimple quand trouvée`() {
        val commandeId = 1L
        val cip = 12345L

        val ligneEntity = mockk<LigneCommandeEntity>(relaxed = true) {
            every { idLigneCommande } returns 10L
            every { quantite } returns 50
            every { prixDAchat } returns 25.5
            every { livrable } returns 30
        }

        every { jpaLigneCommandeRepository.findByCommandeIdAndCip(commandeId, cip) } returns Mono.just(ligneEntity)

        val result = adapter.findByCommandeIdAndCip(commandeId, cip)

        StepVerifier.create(result)
            .assertNext { ligne ->
                assertEquals(10L, ligne.idLigneCommande)
                assertEquals(50, ligne.quantite)
                assertEquals(25.5, ligne.prixDAchat)
                assertEquals(30, ligne.livrable)
            }
            .verifyComplete()

        verify { jpaLigneCommandeRepository.findByCommandeIdAndCip(commandeId, cip) }
    }

    @Test
    fun `findByCommandeIdAndCip devrait retourner empty quand non trouvée`() {
        val commandeId = 1L
        val cip = 99999L

        every { jpaLigneCommandeRepository.findByCommandeIdAndCip(commandeId, cip) } returns Mono.empty()

        val result = adapter.findByCommandeIdAndCip(commandeId, cip)

        StepVerifier.create(result)
            .expectNextCount(0)
            .verifyComplete()
    }

    @Test
    fun `findByCommandeIdAndCip devrait propager l'erreur du repository`() {
        val commandeId = 1L
        val cip = 12345L

        every { jpaLigneCommandeRepository.findByCommandeIdAndCip(commandeId, cip) } returns
                Mono.error(RuntimeException("Database error"))

        val result = adapter.findByCommandeIdAndCip(commandeId, cip)

        StepVerifier.create(result)
            .expectError(RuntimeException::class.java)
            .verify()
    }

    // ========== Tests pour updateQuantite ==========

    @Test
    fun `updateQuantite devrait mettre à jour la quantité avec succès`() {
        val idLigneCommande = 5L
        val nouvelleQuantite = 100

        val ligneExistante = mockk<LigneCommandeEntity>(relaxed = true) {
            every { copy(quantite = nouvelleQuantite) } returns this
        }

        every { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(idLigneCommande) } returns Mono.just(ligneExistante)
        every { jpaLigneCommandeRepository.save(any<LigneCommandeEntity>()) } returns Mono.just(ligneExistante)

        val result = adapter.updateQuantite(idLigneCommande, nouvelleQuantite)

        StepVerifier.create(result)
            .expectNext(Unit)
            .verifyComplete()

        verify { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(idLigneCommande) }
        verify { ligneExistante.copy(quantite = nouvelleQuantite) }
        verify { jpaLigneCommandeRepository.save(any<LigneCommandeEntity>()) }
    }



    @Test
    fun `updateQuantite devrait propager l'erreur de save`() {
        val idLigneCommande = 5L
        val nouvelleQuantite = 100

        val ligneExistante = mockk<LigneCommandeEntity>(relaxed = true) {
            every { copy(quantite = nouvelleQuantite) } returns this
        }

        every { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(idLigneCommande) } returns Mono.just(ligneExistante)
        every { jpaLigneCommandeRepository.save(any<LigneCommandeEntity>()) } returns Mono.error(RuntimeException("Save error"))

        val result = adapter.updateQuantite(idLigneCommande, nouvelleQuantite)

        StepVerifier.create(result)
            .expectError(RuntimeException::class.java)
            .verify()
    }

    // ========== Tests pour createLigneCommande ==========

    @Test
    fun `createLigneCommande devrait créer une nouvelle ligne avec succès`() {
        val commandeId = 1L
        val cip = 12345L
        val quantite = 50
        val prixAchat = 15.75
        val maxId = 10L

        val commande = mockk<CommandeEntity>(relaxed = true)
        val reference = mockk<ReferenceEntity>(relaxed = true)
        val nouvelleLigne = mockk<LigneCommandeEntity>(relaxed = true) {
            every { idLigneCommande } returns 11L
        }

        every { jpaLigneCommandeRepository.findMaxId() } returns Mono.just(maxId)
        every { jpaCommandeRepository.findById<CommandeEntity>(commandeId) } returns Mono.just(commande)
        every { jpaReferenceRepository.findById<ReferenceEntity>(cip) } returns Mono.just(reference)
        every { jpaLigneCommandeRepository.save(any<LigneCommandeEntity>()) } returns Mono.just(nouvelleLigne)

        val result = adapter.createLigneCommande(commandeId, cip, quantite, prixAchat)

        StepVerifier.create(result)
            .expectNext(11L)
            .verifyComplete()

        verify { jpaLigneCommandeRepository.findMaxId() }
        verify { jpaCommandeRepository.findById<CommandeEntity>(commandeId) }
        verify { jpaReferenceRepository.findById<ReferenceEntity>(cip) }
        verify { jpaLigneCommandeRepository.save(any<LigneCommandeEntity>()) }
    }

    @Test
    fun `createLigneCommande devrait utiliser maxId + 1 comme nouvel ID`() {
        val commandeId = 1L
        val cip = 12345L
        val quantite = 50
        val prixAchat = 15.75
        val maxId = 42L

        val commande = mockk<CommandeEntity>(relaxed = true)
        val reference = mockk<ReferenceEntity>(relaxed = true)
        val nouvelleLigne = mockk<LigneCommandeEntity>(relaxed = true) {
            every { idLigneCommande } returns 43L
        }

        every { jpaLigneCommandeRepository.findMaxId() } returns Mono.just(maxId)
        every { jpaCommandeRepository.findById<CommandeEntity>(commandeId) } returns Mono.just(commande)
        every { jpaReferenceRepository.findById<ReferenceEntity>(cip) } returns Mono.just(reference)

        val ligneSlot = slot<LigneCommandeEntity>()
        every { jpaLigneCommandeRepository.save(capture(ligneSlot)) } returns Mono.just(nouvelleLigne)

        val result = adapter.createLigneCommande(commandeId, cip, quantite, prixAchat)

        StepVerifier.create(result)
            .expectNext(43L)
            .verifyComplete()

        assertEquals(43L, ligneSlot.captured.idLigneCommande)
        assertEquals(quantite, ligneSlot.captured.quantite)
        assertEquals(prixAchat, ligneSlot.captured.prixDAchat)
        assertEquals(0, ligneSlot.captured.livrable)
    }


    @Test
    fun `createLigneCommande devrait échouer si référence non trouvée`() {
        val commandeId = 1L
        val cip = 99999L
        val quantite = 50
        val prixAchat = 15.75
        val maxId = 10L

        val commande = mockk<CommandeEntity>(relaxed = true)

        every { jpaLigneCommandeRepository.findMaxId() } returns Mono.just(maxId)
        every { jpaCommandeRepository.findById<CommandeEntity>(commandeId) } returns Mono.just(commande)
        every { jpaReferenceRepository.findById<ReferenceEntity>(cip) } returns Mono.empty()

        val result = adapter.createLigneCommande(commandeId, cip, quantite, prixAchat)

        StepVerifier.create(result)
            .expectNextCount(0)
            .verifyComplete()

        verify(exactly = 0) { jpaLigneCommandeRepository.save(any<LigneCommandeEntity>()) }
    }

    @Test
    fun `createLigneCommande devrait échouer si findMaxId échoue`() {
        val commandeId = 1L
        val cip = 12345L
        val quantite = 50
        val prixAchat = 15.75

        every { jpaLigneCommandeRepository.findMaxId() } returns Mono.error(RuntimeException("Max ID error"))

        val result = adapter.createLigneCommande(commandeId, cip, quantite, prixAchat)

        StepVerifier.create(result)
            .expectError(RuntimeException::class.java)
            .verify()
    }

    // ========== Tests pour updateLigneQuantiteByIdAndEmployeEmail ==========

    @Test
    fun `updateLigneQuantiteByIdAndEmployeEmail devrait retourner Unit quand mise à jour réussie`() {
        val ligneId = 5L
        val employeEmail = "employe@example.com"
        val quantite = 75

        every { jpaLigneCommandeRepository.updateQuantiteByIdAndEmployeEmail(ligneId, employeEmail, quantite) } returns
                Mono.just(1)

        val result = adapter.updateLigneQuantiteByIdAndEmployeEmail(ligneId, employeEmail, quantite)

        StepVerifier.create(result)
            .expectNext(Unit)
            .verifyComplete()

        verify { jpaLigneCommandeRepository.updateQuantiteByIdAndEmployeEmail(ligneId, employeEmail, quantite) }
    }

    @Test
    fun `updateLigneQuantiteByIdAndEmployeEmail devrait retourner empty quand aucune ligne affectée`() {
        val ligneId = 5L
        val employeEmail = "employe@example.com"
        val quantite = 75

        every { jpaLigneCommandeRepository.updateQuantiteByIdAndEmployeEmail(ligneId, employeEmail, quantite) } returns
                Mono.just(0)

        val result = adapter.updateLigneQuantiteByIdAndEmployeEmail(ligneId, employeEmail, quantite)

        StepVerifier.create(result)
            .expectNextCount(0)
            .verifyComplete()
    }

    @Test
    fun `updateLigneQuantiteByIdAndEmployeEmail devrait propager l'erreur`() {
        val ligneId = 5L
        val employeEmail = "employe@example.com"
        val quantite = 75

        every { jpaLigneCommandeRepository.updateQuantiteByIdAndEmployeEmail(ligneId, employeEmail, quantite) } returns
                Mono.error(RuntimeException("Update error"))

        val result = adapter.updateLigneQuantiteByIdAndEmployeEmail(ligneId, employeEmail, quantite)

        StepVerifier.create(result)
            .expectError(RuntimeException::class.java)
            .verify()
    }

    // ========== Tests pour deleteLigneByIdAndEmployeEmail ==========

    @Test
    fun `deleteLigneByIdAndEmployeEmail devrait retourner Unit quand suppression réussie`() {
        val ligneId = 5L
        val employeEmail = "employe@example.com"

        every { jpaLigneCommandeRepository.deleteByIdAndEmployeEmail(ligneId, employeEmail) } returns
                Mono.just(1)

        val result = adapter.deleteLigneByIdAndEmployeEmail(ligneId, employeEmail)

        StepVerifier.create(result)
            .expectNext(Unit)
            .verifyComplete()

        verify { jpaLigneCommandeRepository.deleteByIdAndEmployeEmail(ligneId, employeEmail) }
    }

    @Test
    fun `deleteLigneByIdAndEmployeEmail devrait retourner empty quand aucune ligne supprimée`() {
        val ligneId = 5L
        val employeEmail = "employe@example.com"

        every { jpaLigneCommandeRepository.deleteByIdAndEmployeEmail(ligneId, employeEmail) } returns
                Mono.just(0)

        val result = adapter.deleteLigneByIdAndEmployeEmail(ligneId, employeEmail)

        StepVerifier.create(result)
            .expectNextCount(0)
            .verifyComplete()
    }

    @Test
    fun `deleteLigneByIdAndEmployeEmail devrait propager l'erreur`() {
        val ligneId = 5L
        val employeEmail = "employe@example.com"

        every { jpaLigneCommandeRepository.deleteByIdAndEmployeEmail(ligneId, employeEmail) } returns
                Mono.error(RuntimeException("Delete error"))

        val result = adapter.deleteLigneByIdAndEmployeEmail(ligneId, employeEmail)

        StepVerifier.create(result)
            .expectError(RuntimeException::class.java)
            .verify()
    }

    // ========== Tests pour upsertLigneCommande ==========




    @Test
    fun `upsertLigneCommande devrait échouer si upsert échoue`() {
        val commandeId = 1L
        val cip = 12345L
        val quantite = 100
        val prixAchat = 20.0

        every { jpaLigneCommandeRepository.upsertLigneCommande(commandeId, cip, quantite, prixAchat) } returns
                Mono.error(RuntimeException("Upsert error"))

        val result = adapter.upsertLigneCommande(commandeId, cip, quantite, prixAchat)

        StepVerifier.create(result)
            .expectError(RuntimeException::class.java)
            .verify()

        verify(exactly = 0) { jpaLigneCommandeRepository.findByCommandeIdAndCip(any(), any()) }
    }



    // ========== Tests pour updateLivrableByLigneId ==========

    @Test
    fun `updateLivrableByLigneId devrait retourner Unit quand mise à jour réussie`() {
        val ligneId = 10L
        val livrable = 25

        every { jpaLigneCommandeRepository.updateLivrable(ligneId, livrable) } returns Mono.just(1)

        val result = adapter.updateLivrableByLigneId(ligneId, livrable)

        StepVerifier.create(result)
            .expectNext(Unit)
            .verifyComplete()

        verify { jpaLigneCommandeRepository.updateLivrable(ligneId, livrable) }
    }

    @Test
    fun `updateLivrableByLigneId devrait retourner empty quand aucune ligne affectée`() {
        val ligneId = 10L
        val livrable = 25

        every { jpaLigneCommandeRepository.updateLivrable(ligneId, livrable) } returns Mono.just(0)

        val result = adapter.updateLivrableByLigneId(ligneId, livrable)

        StepVerifier.create(result)
            .expectNextCount(0)
            .verifyComplete()
    }

    @Test
    fun `updateLivrableByLigneId devrait propager l'erreur`() {
        val ligneId = 10L
        val livrable = 25

        every { jpaLigneCommandeRepository.updateLivrable(ligneId, livrable) } returns
                Mono.error(RuntimeException("Update livrable error"))

        val result = adapter.updateLivrableByLigneId(ligneId, livrable)

        StepVerifier.create(result)
            .expectError(RuntimeException::class.java)
            .verify()
    }

    @Test
    fun `updateLivrableByLigneId devrait gérer livrable à 0`() {
        val ligneId = 10L
        val livrable = 0

        every { jpaLigneCommandeRepository.updateLivrable(ligneId, livrable) } returns Mono.just(1)

        val result = adapter.updateLivrableByLigneId(ligneId, livrable)

        StepVerifier.create(result)
            .expectNext(Unit)
            .verifyComplete()
    }

    @Test
    fun `updateQuantite devrait gérer quantité à 0`() {
        val idLigneCommande = 5L
        val nouvelleQuantite = 0

        val ligneExistante = mockk<LigneCommandeEntity>(relaxed = true) {
            every { copy(quantite = nouvelleQuantite) } returns this
        }

        every { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(idLigneCommande) } returns Mono.just(ligneExistante)
        every { jpaLigneCommandeRepository.save(any<LigneCommandeEntity>()) } returns Mono.just(ligneExistante)

        val result = adapter.updateQuantite(idLigneCommande, nouvelleQuantite)

        StepVerifier.create(result)
            .expectNext(Unit)
            .verifyComplete()
    }
}
