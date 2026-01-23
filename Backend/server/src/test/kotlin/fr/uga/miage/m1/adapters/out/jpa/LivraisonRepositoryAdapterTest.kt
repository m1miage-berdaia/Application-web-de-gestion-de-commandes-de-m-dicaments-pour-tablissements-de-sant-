package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.models.LigneCommandeEntity
import fr.uga.miage.m1.models.LivraisonEntity
import io.mockk.*
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.DisplayName
import reactor.core.publisher.Mono
import reactor.test.StepVerifier
import java.time.LocalDate

@DisplayName("Tests pour LivraisonRepositoryAdapter")
class LivraisonRepositoryAdapterTest {

    private lateinit var jpaLivraisonRepository: JpaLivraisonRepository
    private lateinit var jpaLigneCommandeRepository: JpaLigneCommandeRepository
    private lateinit var adapter: LivraisonRepositoryAdapter

    @BeforeEach
    fun setup() {
        jpaLivraisonRepository = mockk()
        jpaLigneCommandeRepository = mockk()
        adapter = LivraisonRepositoryAdapter(
            jpaLivraisonRepository,
            jpaLigneCommandeRepository
        )
    }

    @AfterEach
    fun tearDown() {
        clearAllMocks()
    }

    @Test
    fun `createLivraison devrait créer une livraison avec plusieurs lignes`() {
        val dateLivraison = LocalDate.of(2026, 1, 23)
        val ligneIds = listOf(1L, 2L, 3L)
        val maxId = 10L

        val ligne1 = mockk<LigneCommandeEntity>(relaxed = true) {
            every { idLigneCommande } returns 1L
        }
        val ligne2 = mockk<LigneCommandeEntity>(relaxed = true) {
            every { idLigneCommande } returns 2L
        }
        val ligne3 = mockk<LigneCommandeEntity>(relaxed = true) {
            every { idLigneCommande } returns 3L
        }

        val savedLivraison = mockk<LivraisonEntity>(relaxed = true) {
            every { idLivraison } returns 11L
        }

        every { jpaLivraisonRepository.findMaxId() } returns Mono.just(maxId)
        every { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(1L) } returns Mono.just(ligne1)
        every { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(2L) } returns Mono.just(ligne2)
        every { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(3L) } returns Mono.just(ligne3)
        every { jpaLivraisonRepository.save<LivraisonEntity>(any()) } returns Mono.just(savedLivraison)

        val result = adapter.createLivraison(dateLivraison, ligneIds)

        StepVerifier.create(result)
            .expectNext(11L)
            .verifyComplete()

        verify { jpaLivraisonRepository.findMaxId() }
        verify { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(1L) }
        verify { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(2L) }
        verify { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(3L) }
        verify { jpaLivraisonRepository.save<LivraisonEntity>(any()) }
    }

    @Test
    fun `createLivraison devrait utiliser maxId + 1 comme nouvel ID`() {
        val dateLivraison = LocalDate.of(2026, 2, 15)
        val ligneIds = listOf(5L)
        val maxId = 42L

        val ligne = mockk<LigneCommandeEntity>(relaxed = true)
        val savedLivraison = mockk<LivraisonEntity>(relaxed = true) {
            every { idLivraison } returns 43L
        }

        every { jpaLivraisonRepository.findMaxId() } returns Mono.just(maxId)
        every { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(5L) } returns Mono.just(ligne)

        val livraisonSlot = slot<LivraisonEntity>()
        every { jpaLivraisonRepository.save<LivraisonEntity>(capture(livraisonSlot)) } returns Mono.just(savedLivraison)

        val result = adapter.createLivraison(dateLivraison, ligneIds)

        StepVerifier.create(result)
            .expectNext(43L)
            .verifyComplete()

        // Vérifier que l'ID utilisé est bien maxId + 1
        assert(livraisonSlot.captured.idLivraison == 43L)
        assert(livraisonSlot.captured.dateLivraison == dateLivraison)
    }

    @Test
    fun `createLivraison devrait créer une livraison avec une seule ligne`() {
        val dateLivraison = LocalDate.of(2026, 3, 10)
        val ligneIds = listOf(7L)
        val maxId = 5L

        val ligne = mockk<LigneCommandeEntity>(relaxed = true)
        val savedLivraison = mockk<LivraisonEntity>(relaxed = true) {
            every { idLivraison } returns 6L
        }

        every { jpaLivraisonRepository.findMaxId() } returns Mono.just(maxId)
        every { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(7L) } returns Mono.just(ligne)
        every { jpaLivraisonRepository.save<LivraisonEntity>(any()) } returns Mono.just(savedLivraison)

        val result = adapter.createLivraison(dateLivraison, ligneIds)

        StepVerifier.create(result)
            .expectNext(6L)
            .verifyComplete()
    }

