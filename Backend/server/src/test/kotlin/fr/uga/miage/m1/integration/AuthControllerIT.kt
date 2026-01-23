package fr.uga.miage.m1.integration

import fr.uga.miage.m1.request.LoginRequest
import fr.uga.miage.m1.request.RegisterRequest
import fr.uga.miage.m1.responses.AuthResponse
import org.junit.jupiter.api.Test
import org.springframework.http.MediaType
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class AuthControllerIT : BaseIntegrationTest() {

    @Test
    fun `POST register returns 201 and creates employee`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 11111111111111L)
        etablissementRepository.save(etablissement).block()

        val registerRequest = RegisterRequest(
            nom = "Dupont",
            prenom = "Marie",
            email = "marie.dupont@example.com",
            telephone = 612345678,
            etablissementSiret = 11111111111111L,
            password = "SecurePassword123!"
        )

        webTestClient.post()
            .uri("/api/auth/register")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(registerRequest)
            .exchange()
            .expectStatus().isCreated
            .expectBody()
            .jsonPath("$.email").isEqualTo("marie.dupont@example.com")
            .jsonPath("$.id").isNumber

        val saved = employeRepository.findByEmail("marie.dupont@example.com").block()
        assertNotNull(saved)
        assertEquals("Dupont", saved.nomEmploye)
        assertEquals("Marie", saved.prenomEmploye)
        assertEquals(612345678, saved.telephone)
        assertEquals(11111111111111L, saved.etablissement.siret)
        assertTrue(saved.encryptedPassword.startsWith("\$2a\$"))
    }

    @Test
    fun `POST register returns 409 when email already exists`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 22222222222222L)
        etablissementRepository.save(etablissement).block()

        val existingEmployee = TestDataFactory.createTestEmployeEntity(
            email = "existing@example.com",
            etablissement = etablissement
        )
        employeRepository.save(existingEmployee).block()

        val duplicateRequest = RegisterRequest(
            nom = "Different",
            prenom = "Person",
            email = "existing@example.com",
            telephone = 698765432,
            etablissementSiret = 22222222222222L,
            password = "AnotherPassword123!"
        )

        webTestClient.post()
            .uri("/api/auth/register")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(duplicateRequest)
            .exchange()
            .expectStatus().isEqualTo(409)
            .expectBody()
            .jsonPath("$.error").isEqualTo("EMAIL_ALREADY_USED")
    }

    @Test
    fun `POST register returns 404 when etablissement does not exist`() {
        val request = RegisterRequest(
            nom = "Test",
            prenom = "User",
            email = "test@example.com",
            telephone = 612345678,
            etablissementSiret = 99999999999999L, // Does not exist
            password = "Password123!"
        )

        webTestClient.post()
            .uri("/api/auth/register")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(request)
            .exchange()
            .expectStatus().isNotFound
            .expectBody()
            .jsonPath("$.error").isEqualTo("ETABLISSEMENT_NOT_FOUND")
    }

    @Test
    fun `POST login returns 401 when email does not exist`() {
        val loginRequest = LoginRequest(
            email = "nonexistent@example.com",
            password = "SomePassword123"
        )

        webTestClient.post()
            .uri("/api/auth/login")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(loginRequest)
            .exchange()
            .expectStatus().isUnauthorized
            .expectBody()
            .jsonPath("$.error").isEqualTo("INVALID_CREDENTIALS")
    }

    @Test
    fun `POST login returns 401 when password is incorrect`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 66666666666666L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "wrongpass@example.com",
            password = "CorrectPassword123",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val loginRequest = LoginRequest(
            email = "wrongpass@example.com",
            password = "WrongPassword456"
        )

        webTestClient.post()
            .uri("/api/auth/login")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(loginRequest)
            .exchange()
            .expectStatus().isUnauthorized
            .expectBody()
            .jsonPath("$.error").isEqualTo("INVALID_CREDENTIALS")
    }

    @Test
    fun `complete auth flow - register, login, access protected resource, logout`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 77777777777777L)
        etablissementRepository.save(etablissement).block()

        val registerRequest = RegisterRequest(
            nom = "Flow",
            prenom = "Test",
            email = "flow@example.com",
            telephone = 634567890,
            etablissementSiret = 77777777777777L,
            password = "FlowPassword123"
        )

        webTestClient.post()
            .uri("/api/auth/register")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(registerRequest)
            .exchange()
            .expectStatus().isCreated

        val loginRequest = LoginRequest(
            email = "flow@example.com",
            password = "FlowPassword123"
        )

        val loginResponse = webTestClient.post()
            .uri("/api/auth/login")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(loginRequest)
            .exchange()
            .expectStatus().isOk
            .expectBody(AuthResponse::class.java)
            .returnResult()
            .responseBody!!

        val token = loginResponse.token

        webTestClient.get()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.email").isEqualTo("flow@example.com")
            .jsonPath("$.nom").isEqualTo("Flow")
            .jsonPath("$.prenom").isEqualTo("Test")

        webTestClient.post()
            .uri("/api/auth/logout")
            .exchange()
            .expectStatus().isOk
    }
}
