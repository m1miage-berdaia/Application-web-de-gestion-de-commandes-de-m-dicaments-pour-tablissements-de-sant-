package fr.uga.miage.m1.controllers

import com.fasterxml.jackson.databind.ObjectMapper
import fr.uga.miage.m1.adapters.out.jpa.*
import fr.uga.miage.m1.models.*
import fr.uga.miage.m1.models.enums.TypeEtablissement
import fr.uga.miage.m1.models.enums.TypeGenerique
import fr.uga.miage.m1.request.LoginRequest
import fr.uga.miage.m1.request.RegisterRequest
import org.junit.jupiter.api.*
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.test.context.DynamicPropertyRegistry
import org.springframework.test.context.DynamicPropertySource
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.*
import org.testcontainers.containers.PostgreSQLContainer
import org.testcontainers.junit.jupiter.Container
import org.testcontainers.junit.jupiter.Testcontainers
import kotlin.test.assertTrue

@Testcontainers
@SpringBootTest
@AutoConfigureMockMvc
class ReferenceControllerIT {

    companion object {
        class KPostgres(image: String) : PostgreSQLContainer<KPostgres>(image)

        @Container
        @JvmStatic
        val postgres = KPostgres("postgres:16-alpine")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test")

        @JvmStatic
        @DynamicPropertySource
        fun props(registry: DynamicPropertyRegistry) {
            registry.add("spring.datasource.url", postgres::getJdbcUrl)
            registry.add("spring.datasource.username", postgres::getUsername)
            registry.add("spring.datasource.password", postgres::getPassword)
            registry.add("spring.jpa.hibernate.ddl-auto") { "create-drop" }
            registry.add("spring.sql.init.mode") { "never" }
        }
    }

    @Autowired
    lateinit var mvc: MockMvc

    @Autowired
    lateinit var objectMapper: ObjectMapper

    @Autowired
    lateinit var referenceRepository: JpaReferenceRepository

    @Autowired
    lateinit var etablissementRepository: JpaEtablissementRepository

    @Autowired
    lateinit var employeRepository: JpaEmployeRepository

    private lateinit var jwtToken: String


    @BeforeEach
    fun setUp() {
        referenceRepository.deleteAll()
        employeRepository.deleteAll()
        etablissementRepository.deleteAll()

        val etablissement = etablissementRepository.save(
            EtablissementEntity(
                siret = 12345678901234L,
                nomEtablissement = "Pharmacie Test",
                type = TypeEtablissement.PHARMACIE,
                codePostal = 75001,
                adresse = "1 Rue Test",
                email = "pharmacie@test.com",
                employes = emptySet()
            )
        )

        val registerReq = RegisterRequest(
            nom = "Test",
            prenom = "User",
            email = "test@test.com",
            telephone = 611111111,
            etablissementSiret = etablissement.siret,
            password = "TestPassword123!"
        )

        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(registerReq))
        ).andExpect(status().isCreated)

        val loginReq = LoginRequest(
            email = "test@test.com",
            password = "TestPassword123!"
        )

        val loginResult = mvc.perform(
            post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(loginReq))
        )
            .andExpect(status().isOk)
            .andReturn()

        val loginResponse = objectMapper.readValue(loginResult.response.contentAsString, Map::class.java)
        jwtToken = loginResponse["token"] as String
    }

    @AfterEach
    fun tearDown() {
        referenceRepository.deleteAll()
        employeRepository.deleteAll()
        etablissementRepository.deleteAll()
    }

    @Test
    fun `GET all references without authentication returns 403`() {
        mvc.perform(
            get("/api/references")
                .accept(MediaType.APPLICATION_JSON)
        )
            .andExpect(status().isForbidden)
    }

    @Test
    fun `GET all references with valid JWT returns 200 and empty page when no references exist`() {
        mvc.perform(
            get("/api/references")
                .header("Authorization", "Bearer $jwtToken")
                .accept(MediaType.APPLICATION_JSON)
        )
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.content").isArray)
            .andExpect(jsonPath("$.content").isEmpty)
            .andExpect(jsonPath("$.pageNumber").value(0))
            .andExpect(jsonPath("$.pageSize").value(15))
            .andExpect(jsonPath("$.totalElements").value(0))
    }

}
