package fr.uga.miage.m1.integration

import fr.uga.miage.m1.adapters.out.jpa.*
import fr.uga.miage.m1.config.JwtUtil
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.annotation.DirtiesContext
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.web.reactive.server.WebTestClient

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_CLASS)
abstract class BaseIntegrationTest {

    @Autowired
    protected lateinit var webTestClient: WebTestClient

    @Autowired
    protected lateinit var jwtUtil: JwtUtil

    @Autowired
    protected lateinit var employeRepository: JpaEmployeRepository

    @Autowired
    protected lateinit var commandeRepository: JpaCommandeRepository

    @Autowired
    protected lateinit var ligneCommandeRepository: JpaLigneCommandeRepository

    @Autowired
    protected lateinit var livraisonRepository: JpaLivraisonRepository

    @Autowired
    protected lateinit var referenceRepository: JpaReferenceRepository

    @Autowired
    protected lateinit var etablissementRepository: JpaEtablissementRepository


    /**
     * Clean database before each test
     * Order matters due to foreign keys:
     * livraisons -> lignes -> commandes -> employes -> etablissements
     */
    @BeforeEach
    fun setUp() {
        livraisonRepository.deleteAll().block()
        ligneCommandeRepository.deleteAll().block()
        commandeRepository.deleteAll().block()
        employeRepository.deleteAll().block()
        referenceRepository.deleteAll().block()
        etablissementRepository.deleteAll().block()
    }

    /**
     * Clean database after each test
     */
    @AfterEach
    fun tearDown() {
        livraisonRepository.deleteAll().block()
        ligneCommandeRepository.deleteAll().block()
        commandeRepository.deleteAll().block()
        employeRepository.deleteAll().block()
        referenceRepository.deleteAll().block()
        etablissementRepository.deleteAll().block()
    }
}
