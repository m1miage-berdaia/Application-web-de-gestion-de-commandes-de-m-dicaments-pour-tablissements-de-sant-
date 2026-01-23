package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.common.Constants
import fr.uga.miage.m1.domain.models.*
import fr.uga.miage.m1.exeptions.rest.EmployeNotFoundException
import fr.uga.miage.m1.mappers.CommandeMapper
import fr.uga.miage.m1.models.CommandeEntity
import fr.uga.miage.m1.models.EmployeEntity
import fr.uga.miage.m1.models.LigneCommandeEntity
import fr.uga.miage.m1.models.ReferenceEntity
import fr.uga.miage.m1.models.enums.EtatCommande
import io.mockk.*
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.DisplayName
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono
import reactor.test.StepVerifier
import java.time.LocalDate
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@DisplayName("Tests pour CommandeRepositoryAdapter")
class CommandeRepositoryAdapterTest {

    private lateinit var jpaCommandeRepository: JpaCommandeRepository
    private lateinit var jpaEmployeRepository: JpaEmployeRepository
    private lateinit var commandeMapper: CommandeMapper
    private lateinit var adapter: CommandeRepositoryAdapter

    @BeforeEach
    fun setup() {
        jpaCommandeRepository = mockk()
        jpaEmployeRepository = mockk()
        commandeMapper = mockk()
        adapter = CommandeRepositoryAdapter(
            jpaCommandeRepository,
            jpaEmployeRepository,
            commandeMapper
        )
    }

    @AfterEach
    fun tearDown() {
        clearAllMocks()
    }

    // ========== Tests pour findByEmployeEmail ==========

    @Test
    fun `findByEmployeEmail devrait retourner une page de commandes`() {
        val email = "employe@example.com"
        val pageable: Pageable = PageRequest.of(0, 10)
        val typeOnly = false

        val entity1 = mockk<CommandeEntity>(relaxed = true)
        val entity2 = mockk<CommandeEntity>(relaxed = true)
        val commande1 = mockk<Commande>(relaxed = true)
        val commande2 = mockk<Commande>(relaxed = true)

        every { jpaCommandeRepository.findByEmployeEmailFiltered(email, typeOnly) } returns
                Flux.just(entity1, entity2)
        every { jpaCommandeRepository.countByEmployeEmailFiltered(email, typeOnly) } returns
                Mono.just(2L)
        every { with(commandeMapper) { entity1.toDomain() } } returns commande1
        every { with(commandeMapper) { entity2.toDomain() } } returns commande2

        val result = adapter.findByEmployeEmail(email, pageable, typeOnly)

        StepVerifier.create(result)
            .assertNext { page ->
                assertEquals(2, page.totalElements)
                assertEquals(2, page.content.size)
            }
            .verifyComplete()

        verify { jpaCommandeRepository.findByEmployeEmailFiltered(email, typeOnly) }
        verify { jpaCommandeRepository.countByEmployeEmailFiltered(email, typeOnly) }
    }

    @Test
    fun `findByEmployeEmail devrait retourner page vide si aucune commande`() {
        val email = "employe@example.com"
        val pageable: Pageable = PageRequest.of(0, 10)
        val typeOnly = true

        every { jpaCommandeRepository.findByEmployeEmailFiltered(email, typeOnly) } returns Flux.empty()
        every { jpaCommandeRepository.countByEmployeEmailFiltered(email, typeOnly) } returns Mono.just(0L)

        val result = adapter.findByEmployeEmail(email, pageable, typeOnly)

        StepVerifier.create(result)
            .assertNext { page ->
                assertEquals(0, page.totalElements)
                assertEquals(0, page.content.size)
            }
            .verifyComplete()
    }

