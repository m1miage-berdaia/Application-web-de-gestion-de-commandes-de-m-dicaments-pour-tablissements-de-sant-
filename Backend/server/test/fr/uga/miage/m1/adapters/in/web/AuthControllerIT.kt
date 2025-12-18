package fr.uga.miage.m1.controllers

import com.fasterxml.jackson.databind.ObjectMapper
import fr.uga.miage.m1.adapters.out.jpa.JpaEmployeRepository
import fr.uga.miage.m1.adapters.out.jpa.JpaEtablissementRepository
import fr.uga.miage.m1.models.EtablissementEntity
import fr.uga.miage.m1.models.enums.TypeEtablissement
import fr.uga.miage.m1.request.LoginRequest
import fr.uga.miage.m1.request.RegisterRequest
import org.junit.jupiter.api.*
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.test.context.DynamicPropertyRegistry
import org.springframework.test.context.DynamicPropertySource
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.*
import org.testcontainers.containers.PostgreSQLContainer
import org.testcontainers.junit.jupiter.Container
import org.testcontainers.junit.jupiter.Testcontainers
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

@Testcontainers
@SpringBootTest
@AutoConfigureMockMvc
class AuthControllerIT {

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
    lateinit var employeRepository: JpaEmployeRepository

    @Autowired
    lateinit var etablissementRepository: JpaEtablissementRepository

    @Autowired
    lateinit var passwordEncoder: PasswordEncoder

    private lateinit var testEtablissement: EtablissementEntity

    @BeforeEach
    fun setUp() {
        employeRepository.deleteAll()
        etablissementRepository.deleteAll()

        testEtablissement = etablissementRepository.save(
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
    }

    @AfterEach
    fun tearDown() {
        employeRepository.deleteAll()
        etablissementRepository.deleteAll()
    }

    @Test
    fun `POST register returns 201 and creates employe successfully`() {
        val req = RegisterRequest(
            nom = "Dupont",
            prenom = "Jean",
            email = "jean.dupont@test.com",
            telephone = 612345678,
            etablissementSiret = testEtablissement.siret,
            password = "SecurePass123!"
        )

        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(req))
        )
            .andExpect(status().isCreated)
            .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.id").exists())
            .andExpect(jsonPath("$.email").value("jean.dupont@test.com"))

        val saved = employeRepository.findByEmail("jean.dupont@test.com")
        assertNotNull(saved)
        assertEquals("Dupont", saved.nomEmploye)
        assertEquals("Jean", saved.prenomEmploye)
        assertEquals(612345678, saved.telephone)
        assertEquals(testEtablissement.siret, saved.etablissement.siret)