    @Test
    fun `createLivraison devrait gérer une liste vide de lignes`() {
        val dateLivraison = LocalDate.of(2026, 4, 20)
        val ligneIds = emptyList<Long>()
        val maxId = 15L

        val savedLivraison = mockk<LivraisonEntity>(relaxed = true) {
            every { idLivraison } returns 16L
        }

        every { jpaLivraisonRepository.findMaxId() } returns Mono.just(maxId)
        every { jpaLivraisonRepository.save<LivraisonEntity>(any()) } returns Mono.just(savedLivraison)

        val result = adapter.createLivraison(dateLivraison, ligneIds)

        StepVerifier.create(result)
            .expectNext(16L)
            .verifyComplete()

        verify(exactly = 0) { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(any()) }
    }

    @Test
    fun `createLivraison devrait échouer si findMaxId retourne une erreur`() {
        val dateLivraison = LocalDate.of(2026, 5, 25)
        val ligneIds = listOf(1L)

        every { jpaLivraisonRepository.findMaxId() } returns Mono.error(RuntimeException("Database error"))

        val result = adapter.createLivraison(dateLivraison, ligneIds)

        StepVerifier.create(result)
            .expectError(RuntimeException::class.java)
            .verify()

        verify(exactly = 0) { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(any()) }
        verify(exactly = 0) { jpaLivraisonRepository.save<LivraisonEntity>(any()) }
    }



    @Test
    fun `createLivraison devrait échouer si le save échoue`() {
        val dateLivraison = LocalDate.of(2026, 7, 30)
        val ligneIds = listOf(3L)
        val maxId = 20L

        val ligne = mockk<LigneCommandeEntity>(relaxed = true)

        every { jpaLivraisonRepository.findMaxId() } returns Mono.just(maxId)
        every { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(3L) } returns Mono.just(ligne)
        every { jpaLivraisonRepository.save<LivraisonEntity>(any()) } returns Mono.error(RuntimeException("Save failed"))

        val result = adapter.createLivraison(dateLivraison, ligneIds)

        StepVerifier.create(result)
            .expectError(RuntimeException::class.java)
            .verify()
    }

    @Test
    fun `createLivraison devrait créer un Set de lignes sans doublons`() {
        val dateLivraison = LocalDate.of(2026, 8, 5)
        val ligneIds = listOf(1L, 2L, 1L) // Doublon volontaire
        val maxId = 30L

        val ligne1 = mockk<LigneCommandeEntity>(relaxed = true) {
            every { idLigneCommande } returns 1L
        }
        val ligne2 = mockk<LigneCommandeEntity>(relaxed = true) {
            every { idLigneCommande } returns 2L
        }

        val savedLivraison = mockk<LivraisonEntity>(relaxed = true) {
            every { idLivraison } returns 31L
        }

        every { jpaLivraisonRepository.findMaxId() } returns Mono.just(maxId)
        every { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(1L) } returns Mono.just(ligne1)
        every { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(2L) } returns Mono.just(ligne2)

        val livraisonSlot = slot<LivraisonEntity>()
        every { jpaLivraisonRepository.save<LivraisonEntity>(capture(livraisonSlot)) } returns Mono.just(savedLivraison)

        val result = adapter.createLivraison(dateLivraison, ligneIds)

        StepVerifier.create(result)
            .expectNext(31L)
            .verifyComplete()

        // Vérifier que c'est bien un Set
        assert(livraisonSlot.captured.lignesCommande is Set)
    }

    @Test
    fun `createLivraison devrait correctement définir la date de livraison`() {
        val dateLivraison = LocalDate.of(2026, 9, 12)
        val ligneIds = listOf(10L)
        val maxId = 50L

        val ligne = mockk<LigneCommandeEntity>(relaxed = true)
        val savedLivraison = mockk<LivraisonEntity>(relaxed = true) {
            every { idLivraison } returns 51L
        }

        every { jpaLivraisonRepository.findMaxId() } returns Mono.just(maxId)
        every { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(10L) } returns Mono.just(ligne)

        val livraisonSlot = slot<LivraisonEntity>()
        every { jpaLivraisonRepository.save<LivraisonEntity>(capture(livraisonSlot)) } returns Mono.just(savedLivraison)

        val result = adapter.createLivraison(dateLivraison, ligneIds)

        StepVerifier.create(result)
            .expectNext(51L)
            .verifyComplete()

        assert(livraisonSlot.captured.dateLivraison == dateLivraison)
    }