    @Test
    fun `findByEmployeEmail devrait filtrer avec typeOnly true`() {
        val email = "employe@example.com"
        val pageable: Pageable = PageRequest.of(0, 10)
        val typeOnly = true

        every { jpaCommandeRepository.findByEmployeEmailFiltered(email, typeOnly) } returns Flux.empty()
        every { jpaCommandeRepository.countByEmployeEmailFiltered(email, typeOnly) } returns Mono.just(0L)

        adapter.findByEmployeEmail(email, pageable, typeOnly).block()

        verify { jpaCommandeRepository.findByEmployeEmailFiltered(email, true) }
        verify { jpaCommandeRepository.countByEmployeEmailFiltered(email, true) }
    }

    // ========== Tests pour findDetailByIdAndEmployeEmail ==========

    @Test
    fun `findDetailByIdAndEmployeEmail devrait retourner les détails de la commande`() {
        val commandeId = 1L
        val email = "employe@example.com"

        val entity = mockk<CommandeEntity>(relaxed = true)
        val detail = mockk<CommandeDetail>(relaxed = true)

        every { jpaCommandeRepository.findDetailByIdAndEmployeEmail(commandeId, email) } returns
                Mono.just(entity)
        every { with(commandeMapper) { entity.toDetailDomain() } } returns detail

        val result = adapter.findDetailByIdAndEmployeEmail(commandeId, email)

        StepVerifier.create(result)
            .expectNext(detail)
            .verifyComplete()

        verify { jpaCommandeRepository.findDetailByIdAndEmployeEmail(commandeId, email) }
        verify { with(commandeMapper) { entity.toDetailDomain() } }
    }

    @Test
    fun `findDetailByIdAndEmployeEmail devrait retourner empty si commande non trouvée`() {
        val commandeId = 999L
        val email = "employe@example.com"

        every { jpaCommandeRepository.findDetailByIdAndEmployeEmail(commandeId, email) } returns
                Mono.empty()

        val result = adapter.findDetailByIdAndEmployeEmail(commandeId, email)

        StepVerifier.create(result)
            .expectNextCount(0)
            .verifyComplete()

        verify(exactly = 0) { with(commandeMapper) { any<CommandeEntity>().toDetailDomain() } }
    }

    // ========== Tests pour findByEtablissementSiret ==========

    @Test
    fun `findByEtablissementSiret devrait retourner une page de commandes avec employés`() {
        val siret = 12345678901234L
        val pageable: Pageable = PageRequest.of(0, 10)

        val entity1 = mockk<CommandeEntity>(relaxed = true)
        val entity2 = mockk<CommandeEntity>(relaxed = true)
        val commande1 = mockk<CommandeWithEmploye>(relaxed = true)
        val commande2 = mockk<CommandeWithEmploye>(relaxed = true)

        every { jpaCommandeRepository.findByEtablissementSiret(siret) } returns
                Flux.just(entity1, entity2)
        every { jpaCommandeRepository.countByEtablissementSiret(siret) } returns Mono.just(2L)
        every { with(commandeMapper) { entity1.toWithEmployeDomain() } } returns commande1
        every { with(commandeMapper) { entity2.toWithEmployeDomain() } } returns commande2

        val result = adapter.findByEtablissementSiret(siret, pageable)

        StepVerifier.create(result)
            .assertNext { page ->
                assertEquals(2, page.totalElements)
                assertEquals(2, page.content.size)
            }
            .verifyComplete()

        verify { jpaCommandeRepository.findByEtablissementSiret(siret) }
        verify { jpaCommandeRepository.countByEtablissementSiret(siret) }
    }

    @Test
    fun `findByEtablissementSiret devrait retourner page vide si aucune commande`() {
        val siret = 99999999999999L
        val pageable: Pageable = PageRequest.of(0, 10)

        every { jpaCommandeRepository.findByEtablissementSiret(siret) } returns Flux.empty()
        every { jpaCommandeRepository.countByEtablissementSiret(siret) } returns Mono.just(0L)

        val result = adapter.findByEtablissementSiret(siret, pageable)

        StepVerifier.create(result)
            .assertNext { page ->
                assertEquals(0, page.totalElements)
            }
            .verifyComplete()
    }

    // ========== Tests pour findOrCreatePanierByEmployeEmail ==========


