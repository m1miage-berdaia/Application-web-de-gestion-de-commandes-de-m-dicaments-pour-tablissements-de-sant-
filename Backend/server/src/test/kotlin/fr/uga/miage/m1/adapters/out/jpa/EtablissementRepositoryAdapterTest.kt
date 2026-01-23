package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.domain.models.Etablissement
import fr.uga.miage.m1.mappers.EtablissementMapper
import fr.uga.miage.m1.models.EtablissementEntity
import io.mockk.*
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.DisplayName
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono
import reactor.test.StepVerifier
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@DisplayName("Tests pour EtablissementRepositoryAdapter")
class EtablissementRepositoryAdapterTest {

    private lateinit var jpaEtablissementRepository: JpaEtablissementRepository
    private lateinit var mapper: EtablissementMapper
    private lateinit var adapter: EtablissementRepositoryAdapter

    @BeforeEach
    fun setup() {
        jpaEtablissementRepository = mockk()
        mapper = mockk()
        adapter = EtablissementRepositoryAdapter(
            jpaEtablissementRepository,
            mapper
        )
    }

    @AfterEach
    fun tearDown() {
        clearAllMocks()
    }

    // ========== Tests pour findById ==========

    @Test
    fun `findById devrait retourner un établissement quand trouvé`() {
        val siret = 12345678901234L

        val entity = mockk<EtablissementEntity>(relaxed = true)
        val etablissement = mockk<Etablissement>(relaxed = true)

        every { jpaEtablissementRepository.findBySiret(siret) } returns Mono.just(entity)
        every { with(mapper) { entity.toDomain() } } returns etablissement

        val result = adapter.findById(siret)

        StepVerifier.create(result)
            .expectNext(etablissement)
            .verifyComplete()

        verify { jpaEtablissementRepository.findBySiret(siret) }
        verify { with(mapper) { entity.toDomain() } }
    }

    @Test
    fun `findById devrait retourner empty quand établissement non trouvé`() {
        val siret = 99999999999999L

        every { jpaEtablissementRepository.findBySiret(siret) } returns Mono.empty()

        val result = adapter.findById(siret)

        StepVerifier.create(result)
            .expectNextCount(0)
            .verifyComplete()

        verify { jpaEtablissementRepository.findBySiret(siret) }
        verify(exactly = 0) { with(mapper) { any<EtablissementEntity>().toDomain() } }
    }

    @Test
    fun `findById devrait propager l'erreur du repository`() {
        val siret = 12345678901234L

        every { jpaEtablissementRepository.findBySiret(siret) } returns
                Mono.error(RuntimeException("Database error"))

        val result = adapter.findById(siret)

        StepVerifier.create(result)
            .expectError(RuntimeException::class.java)
            .verify()

        verify(exactly = 0) { with(mapper) { any<EtablissementEntity>().toDomain() } }
    }

    @Test
    fun `findById devrait mapper correctement l'entité en domaine`() {
        val siret = 11111111111111L

        val entity = mockk<EtablissementEntity>(relaxed = true)
        val etablissement = mockk<Etablissement>(relaxed = true)

        every { jpaEtablissementRepository.findBySiret(siret) } returns Mono.just(entity)
        every { with(mapper) { entity.toDomain() } } returns etablissement

        val result = adapter.findById(siret)

        StepVerifier.create(result)
            .expectNext(etablissement)
            .verifyComplete()
    }

    @Test
    fun `findById devrait appeler le repository avec le bon SIRET`() {
        val siret = 77777777777777L
        val siretSlot = slot<Long>()

        val entity = mockk<EtablissementEntity>(relaxed = true)
        val etablissement = mockk<Etablissement>(relaxed = true)

        every { jpaEtablissementRepository.findBySiret(capture(siretSlot)) } returns Mono.just(entity)
        every { with(mapper) { entity.toDomain() } } returns etablissement

        adapter.findById(siret).block()

        assertEquals(siret, siretSlot.captured)
    }

    // ========== Tests pour existsById ==========