        assertTrue(passwordEncoder.matches("SecurePass123!", saved.encryptedPassword))
        assertTrue(saved.encryptedPassword != "SecurePass123!")
    }

    @Test
    fun `POST register with duplicate email returns 409`() {
        val req = RegisterRequest(
            nom = "Dupont",
            prenom = "Jean",
            email = "duplicate@test.com",
            telephone = 612345678,
            etablissementSiret = testEtablissement.siret,
            password = "SecurePass123!"
        )

        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(req))
        ).andExpect(status().isCreated)

        // Second registration with same email fails
        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(req))
        ).andExpect(status().isConflict)
    }

    @Test
    fun `POST register with non-existent etablissement returns 400`() {
        val req = RegisterRequest(
            nom = "Martin",
            prenom = "Marie",
            email = "marie.martin@test.com",
            telephone = 623456789,
            etablissementSiret = 99999999999999L,
            password = "SecurePass456!"
        )

        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(req))
        ).andExpect(status().isBadRequest)
    }

    @Test
    fun `POST register with multiple employees in same etablissement succeeds`() {
        val req1 = RegisterRequest(
            nom = "Employee1",
            prenom = "First",
            email = "employee1@test.com",
            telephone = 611111111,
            etablissementSiret = testEtablissement.siret,
            password = "Pass1234!"
        )

        val req2 = RegisterRequest(
            nom = "Employee2",
            prenom = "Second",
            email = "employee2@test.com",
            telephone = 622222222,
            etablissementSiret = testEtablissement.siret,
            password = "Pass5678!"
        )

        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(req1))
        ).andExpect(status().isCreated)

        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(req2))
        ).andExpect(status().isCreated)

        // Verify both are linked to same etablissement
        val emp1 = employeRepository.findByEmail("employee1@test.com")
        val emp2 = employeRepository.findByEmail("employee2@test.com")

        assertNotNull(emp1)
        assertNotNull(emp2)
        assertEquals(testEtablissement.siret, emp1.etablissement.siret)
        assertEquals(testEtablissement.siret, emp2.etablissement.siret)
    }

    @Test
    fun `POST register with different etablissements succeeds`() {
        val etab2 = etablissementRepository.save(
            EtablissementEntity(
                siret = 98765432109876L,
                nomEtablissement = "Hopital Test",
                type = TypeEtablissement.HOPITAL, // HOPITAL
                codePostal = 69001,
                adresse = "2 Rue Hopital",
                email = "hopital@test.com",
                employes = emptySet()
            )
        )

        val reqPharmacy = RegisterRequest(
            nom = "Pharmacien",
            prenom = "Paul",
            email = "paul@pharmacy.com",
            telephone = 611111111,
            etablissementSiret = testEtablissement.siret,
            password = "Pass1234!"
        )

        val reqHospital = RegisterRequest(
            nom = "Docteur",
            prenom = "Sophie",
            email = "sophie@hospital.com",
            telephone = 622222222,
            etablissementSiret = etab2.siret,
            password = "Pass5678!"
        )

        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(reqPharmacy))
        ).andExpect(status().isCreated)

        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(reqHospital))
        ).andExpect(status().isCreated)

        val emp1 = employeRepository.findByEmail("paul@pharmacy.com")
        val emp2 = employeRepository.findByEmail("sophie@hospital.com")

        assertNotNull(emp1)
        assertNotNull(emp2)
        assertEquals(testEtablissement.siret, emp1.etablissement.siret)
        assertEquals(etab2.siret, emp2.etablissement.siret)
    }

    @Test
    fun `POST register encrypts password properly`() {
        val plainPassword = "MySecurePassword123!"
        val req = RegisterRequest(
            nom = "Security",
            prenom = "Test",
            email = "security@test.com",
            telephone = 633333333,
            etablissementSiret = testEtablissement.siret,
            password = plainPassword
        )

        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(req))
        ).andExpect(status().isCreated)

        val saved = employeRepository.findByEmail("security@test.com")
        assertNotNull(saved)

        // Password should be encrypted (BCrypt hash)
        assertTrue(saved.encryptedPassword.startsWith("\$2a\$") ||
                saved.encryptedPassword.startsWith("\$2b\$") ||
                saved.encryptedPassword.startsWith("\$2y\$"))

        // Encrypted password should not equal plain password
        assertTrue(saved.encryptedPassword != plainPassword)

        // BCrypt encoded password should match original
        assertTrue(passwordEncoder.matches(plainPassword, saved.encryptedPassword))
    }

    @Test
    fun `POST register with missing fields returns 400`() {
        val invalidJson = """
            {
                "nom": "Incomplete",
                "email": "incomplete@test.com"
            }
        """.trimIndent()

        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidJson)
        ).andExpect(status().isBadRequest)
    }

    @Test
    fun `POST register with empty email returns 400`() {
        val req = RegisterRequest(
            nom = "Test",
            prenom = "User",
            email = "",
            telephone = 644444444,
            etablissementSiret = testEtablissement.siret,
            password = "Pass1234!"
        )

        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(req))
        ).andExpect(status().isBadRequest)
    }

    @Test
    fun `POST register persists all employee fields correctly`() {
        val req = RegisterRequest(
            nom = "Complete",
            prenom = "Record",
            email = "complete@test.com",
            telephone = 655555555,
            etablissementSiret = testEtablissement.siret,
            password = "CompletePass123!"
        )

        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(req))
        ).andExpect(status().isCreated)

        val saved = employeRepository.findByEmail("complete@test.com")
        assertNotNull(saved)
        assertEquals("Complete", saved.nomEmploye)
        assertEquals("Record", saved.prenomEmploye)
        assertEquals("complete@test.com", saved.email)
        assertEquals(655555555, saved.telephone)
        assertEquals(testEtablissement.siret, saved.etablissement.siret)
        assertNotNull(saved.idEmploye)
    }

    @Test
    fun `POST register returns correct response structure`() {
        val req = RegisterRequest(
            nom = "Response",
            prenom = "Test",
            email = "response@test.com",
            telephone = 666666666,
            etablissementSiret = testEtablissement.siret,
            password = "ResponsePass123!"
        )

        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(req))
        )
            .andExpect(status().isCreated)
            .andExpect(jsonPath("$.id").isNumber)
            .andExpect(jsonPath("$.email").isString)
            .andExpect(jsonPath("$.email").value("response@test.com"))
            .andExpect(jsonPath("$.password").doesNotExist()) // Password should not be in response
            .andExpect(jsonPath("$.encryptedPassword").doesNotExist())
    }

    @Test
    fun `POST login with valid credentials returns 200 and JWT token`() {
        val registerReq = RegisterRequest(
            nom = "LoginTest",
            prenom = "User",
            email = "login@test.com",
            telephone = 611111111,
            etablissementSiret = testEtablissement.siret,
            password = "SecurePassword123!"
        )

        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(registerReq))
        ).andExpect(status().isCreated)

        val loginReq = LoginRequest(
            email = "login@test.com",
            password = "SecurePassword123!"
        )

        mvc.perform(
            post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(loginReq))
        )
            .andExpect(status().isOk)
            .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.token").exists())
            .andExpect(jsonPath("$.token").isString)
            .andExpect(jsonPath("$.token").isNotEmpty)
    }

    @Test
    fun `POST login with non-existent email returns 401`() {
        val loginReq = LoginRequest(
            email = "nonexistent@test.com",
            password = "SomePassword123!"
        )

        mvc.perform(
            post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(loginReq))
        )
            .andExpect(status().isUnauthorized)
            .andExpect(jsonPath("$.error").value("Identifiants invalides"))
    }

    @Test
    fun `POST login with wrong password returns 401`() {
        val registerReq = RegisterRequest(
            nom = "WrongPassword",
            prenom = "Test",
            email = "wrongpass@test.com",
            telephone = 622222222,
            etablissementSiret = testEtablissement.siret,
            password = "CorrectPassword123!"
        )

        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(registerReq))
        ).andExpect(status().isCreated)

        // Try to login with wrong password
        val loginReq = LoginRequest(
            email = "wrongpass@test.com",
            password = "WrongPassword456!"
        )

        mvc.perform(
            post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(loginReq))
        )
            .andExpect(status().isUnauthorized)
            .andExpect(jsonPath("$.error").value("Identifiants invalides"))
    }

    @Test
    fun `POST login returns valid JWT token that can be decoded`() {
        val registerReq = RegisterRequest(
            nom = "JWTTest",
            prenom = "User",
            email = "jwt@test.com",
            telephone = 633333333,
            etablissementSiret = testEtablissement.siret,
            password = "JWTPassword123!"
        )

        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(registerReq))
        ).andExpect(status().isCreated)

        val loginReq = LoginRequest(
            email = "jwt@test.com",
            password = "JWTPassword123!"
        )

        val result = mvc.perform(
            post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(loginReq))
        )
            .andExpect(status().isOk)
            .andReturn()

        val response = objectMapper.readValue(result.response.contentAsString, Map::class.java)
        val token = response["token"] as String

        assertNotNull(token)
        assertTrue(token.isNotEmpty())
        assertTrue(token.split(".").size == 3) // JWT has 3 parts
    }

    @Test
    fun `POST login with empty email returns 400`() {
        val loginReq = LoginRequest(
            email = "",
            password = "SomePassword123!"
        )

        mvc.perform(
            post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(loginReq))
        )
            .andExpect(status().isBadRequest)
            .andExpect(jsonPath("$.errors.email").exists())
    }

    @Test
    fun `POST login with empty password returns 400`() {
        val loginReq = LoginRequest(
            email = "test@test.com",
            password = ""
        )

        mvc.perform(
            post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(loginReq))
        )
            .andExpect(status().isBadRequest)
            .andExpect(jsonPath("$.errors.password").exists())
    }

    @Test
    fun `POST login multiple times with same credentials returns different tokens`() {
        val registerReq = RegisterRequest(
            nom = "MultiLogin",
            prenom = "Test",
            email = "multi@test.com",
            telephone = 644444444,
            etablissementSiret = testEtablissement.siret,
            password = "MultiPassword123!"
        )

        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(registerReq))
        ).andExpect(status().isCreated)

        val loginReq = LoginRequest(
            email = "multi@test.com",
            password = "MultiPassword123!"
        )

        val result1 = mvc.perform(
            post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(loginReq))
        ).andExpect(status().isOk).andReturn()

        Thread.sleep(1000)

        val result2 = mvc.perform(
            post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(loginReq))
        ).andExpect(status().isOk).andReturn()

        val token1 = objectMapper.readValue(result1.response.contentAsString, Map::class.java)["token"] as String
        val token2 = objectMapper.readValue(result2.response.contentAsString, Map::class.java)["token"] as String

        assertTrue(token1 != token2)
    }

    @Test
    fun `POST login case-sensitive email test`() {
        val registerReq = RegisterRequest(
            nom = "CaseSensitive",
            prenom = "Test",
            email = "case@test.com",
            telephone = 655555555,
            etablissementSiret = testEtablissement.siret,
            password = "CasePassword123!"
        )

        mvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(registerReq))
        ).andExpect(status().isCreated)

        val loginReq = LoginRequest(
            email = "CASE@TEST.COM",
            password = "CasePassword123!"
        )

        mvc.perform(
            post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsBytes(loginReq))
        ).andExpect(status().isUnauthorized)
    }

}