    @Test
    fun `findOrCreatePanierByEmployeEmail devrait créer nouveau panier si inexistant`() {
        val email = "employe@example.com"
        val employe = mockk<EmployeEntity>(relaxed = true)
        val maxId = 50L
        val newPanier = mockk<CommandeEntity>(relaxed = true) {
            every { nCommande } returns 51L
        }

        every { jpaCommandeRepository.findPanierByEmployeEmail(email) } returns Mono.empty()
        every { jpaEmployeRepository.findByEmail(email) } returns Mono.just(employe)
        every { jpaCommandeRepository.findMaxId() } returns Mono.just(maxId)
        every { jpaCommandeRepository.save(any<CommandeEntity>()) } returns Mono.just(newPanier)

        val result = adapter.findOrCreatePanierByEmployeEmail(email)

        StepVerifier.create(result)
            .assertNext { panierInfo ->
                assertEquals(51L, panierInfo.nCommande)
            }
            .verifyComplete()

        verify { jpaEmployeRepository.findByEmail(email) }
        verify { jpaCommandeRepository.findMaxId() }
        verify { jpaCommandeRepository.save(any<CommandeEntity>()) }
    }

    @Test
    fun `findOrCreatePanierByEmployeEmail devrait lever exception si employé non trouvé`() {
        val email = "inexistant@example.com"

        every { jpaCommandeRepository.findPanierByEmployeEmail(email) } returns Mono.empty()
        every { jpaEmployeRepository.findByEmail(email) } returns Mono.empty()

        val result = adapter.findOrCreatePanierByEmployeEmail(email)

        StepVerifier.create(result)
            .expectError(EmployeNotFoundException::class.java)
            .verify()

        verify(exactly = 0) { jpaCommandeRepository.save(any<CommandeEntity>()) }
    }

    @Test
    fun `findOrCreatePanierByEmployeEmail devrait créer panier avec constantes correctes`() {
        val email = "employe@example.com"
        val employe = mockk<EmployeEntity>(relaxed = true)
        val maxId = 10L

        every { jpaCommandeRepository.findPanierByEmployeEmail(email) } returns Mono.empty()
        every { jpaEmployeRepository.findByEmail(email) } returns Mono.just(employe)
        every { jpaCommandeRepository.findMaxId() } returns Mono.just(maxId)

        val panierSlot = slot<CommandeEntity>()
        every { jpaCommandeRepository.save(capture(panierSlot)) } returns
                Mono.just(mockk(relaxed = true) { every { nCommande } returns 11L })

        adapter.findOrCreatePanierByEmployeEmail(email).block()

        val savedPanier = panierSlot.captured
        assertEquals(11L, savedPanier.nCommande)
        assertEquals(Constants.Command.CART_DESCRIPTION, savedPanier.description)
        assertEquals(EtatCommande.PANIER, savedPanier.etat)
        assertEquals(null, savedPanier.nomType)
    }

    // ========== Tests pour updateCommandeType ==========

    @Test
    fun `updateCommandeType devrait mettre à jour le type avec succès`() {
        val commandeId = 1L
        val email = "employe@example.com"
        val nomType = "URGENTE"

        every { jpaCommandeRepository.updateNomType(commandeId, email, nomType) } returns
                Mono.just(1)

        val result = adapter.updateCommandeType(commandeId, email, nomType)

        StepVerifier.create(result)
            .expectNext(Unit)
            .verifyComplete()

        verify { jpaCommandeRepository.updateNomType(commandeId, email, nomType) }
    }

    @Test
    fun `updateCommandeType devrait retourner empty si aucune ligne affectée`() {
        val commandeId = 999L
        val email = "employe@example.com"
        val nomType = "NORMALE"

        every { jpaCommandeRepository.updateNomType(commandeId, email, nomType) } returns
                Mono.just(0)

        val result = adapter.updateCommandeType(commandeId, email, nomType)

        StepVerifier.create(result)
            .expectNextCount(0)
            .verifyComplete()
    }