    @Test
    fun `existsById devrait retourner true quand établissement existe`() {
        val siret = 12345678901234L

        every { jpaEtablissementRepository.existsById(siret) } returns Mono.just(true)

        val result = adapter.existsById(siret)

        StepVerifier.create(result)
            .assertNext { exists ->
                assertTrue(exists)
            }
            .verifyComplete()

        verify { jpaEtablissementRepository.existsById(siret) }
    }

    @Test
    fun `existsById devrait retourner false quand établissement n'existe pas`() {
        val siret = 99999999999999L

        every { jpaEtablissementRepository.existsById(siret) } returns Mono.just(false)

        val result = adapter.existsById(siret)

        StepVerifier.create(result)
            .assertNext { exists ->
                assertFalse(exists)
            }
            .verifyComplete()

        verify { jpaEtablissementRepository.existsById(siret) }
    }

    @Test
    fun `existsById devrait propager l'erreur du repository`() {
        val siret = 12345678901234L

        every { jpaEtablissementRepository.existsById(siret) } returns
                Mono.error(RuntimeException("Database connection error"))

        val result = adapter.existsById(siret)

        StepVerifier.create(result)
            .expectError(RuntimeException::class.java)
            .verify()
    }

    @Test
    fun `existsById devrait gérer un SIRET avec des zéros`() {
        val siret = 10000000000000L

        every { jpaEtablissementRepository.existsById(siret) } returns Mono.just(true)

        val result = adapter.existsById(siret)

        StepVerifier.create(result)
            .expectNext(true)
            .verifyComplete()
    }

    @Test
    fun `existsById ne devrait pas appeler le mapper`() {
        val siret = 12345678901234L

        every { jpaEtablissementRepository.existsById(siret) } returns Mono.just(true)

        adapter.existsById(siret).block()

        verify(exactly = 0) { with(mapper) { any<EtablissementEntity>().toDomain() } }
    }

    // ========== Tests pour findAll ==========

    @Test
    fun `findAll devrait retourner tous les établissements`() {
        val entity1 = mockk<EtablissementEntity>(relaxed = true)
        val entity2 = mockk<EtablissementEntity>(relaxed = true)
        val entity3 = mockk<EtablissementEntity>(relaxed = true)

        val etablissement1 = mockk<Etablissement>(relaxed = true)
        val etablissement2 = mockk<Etablissement>(relaxed = true)
        val etablissement3 = mockk<Etablissement>(relaxed = true)

        every { jpaEtablissementRepository.findAll<EtablissementEntity>() } returns
                Flux.just(entity1, entity2, entity3)
        every { with(mapper) { entity1.toDomain() } } returns etablissement1
        every { with(mapper) { entity2.toDomain() } } returns etablissement2
        every { with(mapper) { entity3.toDomain() } } returns etablissement3

        val result = adapter.findAll()

        StepVerifier.create(result)
            .expectNext(etablissement1)
            .expectNext(etablissement2)
            .expectNext(etablissement3)
            .verifyComplete()

        verify { jpaEtablissementRepository.findAll<EtablissementEntity>() }
        verify { with(mapper) { entity1.toDomain() } }
        verify { with(mapper) { entity2.toDomain() } }
        verify { with(mapper) { entity3.toDomain() } }
    }

    @Test
    fun `findAll devrait retourner empty flux quand aucun établissement`() {
        every { jpaEtablissementRepository.findAll<EtablissementEntity>() } returns Flux.empty()

        val result = adapter.findAll()

        StepVerifier.create(result)
            .expectNextCount(0)
            .verifyComplete()

        verify { jpaEtablissementRepository.findAll<EtablissementEntity>() }
        verify(exactly = 0) { with(mapper) { any<EtablissementEntity>().toDomain() } }
    }

    @Test
    fun `findAll devrait propager l'erreur du repository`() {
        every { jpaEtablissementRepository.findAll<EtablissementEntity>() } returns
                Flux.error(RuntimeException("Database error"))

        val result = adapter.findAll()

        StepVerifier.create(result)
            .expectError(RuntimeException::class.java)
            .verify()
    }

