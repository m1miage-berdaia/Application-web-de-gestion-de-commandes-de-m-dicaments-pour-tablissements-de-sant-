package fr.uga.miage.m1.integration
import fr.uga.miage.m1.models.*
import org.junit.jupiter.api.Test
import org.springframework.http.MediaType

class LigneCommandeControllerIT : BaseIntegrationTest() {

    private fun anyExistingReference(): ReferenceEntity {
        return referenceRepository.findById<ReferenceEntity>(8800001L).block()
            ?: referenceRepository.findAll<ReferenceEntity>().next().block()
            ?: throw IllegalStateException("Aucune ReferenceEntity en base (seed requis).")
    }

    @Test
    fun `PUT update ligne quantite returns 404 when ligne does not exist`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 91000000000002L)
        etablissementRepository.save<EtablissementEntity>(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "ligne.missing@example.com",
            password = "password123",
            etablissement = etablissement
        )
        employeRepository.save<EmployeEntity>(employee).block()

        val token = jwtUtil.generateToken("ligne.missing@example.com")

        webTestClient.put()
            .uri("/api/lignes/99999999/quantite")
            .header("Authorization", "Bearer $token")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(mapOf("quantite" to 2))
            .exchange()
            .expectStatus().isNotFound
    }

    @Test
    fun `PUT update ligne quantite returns 401 when not authenticated`() {
        webTestClient.put()
            .uri("/api/lignes/9100001/quantite")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(mapOf("quantite" to 2))
            .exchange()
            .expectStatus().isUnauthorized
    }

    @Test
    fun `DELETE ligne returns 404 when ligne does not exist`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 91000000000005L)
        etablissementRepository.save<EtablissementEntity>(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "delete.missing@example.com",
            password = "password123",
            etablissement = etablissement
        )
        employeRepository.save<EmployeEntity>(employee).block()

        val token = jwtUtil.generateToken("delete.missing@example.com")

        webTestClient.delete()
            .uri("/api/lignes/99999999")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isNotFound
    }

    @Test
    fun `DELETE ligne returns 401 when not authenticated`() {
        webTestClient.delete()
            .uri("/api/lignes/9100001")
            .exchange()
            .expectStatus().isUnauthorized
    }
}