    @Test
    fun `updateCommandeType devrait propager l'erreur`() {
        val commandeId = 1L
        val email = "employe@example.com"
        val nomType = "URGENTE"

        every { jpaCommandeRepository.updateNomType(commandeId, email, nomType) } returns
                Mono.error(RuntimeException("Update error"))

        val result = adapter.updateCommandeType(commandeId, email, nomType)

        StepVerifier.create(result)
            .expectError(RuntimeException::class.java)
            .verify()
    }

    // ========== Tests pour findPanierDetailByEmployeEmail ==========

    @Test
    fun `findPanierDetailByEmployeEmail devrait retourner les détails du panier`() {
        val email = "employe@example.com"

        val panierEntity = mockk<CommandeEntity>(relaxed = true)
        val detail = mockk<CommandeDetail>(relaxed = true)

        every { jpaCommandeRepository.findPanierDetailByEmployeEmail(email) } returns
                Mono.just(panierEntity)
        every { with(commandeMapper) { panierEntity.toDetailDomain() } } returns detail

        val result = adapter.findPanierDetailByEmployeEmail(email)

        StepVerifier.create(result)
            .expectNext(detail)
            .verifyComplete()

        verify { jpaCommandeRepository.findPanierDetailByEmployeEmail(email) }
        verify { with(commandeMapper) { panierEntity.toDetailDomain() } }
    }

    @Test
    fun `findPanierDetailByEmployeEmail devrait retourner empty si panier non trouvé`() {
        val email = "employe@example.com"

        every { jpaCommandeRepository.findPanierDetailByEmployeEmail(email) } returns Mono.empty()

        val result = adapter.findPanierDetailByEmployeEmail(email)

        StepVerifier.create(result)
            .expectNextCount(0)
            .verifyComplete()

        verify(exactly = 0) { with(commandeMapper) { any<CommandeEntity>().toDetailDomain() } }
    }

    // ========== Tests pour updateCommandeEtat ==========

    @Test
    fun `updateCommandeEtat devrait mettre à jour l'état avec succès`() {
        val commandeId = 1L
        val etat = "VALIDEE"

        every { jpaCommandeRepository.updateEtat(commandeId, EtatCommande.VALIDEE) } returns
                Mono.just(1)

        val result = adapter.updateCommandeEtat(commandeId, etat)

        StepVerifier.create(result)
            .expectNext(Unit)
            .verifyComplete()

        verify { jpaCommandeRepository.updateEtat(commandeId, EtatCommande.VALIDEE) }
    }

    @Test
    fun `updateCommandeEtat devrait retourner empty si aucune ligne affectée`() {
        val commandeId = 999L
        val etat = "ANNULEE"

        every { jpaCommandeRepository.updateEtat(commandeId, EtatCommande.ANNULEE) } returns
                Mono.just(0)

        val result = adapter.updateCommandeEtat(commandeId, etat)

        StepVerifier.create(result)
            .expectNextCount(0)
            .verifyComplete()
    }

    @Test
    fun `updateCommandeEtat devrait gérer tous les états possibles`() {
        val commandeId = 1L

        listOf("PANIER", "EN_COURS", "ANNULEE", "VALIDEE", "LIVREE" ).forEach { etat ->
            every { jpaCommandeRepository.updateEtat(commandeId, EtatCommande.valueOf(etat)) } returns
                    Mono.just(1)

            val result = adapter.updateCommandeEtat(commandeId, etat)

            StepVerifier.create(result)
                .expectNext(Unit)
                .verifyComplete()
        }
    }

    @Test
    fun `updateCommandeEtat devrait propager l'erreur`() {
        val commandeId = 1L
        val etat = "VALIDEE"

        every { jpaCommandeRepository.updateEtat(commandeId, EtatCommande.VALIDEE) } returns
                Mono.error(RuntimeException("Update error"))

        val result = adapter.updateCommandeEtat(commandeId, etat)

        StepVerifier.create(result)
            .expectError(RuntimeException::class.java)
            .verify()
    }