    @Test
    fun `findAll devrait retourner un seul établissement si un seul existe`() {
        val entity = mockk<EtablissementEntity>(relaxed = true)
        val etablissement = mockk<Etablissement>(relaxed = true)

        every { jpaEtablissementRepository.findAll<EtablissementEntity>() } returns Flux.just(entity)
        every { with(mapper) { entity.toDomain() } } returns etablissement

        val result = adapter.findAll()

        StepVerifier.create(result)
            .expectNext(etablissement)
            .verifyComplete()
    }

    @Test
    fun `findAll devrait mapper chaque entité correctement`() {
        val entities = List(5) { mockk<EtablissementEntity>(relaxed = true) }
        val etablissements = List(5) { mockk<Etablissement>(relaxed = true) }

        every { jpaEtablissementRepository.findAll<EtablissementEntity>() } returns Flux.fromIterable(entities)
        entities.forEachIndexed { index, entity ->
            every { with(mapper) { entity.toDomain() } } returns etablissements[index]
        }

        val result = adapter.findAll()

        StepVerifier.create(result)
            .expectNextCount(5)
            .verifyComplete()

        verify(exactly = 5) { with(mapper) { any<EtablissementEntity>().toDomain() } }
    }

    @Test
    fun `findAll devrait préserver l'ordre des établissements`() {
        val entity1 = mockk<EtablissementEntity>(relaxed = true)
        val entity2 = mockk<EtablissementEntity>(relaxed = true)

        val etablissement1 = mockk<Etablissement>(relaxed = true)
        val etablissement2 = mockk<Etablissement>(relaxed = true)

        every { jpaEtablissementRepository.findAll<EtablissementEntity>() } returns
                Flux.just(entity1, entity2)
        every { with(mapper) { entity1.toDomain() } } returns etablissement1
        every { with(mapper) { entity2.toDomain() } } returns etablissement2

        val result = adapter.findAll()

        StepVerifier.create(result)
            .expectNext(etablissement1)
            .expectNext(etablissement2)
            .verifyComplete()
    }

    // ========== Tests pour deleteById ==========

    @Test
    fun `deleteById devrait supprimer un établissement avec succès`() {
        val siret = 12345678901234L

        every { jpaEtablissementRepository.deleteById(siret) } returns Mono.empty()

        val result = adapter.deleteById(siret)

        StepVerifier.create(result)
            .expectNext(Unit)
            .verifyComplete()

        verify { jpaEtablissementRepository.deleteById(siret) }
    }

    @Test
    fun `deleteById devrait retourner Unit même si établissement n'existe pas`() {
        val siret = 99999999999999L

        every { jpaEtablissementRepository.deleteById(siret) } returns Mono.empty()

        val result = adapter.deleteById(siret)

        StepVerifier.create(result)
            .expectNext(Unit)
            .verifyComplete()
    }

    @Test
    fun `deleteById devrait propager l'erreur du repository`() {
        val siret = 12345678901234L

        every { jpaEtablissementRepository.deleteById(siret) } returns
                Mono.error(RuntimeException("Delete constraint violation"))

        val result = adapter.deleteById(siret)

        StepVerifier.create(result)
            .expectError(RuntimeException::class.java)
            .verify()
    }

    @Test
    fun `deleteById devrait appeler le repository avec le bon SIRET`() {
        val siret = 77777777777777L
        val siretSlot = slot<Long>()

        every { jpaEtablissementRepository.deleteById(capture(siretSlot)) } returns Mono.empty()

        val result = adapter.deleteById(siret)

        StepVerifier.create(result)
            .expectNext(Unit)
            .verifyComplete()

        assertEquals(siret, siretSlot.captured)
    }

    @Test
    fun `deleteById devrait toujours retourner Unit en cas de succès`() {
        val siret = 55555555555555L

        every { jpaEtablissementRepository.deleteById(siret) } returns Mono.empty()

        val result = adapter.deleteById(siret)

        StepVerifier.create(result)
            .assertNext { unit ->
                assertEquals(Unit, unit)
            }
            .verifyComplete()
    }

    @Test
    fun `deleteById ne devrait pas appeler le mapper`() {
        val siret = 12345678901234L

        every { jpaEtablissementRepository.deleteById(siret) } returns Mono.empty()

        adapter.deleteById(siret).block()

        verify(exactly = 0) { with(mapper) { any<EtablissementEntity>().toDomain() } }
    }
}
