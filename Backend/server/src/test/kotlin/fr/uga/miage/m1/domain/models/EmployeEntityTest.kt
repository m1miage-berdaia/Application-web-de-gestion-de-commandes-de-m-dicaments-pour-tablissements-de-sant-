package fr.uga.miage.m1.models

import io.mockk.mockk
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour EmployeEntity")
class EmployeEntityTest {

    private fun createEtablissementMock(): EtablissementEntity {
        return mockk<EtablissementEntity>(relaxed = true)
    }

    private fun createCommandeMock(): CommandeEntity {
        return mockk<CommandeEntity>(relaxed = true)
    }

    @Test
    fun `devrait créer une instance avec tous les attributs`() {
        val etablissement = createEtablissementMock()
        val commande1 = createCommandeMock()
        val commande2 = createCommandeMock()

        val employe = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            commandes = setOf(commande1, commande2),
            encryptedPassword = "\$2a\$10\$hashedPassword"
        )

        assertEquals(1L, employe.idEmploye)
        assertEquals("Dupont", employe.nomEmploye)
        assertEquals("Jean", employe.prenomEmploye)
        assertEquals("jean.dupont@test.fr", employe.email)
        assertEquals(123456789, employe.telephone)
        assertEquals(etablissement, employe.etablissement)
        assertEquals(2, employe.commandes.size)
        assertEquals("\$2a\$10\$hashedPassword", employe.encryptedPassword)
    }

    @Test
    fun `devrait créer une instance avec ID null`() {
        val etablissement = createEtablissementMock()

        val employe = EmployeEntity(
            idEmploye = null,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "\$2a\$10\$hashedPassword"
        )

        assertNull(employe.idEmploye)
    }

    @Test
    fun `devrait créer une instance avec Set vide de commandes par défaut`() {
        val etablissement = createEtablissementMock()

        val employe = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "\$2a\$10\$hashedPassword"
        )

        assertTrue(employe.commandes.isEmpty())
    }

    @Test
    fun `equals devrait être basé uniquement sur idEmploye`() {
        val etablissement1 = createEtablissementMock()
        val etablissement2 = createEtablissementMock()

        val employe1 = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement1,
            encryptedPassword = "password1"
        )

        val employe2 = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Martin",  // Nom différent
            prenomEmploye = "Pierre",  // Prénom différent
            email = "pierre.martin@test.fr",  // Email différent
            telephone = 987654321,  // Téléphone différent
            etablissement = etablissement2,  // Établissement différent
            encryptedPassword = "password2"  // Password différent
        )

        assertEquals(employe1, employe2)  // Égaux car même idEmploye
    }

    @Test
    fun `equals devrait distinguer deux employés avec ID différents`() {
        val etablissement = createEtablissementMock()

        val employe1 = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password"
        )

        val employe2 = EmployeEntity(
            idEmploye = 2L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password"
        )

        assertNotEquals(employe1, employe2)
    }

    @Test
    fun `equals devrait retourner true pour la même instance`() {
        val etablissement = createEtablissementMock()

        val employe = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password"
        )

        assertEquals(employe, employe)
    }

    @Test
    fun `equals devrait retourner false pour null`() {
        val etablissement = createEtablissementMock()

        val employe = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password"
        )

        assertNotEquals(employe, null)
    }

    @Test
    fun `equals devrait retourner false pour un objet d'un autre type`() {
        val etablissement = createEtablissementMock()

        val employe = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password"
        )

        assertNotEquals(employe, "String")
        assertNotEquals(employe, 1L)
    }

    @Test
    fun `equals devrait gérer le cas où les deux ID sont null`() {
        val etablissement = createEtablissementMock()

        val employe1 = EmployeEntity(
            idEmploye = null,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password"
        )

        val employe2 = EmployeEntity(
            idEmploye = null,
            nomEmploye = "Martin",
            prenomEmploye = "Pierre",
            email = "pierre.martin@test.fr",
            telephone = 987654321,
            etablissement = etablissement,
            encryptedPassword = "password2"
        )

        assertEquals(employe1, employe2)  // Égaux car les deux ID sont null
    }

    @Test
    fun `equals devrait distinguer null ID et non-null ID`() {
        val etablissement = createEtablissementMock()

        val employe1 = EmployeEntity(
            idEmploye = null,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password"
        )

        val employe2 = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password"
        )

        assertNotEquals(employe1, employe2)
    }

    @Test
    fun `hashCode devrait être basé uniquement sur idEmploye`() {
        val etablissement1 = createEtablissementMock()
        val etablissement2 = createEtablissementMock()

        val employe1 = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement1,
            encryptedPassword = "password1"
        )

        val employe2 = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Martin",
            prenomEmploye = "Pierre",
            email = "pierre.martin@test.fr",
            telephone = 987654321,
            etablissement = etablissement2,
            encryptedPassword = "password2"
        )

        assertEquals(employe1.hashCode(), employe2.hashCode())
    }

    @Test
    fun `hashCode devrait être différent pour des ID différents`() {
        val etablissement = createEtablissementMock()

        val employe1 = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password"
        )

        val employe2 = EmployeEntity(
            idEmploye = 2L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password"
        )

        assertNotEquals(employe1.hashCode(), employe2.hashCode())
    }

    @Test
    fun `hashCode devrait retourner 0 si idEmploye est null`() {
        val etablissement = createEtablissementMock()

        val employe = EmployeEntity(
            idEmploye = null,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password"
        )

        assertEquals(0, employe.hashCode())
    }

    @Test
    fun `devrait copier avec modification du nom`() {
        val etablissement = createEtablissementMock()

        val original = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password"
        )

        val copie = original.copy(nomEmploye = "Martin")

        assertEquals("Martin", copie.nomEmploye)
        assertEquals("Dupont", original.nomEmploye)
    }

    @Test
    fun `devrait copier avec modification du prénom`() {
        val etablissement = createEtablissementMock()

        val original = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password"
        )

        val copie = original.copy(prenomEmploye = "Pierre")

        assertEquals("Pierre", copie.prenomEmploye)
        assertEquals("Jean", original.prenomEmploye)
    }

    @Test
    fun `devrait copier avec modification du téléphone`() {
        val etablissement = createEtablissementMock()

        val original = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password"
        )

        val copie = original.copy(telephone = 987654321)

        assertEquals(987654321, copie.telephone)
        assertEquals(123456789, original.telephone)
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val etablissement = createEtablissementMock()
        val commande = createCommandeMock()

        val employe = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            commandes = setOf(commande),
            encryptedPassword = "\$2a\$10\$hashedPassword"
        )

        val (id, nom, prenom, email, tel, etab, cmds, pwd) = employe

        assertEquals(1L, id)
        assertEquals("Dupont", nom)
        assertEquals("Jean", prenom)
        assertEquals("jean.dupont@test.fr", email)
        assertEquals(123456789, tel)
        assertEquals(etablissement, etab)
        assertEquals(setOf(commande), cmds)
        assertEquals("\$2a\$10\$hashedPassword", pwd)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val etablissement = createEtablissementMock()

        val employe = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "\$2a\$10\$hashedPassword"
        )

        val toString = employe.toString()

        assertTrue(toString.contains("idEmploye=1"))
        assertTrue(toString.contains("nomEmploye=Dupont"))
        assertTrue(toString.contains("prenomEmploye=Jean"))
        assertTrue(toString.contains("email=jean.dupont@test.fr"))
    }

    @Test
    fun `devrait accepter un nom vide`() {
        val etablissement = createEtablissementMock()

        val employe = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "",
            prenomEmploye = "Jean",
            email = "jean@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password"
        )

        assertEquals("", employe.nomEmploye)
    }

    @Test
    fun `devrait accepter un prénom vide`() {
        val etablissement = createEtablissementMock()

        val employe = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "",
            email = "dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password"
        )

        assertEquals("", employe.prenomEmploye)
    }

    @Test
    fun `devrait gérer différents formats d'email`() {
        val etablissement = createEtablissementMock()
        val emails = listOf(
            "simple@test.fr",
            "prenom.nom@entreprise.com",
            "employe+info@pharmacie.org",
            "admin@sub.domain.co.uk"
        )

        emails.forEachIndexed { index, email ->
            val employe = EmployeEntity(
                idEmploye = index.toLong(),
                nomEmploye = "Nom$index",
                prenomEmploye = "Prenom$index",
                email = email,
                telephone = 123456789,
                etablissement = etablissement,
                encryptedPassword = "password"
            )

            assertEquals(email, employe.email)
        }
    }

    @Test
    fun `devrait gérer différents numéros de téléphone`() {
        val etablissement = createEtablissementMock()
        val telephones = listOf(123456789, 987654321, 111111111, 999999999)

        telephones.forEachIndexed { index, tel ->
            val employe = EmployeEntity(
                idEmploye = index.toLong(),
                nomEmploye = "Nom",
                prenomEmploye = "Prenom",
                email = "test$index@test.fr",
                telephone = tel,
                etablissement = etablissement,
                encryptedPassword = "password"
            )

            assertEquals(tel, employe.telephone)
        }
    }

    @Test
    fun `devrait gérer plusieurs commandes`() {
        val etablissement = createEtablissementMock()
        val cmd1 = createCommandeMock()
        val cmd2 = createCommandeMock()
        val cmd3 = createCommandeMock()

        val employe = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            commandes = setOf(cmd1, cmd2, cmd3),
            encryptedPassword = "password"
        )

        assertEquals(3, employe.commandes.size)
    }

    @Test
    fun `le Set de commandes ne devrait pas contenir de doublons`() {
        val etablissement = createEtablissementMock()
        val commande = createCommandeMock()

        val employe = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            commandes = setOf(commande, commande, commande),
            encryptedPassword = "password"
        )

        assertEquals(1, employe.commandes.size)
    }

    @Test
    fun `devrait pouvoir utiliser l'entité dans une HashMap`() {
        val etablissement = createEtablissementMock()

        val employe1 = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password1"
        )

        val employe2 = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Martin",  // Même ID, nom différent
            prenomEmploye = "Pierre",
            email = "pierre.martin@test.fr",
            telephone = 987654321,
            etablissement = etablissement,
            encryptedPassword = "password2"
        )

        val map = hashMapOf<EmployeEntity, String>()
        map[employe1] = "Premier"
        map[employe2] = "Second"  // Devrait écraser car même idEmploye

        assertEquals(1, map.size)
        assertEquals("Second", map[employe1])
    }

    @Test
    fun `devrait pouvoir utiliser l'entité dans un HashSet`() {
        val etablissement = createEtablissementMock()

        val employe1 = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean1@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password1"
        )

        val employe2 = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Martin",
            prenomEmploye = "Pierre",
            email = "jean2@test.fr",
            telephone = 987654321,
            etablissement = etablissement,
            encryptedPassword = "password2"
        )

        val employe3 = EmployeEntity(
            idEmploye = 2L,
            nomEmploye = "Durand",
            prenomEmploye = "Paul",
            email = "paul@test.fr",
            telephone = 555555555,
            etablissement = etablissement,
            encryptedPassword = "password3"
        )

        val set = hashSetOf(employe1, employe2, employe3)

        assertEquals(2, set.size)  // employe1 et employe2 sont identiques (même ID)
    }

    @Test
    fun `devrait gérer un mot de passe BCrypt`() {
        val etablissement = createEtablissementMock()
        val bcryptPassword = "\$2a\$10\$N9qo8uLOickgx2ZMRZoMye/Wz.JvzTdQ8.2wJmIVLEhRqzZzxZxZK"

        val employe = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = bcryptPassword
        )

        assertEquals(bcryptPassword, employe.encryptedPassword)
        assertTrue(employe.encryptedPassword.startsWith("\$2a\$"))
    }

    @Test
    fun `devrait créer plusieurs employés pour le même établissement`() {
        val etablissement = createEtablissementMock()

        val employe1 = EmployeEntity(
            idEmploye = 1L,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = "jean.dupont@test.fr",
            telephone = 123456789,
            etablissement = etablissement,
            encryptedPassword = "password1"
        )

        val employe2 = EmployeEntity(
            idEmploye = 2L,
            nomEmploye = "Martin",
            prenomEmploye = "Pierre",
            email = "pierre.martin@test.fr",
            telephone = 987654321,
            etablissement = etablissement,
            encryptedPassword = "password2"
        )

        assertEquals(etablissement, employe1.etablissement)
        assertEquals(etablissement, employe2.etablissement)
        assertNotEquals(employe1, employe2)
    }
}