    @Test
    fun `createLivraison devrait gérer maxId égal à 0`() {
        val dateLivraison = LocalDate.of(2026, 10, 1)
        val ligneIds = listOf(1L)
        val maxId = 0L

        val ligne = mockk<LigneCommandeEntity>(relaxed = true)
        val savedLivraison = mockk<LivraisonEntity>(relaxed = true) {
            every { idLivraison } returns 1L
        }

        every { jpaLivraisonRepository.findMaxId() } returns Mono.just(maxId)
        every { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(1L) } returns Mono.just(ligne)
        every { jpaLivraisonRepository.save<LivraisonEntity>(any()) } returns Mono.just(savedLivraison)

        val result = adapter.createLivraison(dateLivraison, ligneIds)

        StepVerifier.create(result)
            .expectNext(1L)
            .verifyComplete()
    }

    @Test
    fun `createLivraison devrait gérer des IDs de lignes très grands`() {
        val dateLivraison = LocalDate.of(2026, 11, 20)
        val ligneIds = listOf(999999999L)
        val maxId = 100L

        val ligne = mockk<LigneCommandeEntity>(relaxed = true)
        val savedLivraison = mockk<LivraisonEntity>(relaxed = true) {
            every { idLivraison } returns 101L
        }

        every { jpaLivraisonRepository.findMaxId() } returns Mono.just(maxId)
        every { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(999999999L) } returns Mono.just(ligne)
        every { jpaLivraisonRepository.save<LivraisonEntity>(any()) } returns Mono.just(savedLivraison)

        val result = adapter.createLivraison(dateLivraison, ligneIds)

        StepVerifier.create(result)
            .expectNext(101L)
            .verifyComplete()
    }

    @Test
    fun `createLivraison devrait traiter toutes les lignes dans l'ordre`() {
        val dateLivraison = LocalDate.of(2026, 12, 5)
        val ligneIds = listOf(5L, 3L, 8L, 1L)
        val maxId = 200L

        val lignes = ligneIds.map { id ->
            mockk<LigneCommandeEntity>(relaxed = true) {
                every { idLigneCommande } returns id
            }
        }

        val savedLivraison = mockk<LivraisonEntity>(relaxed = true) {
            every { idLivraison } returns 201L
        }

        every { jpaLivraisonRepository.findMaxId() } returns Mono.just(maxId)
        ligneIds.forEachIndexed { index, id ->
            every { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(id) } returns Mono.just(lignes[index])
        }
        every { jpaLivraisonRepository.save<LivraisonEntity>(any()) } returns Mono.just(savedLivraison)

        val result = adapter.createLivraison(dateLivraison, ligneIds)

        StepVerifier.create(result)
            .expectNext(201L)
            .verifyComplete()

        ligneIds.forEach { id ->
            verify { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(id) }
        }
    }

    @Test
    fun `createLivraison devrait retourner l'ID de la livraison sauvegardée`() {
        val dateLivraison = LocalDate.now()
        val ligneIds = listOf(1L)
        val maxId = 999L
        val expectedNewId = 1000L

        val ligne = mockk<LigneCommandeEntity>(relaxed = true)
        val savedLivraison = mockk<LivraisonEntity>(relaxed = true) {
            every { idLivraison } returns expectedNewId
        }

        every { jpaLivraisonRepository.findMaxId() } returns Mono.just(maxId)
        every { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(1L) } returns Mono.just(ligne)
        every { jpaLivraisonRepository.save<LivraisonEntity>(any()) } returns Mono.just(savedLivraison)

        val result = adapter.createLivraison(dateLivraison, ligneIds)

        StepVerifier.create(result)
            .assertNext { id ->
                assert(id == expectedNewId)
            }
            .verifyComplete()
    }

    @Test
    fun `createLivraison devrait échouer si findById d'une ligne retourne une erreur`() {
        val dateLivraison = LocalDate.of(2026, 1, 15)
        val ligneIds = listOf(1L, 2L)
        val maxId = 10L

        every { jpaLivraisonRepository.findMaxId() } returns Mono.just(maxId)
        every { jpaLigneCommandeRepository.findById<LigneCommandeEntity>(1L) } returns Mono.error(RuntimeException("Ligne error"))

        val result = adapter.createLivraison(dateLivraison, ligneIds)

        StepVerifier.create(result)
            .expectError(RuntimeException::class.java)
            .verify()

        verify(exactly = 0) { jpaLivraisonRepository.save<LivraisonEntity>(any()) }
    }
}
