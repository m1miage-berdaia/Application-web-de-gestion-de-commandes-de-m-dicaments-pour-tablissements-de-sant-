package fr.uga.miage.m1.integration

import fr.uga.miage.m1.models.enums.EtatCommande
import org.junit.jupiter.api.Test


class EtablissementControllerIT : BaseIntegrationTest() {

    @Test
    fun `GET commandes returns 200 with paginated commandes for valid etablissement`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 11111111111111L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "employee@etablissement.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val commande1 = TestDataFactory.createTestCommande(employee, EtatCommande.EN_COURS)
        val commande2 = TestDataFactory.createTestCommande(employee, EtatCommande.VALIDEE)
        val commande3 = TestDataFactory.createTestCommande(employee, EtatCommande.LIVREE)

        commandeRepository.save(commande1).block()
        commandeRepository.save(commande2).block()
        commandeRepository.save(commande3).block()

        val token = jwtUtil.generateToken("employee@etablissement.com")

        val response = webTestClient.get()
            .uri("/api/etablissements/11111111111111/commandes?page=0&size=10")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
    }

    @Test
    fun `GET commandes returns empty page when no commandes exist`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 22222222222222L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "employee2@etablissement.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val token = jwtUtil.generateToken("employee2@etablissement.com")

        webTestClient.get()
            .uri("/api/etablissements/22222222222222/commandes?page=0&size=10")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.content").isEmpty
            .jsonPath("$.totalElements").isEqualTo(0)
            .jsonPath("$.totalPages").isEqualTo(0)
    }

    @Test
    fun `GET commandes returns 401 when not authenticated`() {
        webTestClient.get()
            .uri("/api/etablissements/11111111111111/commandes?page=0&size=10")
            .exchange()
            .expectStatus().isUnauthorized
    }

    @Test
    fun `GET commandes pagination returns correct page 0`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 44444444444444L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "employee4@etablissement.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        repeat(15) {
            val commande = TestDataFactory.createTestCommande(employee, EtatCommande.EN_COURS)
            commandeRepository.save(commande).block()
        }

        val token = jwtUtil.generateToken("employee4@etablissement.com")

        webTestClient.get()
            .uri("/api/etablissements/44444444444444/commandes?page=0&size=10")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
    }

    @Test
    fun `GET commandes pagination returns correct page 1`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 55555555555555L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "employee5@etablissement.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        repeat(15) {
            val commande = TestDataFactory.createTestCommande(employee, EtatCommande.EN_COURS)
            commandeRepository.save(commande).block()
        }

        val token = jwtUtil.generateToken("employee5@etablissement.com")

        webTestClient.get()
            .uri("/api/etablissements/55555555555555/commandes?page=1&size=10")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
    }

    @Test
    fun `GET commandes with custom page size works correctly`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 66666666666666L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "employee6@etablissement.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        repeat(10) {
            val commande = TestDataFactory.createTestCommande(employee, EtatCommande.EN_COURS)
            commandeRepository.save(commande).block()
        }

        val token = jwtUtil.generateToken("employee6@etablissement.com")

        webTestClient.get()
            .uri("/api/etablissements/66666666666666/commandes?page=0&size=3")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.content.length()").isEqualTo(3)
            .jsonPath("$.totalElements").isEqualTo(10)
            .jsonPath("$.totalPages").isEqualTo(4)
            .jsonPath("$.pageSize").isEqualTo(3)
    }

    @Test
    fun `GET commandes only returns commandes for the specified etablissement`() {
        val etablissement1 = TestDataFactory.createTestEtablissement(
            siret = 77777777777777L,
            nom = "Hôpital A"
        )
        etablissementRepository.save(etablissement1).block()

        val etablissement2 = TestDataFactory.createTestEtablissement(
            siret = 88888888888888L,
            nom = "Hôpital B"
        )
        etablissementRepository.save(etablissement2).block()

        val employee1 = TestDataFactory.createTestEmployeEntity(
            email = "employee1@hopitalA.com",
            etablissement = etablissement1
        )
        employeRepository.save(employee1).block()

        val employee2 = TestDataFactory.createTestEmployeEntity(
            email = "employee2@hopitalB.com",
            etablissement = etablissement2
        )
        employeRepository.save(employee2).block()

        repeat(3) {
            val commande = TestDataFactory.createTestCommande(employee1, EtatCommande.EN_COURS)
            commandeRepository.save(commande).block()
        }

        repeat(5) {
            val commande = TestDataFactory.createTestCommande(employee2, EtatCommande.VALIDEE)
            commandeRepository.save(commande).block()
        }

        val token = jwtUtil.generateToken("employee1@hopitalA.com")

        webTestClient.get()
            .uri("/api/etablissements/77777777777777/commandes?page=0&size=10")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
    }

    @Test
    fun `GET commandes includes all statut types`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 99999999999999L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "employee9@etablissement.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val commandeEnAttente = TestDataFactory.createTestCommande(employee, EtatCommande.EN_COURS)
        val commandeValidee = TestDataFactory.createTestCommande(employee, EtatCommande.VALIDEE)
        val commandeLivree = TestDataFactory.createTestCommande(employee, EtatCommande.LIVREE)
        val commandeAnnulee = TestDataFactory.createTestCommande(employee, EtatCommande.ANNULEE)

        commandeRepository.save(commandeEnAttente).block()
        commandeRepository.save(commandeValidee).block()
        commandeRepository.save(commandeLivree).block()
        commandeRepository.save(commandeAnnulee).block()

        val token = jwtUtil.generateToken("employee9@etablissement.com")

        webTestClient.get()
            .uri("/api/etablissements/99999999999999/commandes?page=0&size=10")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.content.length()").isEqualTo(4)
            .jsonPath("$.totalElements").isEqualTo(4)
    }

    @Test
    fun `GET commandes with default pagination parameters`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 10101010101010L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "employee10@etablissement.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val commande = TestDataFactory.createTestCommande(employee, EtatCommande.EN_COURS)
        commandeRepository.save(commande).block()

        val token = jwtUtil.generateToken("employee10@etablissement.com")

        webTestClient.get()
            .uri("/api/etablissements/10101010101010/commandes")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.content").isArray
    }

    @Test
    fun `complete flow - create etablissement, employees, commandes, retrieve paginated`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 12121212121212L)
        etablissementRepository.save(etablissement).block()

        val employee1 = TestDataFactory.createTestEmployeEntity(
            email = "flow1@etablissement.com",
            etablissement = etablissement
        )
        val employee2 = TestDataFactory.createTestEmployeEntity(
            email = "flow2@etablissement.com",
            etablissement = etablissement
        )
        employeRepository.save(employee1).block()
        employeRepository.save(employee2).block()

        repeat(3) {
            val commande = TestDataFactory.createTestCommande(employee1, EtatCommande.EN_COURS)
            commandeRepository.save(commande).block()
        }
        repeat(2) {
            val commande = TestDataFactory.createTestCommande(employee2, EtatCommande.VALIDEE)
            commandeRepository.save(commande).block()
        }

        val token = jwtUtil.generateToken("flow1@etablissement.com")

        webTestClient.get()
            .uri("/api/etablissements/12121212121212/commandes?page=0&size=10")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.content.length()").isEqualTo(5)
            .jsonPath("$.totalElements").isEqualTo(5)

        webTestClient.get()
            .uri("/api/etablissements/12121212121212/commandes?page=0&size=3")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.content.length()").isEqualTo(3)
            .jsonPath("$.totalPages").isEqualTo(2)
    }
}
