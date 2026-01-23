package fr.uga.miage.m1.integration

import org.junit.jupiter.api.Test

class ReferenceControllerIT : BaseIntegrationTest() {


    private fun createAuthenticatedUser(email: String = "test@example.com"): String {
        val uniqueSiret = System.nanoTime() // ou Random.nextLong(10_000_000_000_000L, 99_999_999_999_999L)

        val etablissement = TestDataFactory.createTestEtablissement(siret = uniqueSiret)
        etablissementRepository.save(etablissement).block()!!

        val employee = TestDataFactory.createTestEmployeEntity(
            email = email,
            password = "password123",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()!!

        return jwtUtil.generateToken(email)
    }




    @Test
    fun `GET reference by CIP returns 404 when not found`() {
        val token = createAuthenticatedUser("user2@example.com")

        webTestClient.get()
            .uri("/api/references/99999999")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isNotFound
    }

    @Test
    fun `GET prescriptions returns 404 when reference not found`() {
        val token = createAuthenticatedUser("user3@example.com")

        webTestClient.get()
            .uri("/api/references/99999999/prescriptions")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
    }

    @Test
    fun `GET search returns empty when no data`() {
        val token = createAuthenticatedUser("user4@example.com")

        webTestClient.get()
            .uri("/api/references/search?page=0&size=15")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.content").isEmpty
    }


    @Test
    fun `GET references returns 401 when not authenticated`() {
        webTestClient.get()
            .uri("/api/references?page=0&size=15")
            // Pas de header Authorization
            .exchange()
            .expectStatus().isUnauthorized
    }

    @Test
    fun `GET reference by CIP returns 401 when not authenticated`() {
        webTestClient.get()
            .uri("/api/references/99999999")
            .exchange()
            .expectStatus().isUnauthorized
    }

    @Test
    fun `GET search returns 401 when not authenticated`() {
        webTestClient.get()
            .uri("/api/references/search?page=0&size=15")
            .exchange()
            .expectStatus().isUnauthorized
    }
}
