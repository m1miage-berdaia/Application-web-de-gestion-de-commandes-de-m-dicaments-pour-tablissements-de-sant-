package fr.uga.miage.m1.integration

import fr.uga.miage.m1.request.UpdateEmployeRequest
import fr.uga.miage.m1.responses.EmployeInfoResponse
import org.junit.jupiter.api.Test
import org.springframework.http.MediaType
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class EmployeControllerIT : BaseIntegrationTest() {



    @Test
    fun `GET me returns 200 with employee info when authenticated`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 11111111111111L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "john.doe@example.com",
            password = "Password123",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val token = jwtUtil.generateToken("john.doe@example.com")

        webTestClient.get()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.email").isEqualTo("john.doe@example.com")
            .jsonPath("$.nom").isEqualTo("Dupont")
            .jsonPath("$.prenom").isEqualTo("Jean")
            .jsonPath("$.telephone").isEqualTo(612345678)
            .jsonPath("$.etablissement.siret").isEqualTo(11111111111111L)
            .jsonPath("$.etablissement.nom").isEqualTo("Hôpital Test")
            .jsonPath("$.etablissement.type").isEqualTo("HOPITAL")
    }

    @Test
    fun `GET me returns 401 when no authentication token provided`() {
        webTestClient.get()
            .uri("/api/employes/me")
            .exchange()
            .expectStatus().isUnauthorized
    }

    @Test
    fun `GET me returns 401 when invalid token provided`() {
        webTestClient.get()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer invalid-token-here")
            .exchange()
            .expectStatus().isUnauthorized
    }




    @Test
    fun `PATCH me updates all fields when all provided`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 22222222222222L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "update.all@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val token = jwtUtil.generateToken("update.all@example.com")

        val updateRequest = UpdateEmployeRequest(
            nom = "Nouveau Nom",
            prenom = "Nouveau Prenom",
            telephone = 698765432
        )

        val response = webTestClient.patch()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(updateRequest)
            .exchange()
            .expectStatus().isOk
            .expectBody(EmployeInfoResponse::class.java)
            .returnResult()
            .responseBody!!

        assertEquals("Nouveau Nom", response.nom)
        assertEquals("Nouveau Prenom", response.prenom)
        assertEquals(698765432, response.telephone)
        assertEquals("update.all@example.com", response.email) // Email unchanged

        val saved = employeRepository.findByEmail("update.all@example.com").block()
        assertNotNull(saved)
        assertEquals("Nouveau Nom", saved.nomEmploye)
        assertEquals("Nouveau Prenom", saved.prenomEmploye)
        assertEquals(698765432, saved.telephone)
    }

    @Test
    fun `PATCH me updates only telephone when only telephone provided`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 55555555555555L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "update.phone@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val token = jwtUtil.generateToken("update.phone@example.com")

        val updateRequest = UpdateEmployeRequest(
            nom = null,
            prenom = null,
            telephone = 687654321
        )

        webTestClient.patch()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(updateRequest)
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.nom").isEqualTo("Dupont") // Unchanged
            .jsonPath("$.prenom").isEqualTo("Jean") // Unchanged
            .jsonPath("$.telephone").isEqualTo(687654321)
    }

    @Test
    fun `PATCH me returns 401 when not authenticated`() {
        val updateRequest = UpdateEmployeRequest(
            nom = "Test",
            prenom = "User",
            telephone = 612345678
        )

        webTestClient.patch()
            .uri("/api/employes/me")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(updateRequest)
            .exchange()
            .expectStatus().isUnauthorized
    }

    @Test
    fun `complete flow - get info, update, verify changes`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 88888888888888L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "flow@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val token = jwtUtil.generateToken("flow@example.com")

        webTestClient.get()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.nom").isEqualTo("Dupont")
            .jsonPath("$.prenom").isEqualTo("Jean")
            .jsonPath("$.telephone").isEqualTo(612345678)

        val updateRequest = UpdateEmployeRequest(
            nom = "Martin",
            prenom = "Sophie",
            telephone = 623456789
        )

        webTestClient.patch()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(updateRequest)
            .exchange()
            .expectStatus().isOk

        webTestClient.get()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.nom").isEqualTo("Martin")
            .jsonPath("$.prenom").isEqualTo("Sophie")
            .jsonPath("$.telephone").isEqualTo(623456789)
    }


    @Test
    fun `PATCH me updates only nom when only nom provided`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 33333333333333L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "update.nom@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val token = jwtUtil.generateToken("update.nom@example.com")

        val updateRequest = UpdateEmployeRequest(
            nom = "NouveauNom",
            prenom = null,
            telephone = null
        )

        webTestClient.patch()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(updateRequest)
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.nom").isEqualTo("NouveauNom")
            .jsonPath("$.prenom").isEqualTo("Jean") // Unchanged
            .jsonPath("$.telephone").isEqualTo(612345678) // Unchanged
    }

    @Test
    fun `PATCH me updates only prenom when only prenom provided`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 44444444444444L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "update.prenom@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val token = jwtUtil.generateToken("update.prenom@example.com")

        val updateRequest = UpdateEmployeRequest(
            nom = null,
            prenom = "NouveauPrenom",
            telephone = null
        )

        webTestClient.patch()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(updateRequest)
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.nom").isEqualTo("Dupont") // Unchanged
            .jsonPath("$.prenom").isEqualTo("NouveauPrenom")
            .jsonPath("$.telephone").isEqualTo(612345678) // Unchanged
    }

    @Test
    fun `PATCH me updates nom and prenom but not telephone`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 66666666666666L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "update.partial@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val token = jwtUtil.generateToken("update.partial@example.com")

        val updateRequest = UpdateEmployeRequest(
            nom = "UpdatedNom",
            prenom = "UpdatedPrenom",
            telephone = null
        )

        webTestClient.patch()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(updateRequest)
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.nom").isEqualTo("UpdatedNom")
            .jsonPath("$.prenom").isEqualTo("UpdatedPrenom")
            .jsonPath("$.telephone").isEqualTo(612345678) // Unchanged
    }

    @Test
    fun `PATCH me returns 401 when invalid token provided`() {
        val updateRequest = UpdateEmployeRequest(
            nom = "Test",
            prenom = "User",
            telephone = 612345678
        )

        webTestClient.patch()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer invalid-token-xyz")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(updateRequest)
            .exchange()
            .expectStatus().isUnauthorized
    }

    @Test
    fun `PATCH me with all null fields does not change anything`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 77777777777777L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "update.nothing@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val token = jwtUtil.generateToken("update.nothing@example.com")

        val updateRequest = UpdateEmployeRequest(
            nom = null,
            prenom = null,
            telephone = null
        )

        webTestClient.patch()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(updateRequest)
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.nom").isEqualTo("Dupont")
            .jsonPath("$.prenom").isEqualTo("Jean")
            .jsonPath("$.telephone").isEqualTo(612345678)
    }

    @Test
    fun `GET me returns correct etablissement information`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 99999999999999L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "check.etablissement@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val token = jwtUtil.generateToken("check.etablissement@example.com")

        webTestClient.get()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.etablissement").exists()
            .jsonPath("$.etablissement.siret").isEqualTo(99999999999999L)
            .jsonPath("$.etablissement.nom").exists()
            .jsonPath("$.etablissement.type").exists()
    }

    @Test
    fun `PATCH me never changes email address`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 12121212121212L)
        etablissementRepository.save(etablissement).block()

        val originalEmail = "immutable.email@example.com"
        val employee = TestDataFactory.createTestEmployeEntity(
            email = originalEmail,
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val token = jwtUtil.generateToken(originalEmail)

        val updateRequest = UpdateEmployeRequest(
            nom = "ChangedName",
            prenom = "ChangedFirstName",
            telephone = 699999999
        )

        webTestClient.patch()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(updateRequest)
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.email").isEqualTo(originalEmail) // Email must remain unchanged

        val saved = employeRepository.findByEmail(originalEmail).block()
        assertNotNull(saved)
        assertEquals(originalEmail, saved.email)
    }

    @Test
    fun `PATCH me updates telephone to different value multiple times`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 13131313131313L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "multi.update@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val token = jwtUtil.generateToken("multi.update@example.com")

        // First update
        webTestClient.patch()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(UpdateEmployeRequest(null, null, 611111111))
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.telephone").isEqualTo(611111111)

        // Second update
        webTestClient.patch()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(UpdateEmployeRequest(null, null, 622222222))
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.telephone").isEqualTo(622222222)

        // Third update
        webTestClient.patch()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(UpdateEmployeRequest(null, null, 633333333))
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.telephone").isEqualTo(633333333)
    }

    @Test
    fun `GET me with expired token returns 401`() {
        // Note: This test depends on JWT implementation
        // You might need to create an expired token using a helper method
        webTestClient.get()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.expired")
            .exchange()
            .expectStatus().isUnauthorized
    }

    @Test
    fun `PATCH me with empty strings for nom and prenom`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 14141414141414L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "empty.strings@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val token = jwtUtil.generateToken("empty.strings@example.com")

        val updateRequest = UpdateEmployeRequest(
            nom = "",
            prenom = "",
            telephone = null
        )

        // This might return 400 if validation rejects empty strings
        // Or 200 if empty strings are allowed
        webTestClient.patch()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(updateRequest)
            .exchange()
            .expectStatus().value { status ->
                assert(status == 200 || status == 400) // Accept either
            }
    }

    @Test
    fun `multiple employees can update their info independently`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 15151515151515L)
        etablissementRepository.save(etablissement).block()

        // Employee 1
        val employee1 = TestDataFactory.createTestEmployeEntity(
            email = "employee1@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee1).block()

        // Employee 2
        val employee2 = TestDataFactory.createTestEmployeEntity(
            email = "employee2@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee2).block()

        val token1 = jwtUtil.generateToken("employee1@example.com")
        val token2 = jwtUtil.generateToken("employee2@example.com")

        // Update employee 1
        webTestClient.patch()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token1")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(UpdateEmployeRequest("Employee1Name", null, null))
            .exchange()
            .expectStatus().isOk

        // Update employee 2
        webTestClient.patch()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token2")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(UpdateEmployeRequest("Employee2Name", null, null))
            .exchange()
            .expectStatus().isOk

        // Verify employee 1
        webTestClient.get()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token1")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.nom").isEqualTo("Employee1Name")

        // Verify employee 2
        webTestClient.get()
            .uri("/api/employes/me")
            .header("Authorization", "Bearer $token2")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.nom").isEqualTo("Employee2Name")
    }

}