    // ========== Tests pour findPanierWithLignesAndReferences ==========

    @Test
    fun `findPanierWithLignesAndReferences devrait retourner panier avec lignes et références`() {
        val email = "employe@example.com"

        val reference1 = mockk<ReferenceEntity>(relaxed = true) {
            every { cip } returns 11111L
            every { libelleReference } returns "Médicament A"
            every { stockPhysique } returns 100
        }
        val reference2 = mockk<ReferenceEntity>(relaxed = true) {
            every { cip } returns 22222L
            every { libelleReference } returns "Médicament B"
            every { stockPhysique } returns 50
        }

        val ligne1 = mockk<LigneCommandeEntity>(relaxed = true) {
            every { idLigneCommande } returns 1L
            every { quantite } returns 10
            every { prixDAchat } returns 25.5
            every { reference } returns reference1
        }
        val ligne2 = mockk<LigneCommandeEntity>(relaxed = true) {
            every { idLigneCommande } returns 2L
            every { quantite } returns 5
            every { prixDAchat } returns 15.0
            every { reference } returns reference2
        }

        val commandeEntity = mockk<CommandeEntity>(relaxed = true) {
            every { nCommande } returns 100L
            every { lignes } returns setOf(ligne1, ligne2)
        }

        every { jpaCommandeRepository.findPanierWithLignesAndReferences(email) } returns
                Mono.just(commandeEntity)

        val result = adapter.findPanierWithLignesAndReferences(email)

        StepVerifier.create(result)
            .assertNext { commande ->
                assertEquals(100L, commande.nCommande)
                assertEquals(2, commande.lignes.size)

                val lignes = commande.lignes.toList()
                assertEquals(10, lignes[0].quantite)
                assertEquals(11111L, lignes[0].referenceCip)
                assertEquals("Médicament A", lignes[0].referenceLibelle)
            }
            .verifyComplete()

        verify { jpaCommandeRepository.findPanierWithLignesAndReferences(email) }
    }

    @Test
    fun `findPanierWithLignesAndReferences devrait gérer panier vide`() {
        val email = "employe@example.com"

        val commandeEntity = mockk<CommandeEntity>(relaxed = true) {
            every { nCommande } returns 100L
            every { lignes } returns emptySet()
        }

        every { jpaCommandeRepository.findPanierWithLignesAndReferences(email) } returns
                Mono.just(commandeEntity)

        val result = adapter.findPanierWithLignesAndReferences(email)

        StepVerifier.create(result)
            .assertNext { commande ->
                assertEquals(100L, commande.nCommande)
                assertEquals(0, commande.lignes.size)
            }
            .verifyComplete()
    }

    @Test
    fun `findPanierWithLignesAndReferences devrait retourner empty si panier non trouvé`() {
        val email = "employe@example.com"

        every { jpaCommandeRepository.findPanierWithLignesAndReferences(email) } returns
                Mono.empty()

        val result = adapter.findPanierWithLignesAndReferences(email)

        StepVerifier.create(result)
            .expectNextCount(0)
            .verifyComplete()
    }




    @Test
    fun `findOrCreatePanierByEmployeEmail devrait créer panier avec date actuelle`() {
        val email = "employe@example.com"
        val employe = mockk<EmployeEntity>(relaxed = true)
        val maxId = 10L

        every { jpaCommandeRepository.findPanierByEmployeEmail(email) } returns Mono.empty()
        every { jpaEmployeRepository.findByEmail(email) } returns Mono.just(employe)
        every { jpaCommandeRepository.findMaxId() } returns Mono.just(maxId)

        val panierSlot = slot<CommandeEntity>()
        every { jpaCommandeRepository.save(capture(panierSlot)) } returns
                Mono.just(mockk(relaxed = true) { every { nCommande } returns 11L })

        adapter.findOrCreatePanierByEmployeEmail(email).block()

        val savedPanier = panierSlot.captured
        assertNotNull(savedPanier.dateCommande)
        assertEquals(LocalDate.now(), savedPanier.dateCommande)
    }
}
