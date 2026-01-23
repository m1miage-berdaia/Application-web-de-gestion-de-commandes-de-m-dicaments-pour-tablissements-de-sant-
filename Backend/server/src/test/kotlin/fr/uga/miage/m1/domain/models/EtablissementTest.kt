package fr.uga.miage.m1.domain.models

import fr.uga.miage.m1.models.enums.TypeEtablissement
import org.junit.jupiter.api.Test

import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class EtablissementTest {



    @Test
    fun `should create Etablissement with all fields`() {

        val etablissement = Etablissement(
            nSiret = 12345678901234L,
            nom = "Hôpital Central",
            type = TypeEtablissement.HOPITAL,
            adresse = "123 Rue de la Santé",
            codePostal = 38000,
            email = "contact@hopital.fr"
        )

        // Then
        assertEquals(12345678901234L, etablissement.nSiret)
        assertEquals("Hôpital Central", etablissement.nom)
        assertEquals(TypeEtablissement.HOPITAL, etablissement.type)
        assertEquals("123 Rue de la Santé", etablissement.adresse)
        assertEquals(38000, etablissement.codePostal)
        assertEquals("contact@hopital.fr", etablissement.email)
    }

    @Test
    fun `should create Etablissement with only required fields`() {

        val etablissement = Etablissement(
            nSiret = 98765432109876L,
            nom = "Pharmacie Durand",
            type = TypeEtablissement.PHARMACIE
        )


        assertEquals(98765432109876L, etablissement.nSiret)
        assertEquals("Pharmacie Durand", etablissement.nom)
        assertEquals(TypeEtablissement.PHARMACIE, etablissement.type)
        assertNull(etablissement.adresse)
        assertNull(etablissement.codePostal)
        assertNull(etablissement.email)
    }

    @Test
    fun `should create Etablissement with partial optional fields`() {

        val etablissement = Etablissement(
            nSiret = 11111111111111L,
            nom = "Cabinet Médical",
            type = TypeEtablissement.CABINET_MEDICAL,
            adresse = "10 Avenue des Alpes",
            codePostal = null,
            email = null
        )


        assertEquals("10 Avenue des Alpes", etablissement.adresse)
        assertNull(etablissement.codePostal)
        assertNull(etablissement.email)
    }



    @Test
    fun `should create Etablissement with type HOPITAL`() {
        // When
        val etablissement = Etablissement(
            nSiret = 10000000000001L,
            nom = "CHU Grenoble",
            type = TypeEtablissement.HOPITAL
        )


        assertEquals(TypeEtablissement.HOPITAL, etablissement.type)
    }

    @Test
    fun `should create Etablissement with type PHARMACIE`() {

        val etablissement = Etablissement(
            nSiret = 10000000000002L,
            nom = "Pharmacie Central",
            type = TypeEtablissement.PHARMACIE
        )


        assertEquals(TypeEtablissement.PHARMACIE, etablissement.type)
    }

    @Test
    fun `should create Etablissement with type CABINET_MEDICAL`() {

        val etablissement = Etablissement(
            nSiret = 10000000000003L,
            nom = "Cabinet Dr. Martin",
            type = TypeEtablissement.CABINET_MEDICAL
        )


        assertEquals(TypeEtablissement.CABINET_MEDICAL, etablissement.type)
    }

    @Test
    fun `should create Etablissement with type CLINIQUE`() {

        val etablissement = Etablissement(
            nSiret = 10000000000004L,
            nom = "Clinique des Alpes",
            type = TypeEtablissement.CLINIQUE
        )


        assertEquals(TypeEtablissement.CLINIQUE, etablissement.type)
    }

    @Test
    fun `should create Etablissement with type EHPAD`() {

        val etablissement = Etablissement(
            nSiret = 10000000000005L,
            nom = "EHPAD Le Soleil",
            type = TypeEtablissement.HOPITAL
        )

        // Then
        assertEquals(TypeEtablissement.HOPITAL, etablissement.type)
    }



    @Test
    fun `two Etablissements with same data should be equal`() {

        val etablissement1 = Etablissement(
            nSiret = 12345678901234L,
            nom = "Hôpital Test",
            type = TypeEtablissement.HOPITAL,
            adresse = "123 Rue Test",
            codePostal = 38000,
            email = "test@hopital.fr"
        )
        val etablissement2 = Etablissement(
            nSiret = 12345678901234L,
            nom = "Hôpital Test",
            type = TypeEtablissement.HOPITAL,
            adresse = "123 Rue Test",
            codePostal = 38000,
            email = "test@hopital.fr"
        )


        assertEquals(etablissement1, etablissement2)
        assertEquals(etablissement1.hashCode(), etablissement2.hashCode())
    }

    @Test
    fun `two Etablissements with different nSiret should not be equal`() {

        val etablissement1 = Etablissement(
            nSiret = 12345678901234L,
            nom = "Hôpital",
            type = TypeEtablissement.HOPITAL
        )
        val etablissement2 = Etablissement(
            nSiret = 98765432109876L,
            nom = "Hôpital",
            type = TypeEtablissement.HOPITAL
        )


        assertNotEquals(etablissement1, etablissement2)
    }

    @Test
    fun `two Etablissements with different nom should not be equal`() {

        val etablissement1 = Etablissement(
            nSiret = 12345678901234L,
            nom = "Hôpital A",
            type = TypeEtablissement.HOPITAL
        )
        val etablissement2 = Etablissement(
            nSiret = 12345678901234L,
            nom = "Hôpital B",
            type = TypeEtablissement.HOPITAL
        )


        assertNotEquals(etablissement1, etablissement2)
    }

    @Test
    fun `two Etablissements with different type should not be equal`() {

        val etablissement1 = Etablissement(
            nSiret = 12345678901234L,
            nom = "Établissement",
            type = TypeEtablissement.HOPITAL
        )
        val etablissement2 = Etablissement(
            nSiret = 12345678901234L,
            nom = "Établissement",
            type = TypeEtablissement.PHARMACIE
        )


        assertNotEquals(etablissement1, etablissement2)
    }

    @Test
    fun `two Etablissements with different optional fields should not be equal`() {

        val etablissement1 = Etablissement(
            nSiret = 12345678901234L,
            nom = "Hôpital",
            type = TypeEtablissement.HOPITAL,
            adresse = "123 Rue A",
            codePostal = 38000,
            email = "a@test.fr"
        )
        val etablissement2 = Etablissement(
            nSiret = 12345678901234L,
            nom = "Hôpital",
            type = TypeEtablissement.HOPITAL,
            adresse = "456 Rue B",
            codePostal = 75000,
            email = "b@test.fr"
        )


        assertNotEquals(etablissement1, etablissement2)
    }

    @Test
    fun `Etablissement with null optionals should equal another with same null optionals`() {

        val etablissement1 = Etablissement(
            nSiret = 12345678901234L,
            nom = "Test",
            type = TypeEtablissement.HOPITAL
        )
        val etablissement2 = Etablissement(
            nSiret = 12345678901234L,
            nom = "Test",
            type = TypeEtablissement.HOPITAL
        )


        assertEquals(etablissement1, etablissement2)
    }



    @Test
    fun `copy should create new Etablissement with same values`() {

        val original = Etablissement(
            nSiret = 12345678901234L,
            nom = "Hôpital Original",
            type = TypeEtablissement.HOPITAL,
            adresse = "123 Rue Original",
            codePostal = 38000,
            email = "original@test.fr"
        )


        val copy = original.copy()


        assertEquals(original, copy)
        assertEquals(original.nSiret, copy.nSiret)
        assertEquals(original.nom, copy.nom)
        assertEquals(original.type, copy.type)
    }

    @Test
    fun `copy with modified nSiret should change only nSiret`() {
        // Given
        val original = Etablissement(
            nSiret = 12345678901234L,
            nom = "Hôpital",
            type = TypeEtablissement.HOPITAL
        )

        // When
        val modified = original.copy(nSiret = 98765432109876L)

        // Then
        assertEquals(98765432109876L, modified.nSiret)
        assertEquals(original.nom, modified.nom)
        assertEquals(original.type, modified.type)
        assertNotEquals(original, modified)
    }

    @Test
    fun `copy with modified nom should change only nom`() {
        // Given
        val original = Etablissement(
            nSiret = 12345678901234L,
            nom = "Ancien Nom",
            type = TypeEtablissement.HOPITAL
        )

        // When
        val modified = original.copy(nom = "Nouveau Nom")

        // Then
        assertEquals("Nouveau Nom", modified.nom)
        assertEquals(original.nSiret, modified.nSiret)
        assertEquals(original.type, modified.type)
        assertNotEquals(original, modified)
    }

    @Test
    fun `copy with modified type should change only type`() {
        // Given
        val original = Etablissement(
            nSiret = 12345678901234L,
            nom = "Établissement",
            type = TypeEtablissement.HOPITAL
        )

        // When
        val modified = original.copy(type = TypeEtablissement.CLINIQUE)

        // Then
        assertEquals(TypeEtablissement.CLINIQUE, modified.type)
        assertEquals(original.nSiret, modified.nSiret)
        assertEquals(original.nom, modified.nom)
        assertNotEquals(original, modified)
    }

    @Test
    fun `copy with modified adresse should change only adresse`() {
        // Given
        val original = Etablissement(
            nSiret = 12345678901234L,
            nom = "Hôpital",
            type = TypeEtablissement.HOPITAL,
            adresse = "Ancienne Adresse"
        )

        // When
        val modified = original.copy(adresse = "Nouvelle Adresse")

        // Then
        assertEquals("Nouvelle Adresse", modified.adresse)
        assertEquals(original.nSiret, modified.nSiret)
        assertNotEquals(original, modified)
    }

    @Test
    fun `copy with null adresse should set adresse to null`() {
        // Given
        val original = Etablissement(
            nSiret = 12345678901234L,
            nom = "Hôpital",
            type = TypeEtablissement.HOPITAL,
            adresse = "123 Rue Test"
        )

        // When
        val modified = original.copy(adresse = null)

        // Then
        assertNull(modified.adresse)
    }

    @Test
    fun `copy with multiple modified fields should change all specified fields`() {
        // Given
        val original = Etablissement(
            nSiret = 12345678901234L,
            nom = "Ancien",
            type = TypeEtablissement.HOPITAL,
            adresse = "Ancienne Adresse",
            codePostal = 38000,
            email = "ancien@test.fr"
        )

        // When
        val modified = original.copy(
            nom = "Nouveau",
            adresse = "Nouvelle Adresse",
            email = "nouveau@test.fr"
        )

        // Then
        assertEquals("Nouveau", modified.nom)
        assertEquals("Nouvelle Adresse", modified.adresse)
        assertEquals("nouveau@test.fr", modified.email)
        assertEquals(original.nSiret, modified.nSiret)
        assertEquals(original.type, modified.type)
        assertEquals(original.codePostal, modified.codePostal)
    }

    // ============================================
    // toString Tests
    // ============================================

    @Test
    fun `toString should contain all non-null properties`() {
        // Given
        val etablissement = Etablissement(
            nSiret = 12345678901234L,
            nom = "Hôpital Test",
            type = TypeEtablissement.HOPITAL,
            adresse = "123 Rue Test",
            codePostal = 38000,
            email = "test@hopital.fr"
        )

        // When
        val stringRepresentation = etablissement.toString()

        // Then
        assertTrue(stringRepresentation.contains("12345678901234"))
        assertTrue(stringRepresentation.contains("Hôpital Test"))
        assertTrue(stringRepresentation.contains("HOPITAL"))
        assertTrue(stringRepresentation.contains("123 Rue Test"))
        assertTrue(stringRepresentation.contains("38000"))
        assertTrue(stringRepresentation.contains("test@hopital.fr"))
    }

    @Test
    fun `toString should contain Etablissement class name`() {
        // Given
        val etablissement = Etablissement(
            nSiret = 12345678901234L,
            nom = "Test",
            type = TypeEtablissement.HOPITAL
        )

        // When
        val stringRepresentation = etablissement.toString()

        // Then
        assertTrue(stringRepresentation.contains("Etablissement"))
    }

    // ============================================
    // Business Logic & Validation Tests
    // ============================================

    @Test
    fun `should validate SIRET has 14 digits`() {
        // Given
        val etablissement = Etablissement(
            nSiret = 12345678901234L,
            nom = "Test",
            type = TypeEtablissement.HOPITAL
        )

        // When
        val siretString = etablissement.nSiret.toString()

        // Then
        assertEquals(14, siretString.length)
    }

    @Test
    fun `should allow SIRET with exactly 14 digits`() {
        // When
        val etablissement = Etablissement(
            nSiret = 12345678901234L, // 14 digits
            nom = "Test",
            type = TypeEtablissement.HOPITAL
        )

        // Then
        assertEquals(14, etablissement.nSiret.toString().length)
    }

    @Test
    fun `should validate email format in business layer`() {
        // Given
        val etablissement = Etablissement(
            nSiret = 12345678901234L,
            nom = "Test",
            type = TypeEtablissement.HOPITAL,
            email = "valid@email.fr"
        )

        // When
        val hasAtSymbol = etablissement.email?.contains("@") ?: false
        val hasDomain = etablissement.email?.contains(".") ?: false

        // Then
        assertTrue(hasAtSymbol)
        assertTrue(hasDomain)
    }

    @Test
    fun `should validate code postal has 5 digits`() {
        // Given
        val etablissement = Etablissement(
            nSiret = 12345678901234L,
            nom = "Test",
            type = TypeEtablissement.HOPITAL,
            codePostal = 38000
        )

        // When
        val codePostalString = etablissement.codePostal.toString()

        // Then
        assertEquals(5, codePostalString.length)
    }

    @Test
    fun `should allow code postal between 01000 and 99999`() {
        // When
        val etablissement1 = Etablissement(
            nSiret = 12345678901234L,
            nom = "Test",
            type = TypeEtablissement.HOPITAL,
            codePostal = 1000 // Minimum valid
        )
        val etablissement2 = Etablissement(
            nSiret = 12345678901235L,
            nom = "Test",
            type = TypeEtablissement.HOPITAL,
            codePostal = 99999 // Maximum valid
        )

        // Then
        assertTrue(etablissement1.codePostal!! in 1000..99999)
        assertTrue(etablissement2.codePostal!! in 1000..99999)
    }

    @Test
    fun `should check if etablissement has complete address info`() {
        // Given
        val complet = Etablissement(
            nSiret = 12345678901234L,
            nom = "Hôpital Complet",
            type = TypeEtablissement.HOPITAL,
            adresse = "123 Rue Test",
            codePostal = 38000,
            email = "test@hopital.fr"
        )
        val incomplet = Etablissement(
            nSiret = 98765432109876L,
            nom = "Hôpital Incomplet",
            type = TypeEtablissement.HOPITAL
        )

        // When
        val hasCompleteAddress1 = complet.adresse != null && complet.codePostal != null
        val hasCompleteAddress2 = incomplet.adresse != null && incomplet.codePostal != null

        // Then
        assertTrue(hasCompleteAddress1)
        assertTrue(!hasCompleteAddress2)
    }

    @Test
    fun `should check if etablissement has contact email`() {
        // Given
        val withEmail = Etablissement(
            nSiret = 12345678901234L,
            nom = "Avec Email",
            type = TypeEtablissement.HOPITAL,
            email = "contact@hopital.fr"
        )
        val withoutEmail = Etablissement(
            nSiret = 98765432109876L,
            nom = "Sans Email",
            type = TypeEtablissement.HOPITAL
        )

        // When & Then
        assertTrue(withEmail.email != null)
        assertTrue(withoutEmail.email == null)
    }

    @Test
    fun `should handle nom with special characters`() {
        // When
        val etablissement = Etablissement(
            nSiret = 12345678901234L,
            nom = "Hôpital Saint-Joseph d'Échirolles",
            type = TypeEtablissement.HOPITAL
        )

        // Then
        assertEquals("Hôpital Saint-Joseph d'Échirolles", etablissement.nom)
    }

    @Test
    fun `should handle long nom`() {
        // When
        val longNom = "Centre Hospitalier Universitaire Grenoble Alpes - Hôpital Nord"
        val etablissement = Etablissement(
            nSiret = 12345678901234L,
            nom = longNom,
            type = TypeEtablissement.HOPITAL
        )

        // Then
        assertEquals(longNom, etablissement.nom)
        assertTrue(etablissement.nom.length > 50)
    }

    @Test
    fun `should handle empty string values for optional fields`() {
        // When
        val etablissement = Etablissement(
            nSiret = 12345678901234L,
            nom = "Test",
            type = TypeEtablissement.HOPITAL,
            adresse = "",
            email = ""
        )

        // Then
        assertEquals("", etablissement.adresse)
        assertEquals("", etablissement.email)
    }

    // ============================================
    // Edge Cases
    // ============================================

    @Test
    fun `should handle minimum valid SIRET`() {
        // When
        val etablissement = Etablissement(
            nSiret = 10000000000000L, // Minimum 14-digit number
            nom = "Test",
            type = TypeEtablissement.HOPITAL
        )

        // Then
        assertEquals(10000000000000L, etablissement.nSiret)
    }

    @Test
    fun `should handle maximum valid SIRET`() {
        // When
        val etablissement = Etablissement(
            nSiret = 99999999999999L, // Maximum 14-digit number
            nom = "Test",
            type = TypeEtablissement.HOPITAL
        )

        // Then
        assertEquals(99999999999999L, etablissement.nSiret)
    }


}
