package fr.uga.miage.m1.domain.models

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour LigneValidationStatus")
class ValidatePanierResultTest {

    @Test
    fun `devrait avoir trois valeurs d'enum`() {
        val values = LigneValidationStatus.values()

        assertEquals(3, values.size)
    }

    @Test
    fun `devrait contenir COMPLETE`() {
        val status = LigneValidationStatus.COMPLETE

        assertNotNull(status)
        assertEquals("COMPLETE", status.name)
    }

    @Test
    fun `devrait contenir PARTIAL`() {
        val status = LigneValidationStatus.PARTIAL

        assertNotNull(status)
        assertEquals("PARTIAL", status.name)
    }

    @Test
    fun `devrait contenir OUT_OF_STOCK`() {
        val status = LigneValidationStatus.OUT_OF_STOCK

        assertNotNull(status)
        assertEquals("OUT_OF_STOCK", status.name)
    }

    @Test
    fun `devrait récupérer un statut par son nom`() {
        val status = LigneValidationStatus.valueOf("COMPLETE")

        assertEquals(LigneValidationStatus.COMPLETE, status)
    }

    @Test
    fun `devrait comparer les statuts correctement`() {
        val complete1 = LigneValidationStatus.COMPLETE
        val complete2 = LigneValidationStatus.COMPLETE
        val partial = LigneValidationStatus.PARTIAL

        assertEquals(complete1, complete2)
        assertNotEquals(complete1, partial)
    }

    @Test
    fun `devrait avoir un ordinal correct pour chaque valeur`() {
        assertEquals(0, LigneValidationStatus.COMPLETE.ordinal)
        assertEquals(1, LigneValidationStatus.PARTIAL.ordinal)
        assertEquals(2, LigneValidationStatus.OUT_OF_STOCK.ordinal)
    }

    @Test
    fun `devrait pouvoir utiliser dans un when`() {
        val status = LigneValidationStatus.COMPLETE

        val message = when (status) {
            LigneValidationStatus.COMPLETE -> "Livraison complète"
            LigneValidationStatus.PARTIAL -> "Livraison partielle"
            LigneValidationStatus.OUT_OF_STOCK -> "Rupture de stock"
        }

        assertEquals("Livraison complète", message)
    }

    @Test
    fun `devrait pouvoir être utilisé dans une collection`() {
        val statuses = setOf(
            LigneValidationStatus.COMPLETE,
            LigneValidationStatus.PARTIAL,
            LigneValidationStatus.OUT_OF_STOCK
        )

        assertEquals(3, statuses.size)
    }

    @Test
    fun `devrait pouvoir filtrer par statut`() {
        val lignes = listOf(
            LigneValidationStatus.COMPLETE,
            LigneValidationStatus.PARTIAL,
            LigneValidationStatus.COMPLETE,
            LigneValidationStatus.OUT_OF_STOCK
        )

        val completes = lignes.count { it == LigneValidationStatus.COMPLETE }
        val partielles = lignes.count { it == LigneValidationStatus.PARTIAL }

        assertEquals(2, completes)
        assertEquals(1, partielles)
    }
}
