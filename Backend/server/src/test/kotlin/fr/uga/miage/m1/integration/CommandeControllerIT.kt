package fr.uga.miage.m1.integration

import fr.uga.miage.m1.models.CommandeEntity
import fr.uga.miage.m1.models.ReferenceEntity
import fr.uga.miage.m1.models.enums.EtatCommande
import fr.uga.miage.m1.request.AddToCartRequest
import fr.uga.miage.m1.responses.AddToCartResponse
import junit.framework.TestCase.assertTrue
import org.junit.jupiter.api.Test
import org.springframework.http.MediaType
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class CommandeControllerIT : BaseIntegrationTest() {


    @Test
    fun `GET my commandes returns 200 with paginated commandes`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 11111111111111L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "mycommandes@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        repeat(3) { index ->
            val commande = TestDataFactory.createTestCommande(
                employe = employee,
                etat = EtatCommande.EN_COURS,
                nCommande = 1000L + index
            )
            commandeRepository.save(commande).block()
        }

        val token = jwtUtil.generateToken("mycommandes@example.com")

        webTestClient.get()
            .uri("/api/commandes?page=0&size=10&typeOnly=false")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.content").isArray
            .jsonPath("$.content.length()").isEqualTo(3)
            .jsonPath("$.totalElements").isEqualTo(3)
            .jsonPath("$.totalPages").isEqualTo(1)
    }

    @Test
    fun `GET my commandes returns empty page when no commandes exist`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 22222222222222L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "nocommandes@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val token = jwtUtil.generateToken("nocommandes@example.com")

        webTestClient.get()
            .uri("/api/commandes?page=0&size=10&typeOnly=false")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.content").isEmpty
            .jsonPath("$.totalElements").isEqualTo(0)
            .jsonPath("$.totalPages").isEqualTo(0)
    }

    @Test
    fun `GET my commandes returns 401 when not authenticated`() {
        webTestClient.get()
            .uri("/api/commandes?page=0&size=10&typeOnly=false")
            .exchange()
            .expectStatus().isUnauthorized
    }

    @Test
    fun `GET my commandes pagination works with page 0`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 33333333333333L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "pagination@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        repeat(15) { index ->
            val commande = TestDataFactory.createTestCommande(
                employe = employee,
                etat = EtatCommande.EN_COURS,
                nCommande = 3000L + index
            )
            commandeRepository.save(commande).block()
        }

        val token = jwtUtil.generateToken("pagination@example.com")

        webTestClient.get()
            .uri("/api/commandes?page=0&size=10&typeOnly=false")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.content.length()").isEqualTo(10)
            .jsonPath("$.totalElements").isEqualTo(15)
            .jsonPath("$.totalPages").isEqualTo(2)
    }

    @Test
    fun `GET my commandes pagination works with page 1`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 44444444444444L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "pagination2@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        repeat(15) { index ->
            val commande = TestDataFactory.createTestCommande(
                employe = employee,
                etat = EtatCommande.EN_COURS,
                nCommande = 4000L + index
            )
            commandeRepository.save(commande).block()
        }

        val token = jwtUtil.generateToken("pagination2@example.com")

        webTestClient.get()
            .uri("/api/commandes?page=1&size=10&typeOnly=false")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.content.length()").isEqualTo(5)
            .jsonPath("$.totalElements").isEqualTo(15)
            .jsonPath("$.totalPages").isEqualTo(2)
    }

    @Test
    fun `GET my commandes only returns commandes for authenticated user`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 55555555555555L)
        etablissementRepository.save(etablissement).block()

        val employee1 = TestDataFactory.createTestEmployeEntity(
            email = "user1@example.com",
            etablissement = etablissement
        )
        val employee2 = TestDataFactory.createTestEmployeEntity(
            email = "user2@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee1).block()
        employeRepository.save(employee2).block()

        repeat(3) { index ->
            val commande = TestDataFactory.createTestCommande(
                employe = employee1,
                etat = EtatCommande.EN_COURS,
                nCommande = 5000L + index
            )
            commandeRepository.save(commande).block()
        }

        repeat(5) { index ->
            val commande = TestDataFactory.createTestCommande(
                employe = employee2,
                etat = EtatCommande.VALIDEE,
                nCommande = 5100L + index
            )
            commandeRepository.save(commande).block()
        }

        val token = jwtUtil.generateToken("user1@example.com")

        webTestClient.get()
            .uri("/api/commandes?page=0&size=10&typeOnly=false")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.content.length()").isEqualTo(3) // Only user1's commandes
            .jsonPath("$.totalElements").isEqualTo(3)
    }

    @Test
    fun `GET my commandes with typeOnly=true filters correctly`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 66666666666666L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "typeonly@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val commandeWithType1 = TestDataFactory.createTestCommande(
            employe = employee,
            etat = EtatCommande.EN_COURS,
            nCommande = 6001,
            nomType = "Commande Urgente"
        )
        val commandeWithType2 = TestDataFactory.createTestCommande(
            employe = employee,
            etat = EtatCommande.VALIDEE,
            nCommande = 6002,
            nomType = "Commande Standard"
        )

        val commandeNoType = TestDataFactory.createTestCommande(
            employe = employee,
            etat = EtatCommande.EN_COURS,
            nCommande = 6003,
            nomType = null
        )

        commandeRepository.save(commandeWithType1).block()
        commandeRepository.save(commandeWithType2).block()
        commandeRepository.save(commandeNoType).block()

        val token = jwtUtil.generateToken("typeonly@example.com")

        webTestClient.get()
            .uri("/api/commandes?page=0&size=10&typeOnly=true")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.content.length()").isEqualTo(2)
            .jsonPath("$.totalElements").isEqualTo(2)
    }

    @Test
    fun `GET commande by id returns 200 with detail when owned by user`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 77777777777777L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "detail@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val commande = TestDataFactory.createTestCommande(
            employe = employee,
            etat = EtatCommande.EN_COURS,
            nCommande = 7001,
            description = "Commande de test détaillée"
        )
        commandeRepository.save(commande).block()

        val token = jwtUtil.generateToken("detail@example.com")

        webTestClient.get()
            .uri("/api/commandes/7001")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
    }

    @Test
    fun `GET commande by id returns 404 when commande does not exist`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 88888888888888L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "notfound@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val token = jwtUtil.generateToken("notfound@example.com")

        webTestClient.get()
            .uri("/api/commandes/99999")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isNotFound
    }

    @Test
    fun `GET commande by id returns 404 when commande belongs to another user`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 99999999999999L)
        etablissementRepository.save(etablissement).block()

        val employee1 = TestDataFactory.createTestEmployeEntity(
            email = "owner@example.com",
            etablissement = etablissement
        )
        val employee2 = TestDataFactory.createTestEmployeEntity(
            email = "other@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee1).block()
        employeRepository.save(employee2).block()

        val commande = TestDataFactory.createTestCommande(
            employe = employee1,
            etat = EtatCommande.EN_COURS,
            nCommande = 9001
        )
        commandeRepository.save(commande).block()

        val token = jwtUtil.generateToken("other@example.com")

        webTestClient.get()
            .uri("/api/commandes/9001")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isNotFound
    }

    @Test
    fun `GET commande by id returns 401 when not authenticated`() {
        webTestClient.get()
            .uri("/api/commandes/12345")
            .exchange()
            .expectStatus().isUnauthorized
    }

    @Test
    fun `POST add to cart returns 401 when not authenticated`() {
        val addToCartRequest = AddToCartRequest(
            cip = 1234567L,
            quantite = 1
        )

        webTestClient.post()
            .uri("/api/commandes/cart")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(addToCartRequest)
            .exchange()
            .expectStatus().isUnauthorized
    }
    @Test
    fun `GET my panier returns 200 when active PANIER exists`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 15151515151515L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "panierok@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val panier = TestDataFactory.createTestCommande(
            employe = employee,
            etat = EtatCommande.PANIER,
            nCommande = 15001,
            description = "Mon panier"
        )
        commandeRepository.save(panier).block()

        val token = jwtUtil.generateToken("panierok@example.com")

        webTestClient.get()
            .uri("/api/commandes/panier")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isOk
    }

    @Test
    fun `GET my panier returns 404 when no active PANIER exists`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 16161616161616L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "nopanier@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val token = jwtUtil.generateToken("nopanier@example.com")

        webTestClient.get()
            .uri("/api/commandes/panier")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isNotFound
    }
    @Test
    fun `PUT set commande type returns 200 and updates nomType`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 17171717171717L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity(
            email = "settype@example.com",
            etablissement = etablissement
        )
        employeRepository.save(employee).block()

        val commande = TestDataFactory.createTestCommande(
            employe = employee,
            etat = EtatCommande.EN_COURS,
            nCommande = 17001,
            nomType = null
        )
        commandeRepository.save(commande).block()

        val token = jwtUtil.generateToken("settype@example.com")

        webTestClient.put()
            .uri("/api/commandes/17001/type")
            .header("Authorization", "Bearer $token")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(mapOf("nomType" to "Template A"))
            .exchange()
            .expectStatus().isOk


        val updated = commandeRepository.findById<CommandeEntity>(17001).block()!!
        assertEquals("Template A", updated.nomType)
    }

    @Test
    fun `PUT set commande type returns 404 when commande belongs to another user`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 18181818181818L)
        etablissementRepository.save(etablissement).block()

        val owner = TestDataFactory.createTestEmployeEntity("ownerType@example.com", "password123",etablissement)
        val other = TestDataFactory.createTestEmployeEntity("otherType@example.com", "password123",etablissement)
        employeRepository.save(owner).block()
        employeRepository.save(other).block()

        val commande = TestDataFactory.createTestCommande(
            employe = owner,
            etat = EtatCommande.EN_COURS,
            nCommande = 18001,
            nomType = null
        )
        commandeRepository.save(commande).block()

        val token = jwtUtil.generateToken("otherType@example.com")

        webTestClient.put()
            .uri("/api/commandes/18001/type")
            .header("Authorization", "Bearer $token")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(mapOf("nomType" to "Hacked"))
            .exchange()
            .expectStatus().isNotFound
    }
    @Test
    fun `POST validate panier returns 404 when no panier exists`() {
        val etablissement = TestDataFactory.createTestEtablissement(siret = 23232323232323L)
        etablissementRepository.save(etablissement).block()

        val employee = TestDataFactory.createTestEmployeEntity("validate404@example.com", "password123",etablissement)
        employeRepository.save(employee).block()

        val token = jwtUtil.generateToken("validate404@example.com")

        webTestClient.post()
            .uri("/api/commandes/panier/validate")
            .header("Authorization", "Bearer $token")
            .exchange()
            .expectStatus().isNotFound
    }


}
