package fr.uga.miage.m1.domain.models

import org.junit.jupiter.api.Test

import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

class CommandeWithLignesAndReferencesTest {



    @Test
    fun `should create CommandeWithLignesAndReferences with valid data`() {

        val lignes = listOf(
            LigneWithReference(
                idLigneCommande = 1L,
                quantite = 5,
                prixDAchat = 10.50,
                referenceCip = 1234567L,
                referenceLibelle = "Doliprane 1000mg",
                referenceStockPhysique = 100
            )
        )

        // When
        val commande = CommandeWithLignesAndReferences(
            nCommande = 12345L,
            lignes = lignes
        )


        assertEquals(12345L, commande.nCommande)
        assertEquals(1, commande.lignes.size)
        assertEquals(lignes, commande.lignes)
    }

    @Test
    fun `should create CommandeWithLignesAndReferences with empty lignes list`() {

        val commande = CommandeWithLignesAndReferences(
            nCommande = 99999L,
            lignes = emptyList()
        )

        // Then
        assertEquals(99999L, commande.nCommande)
        assertTrue(commande.lignes.isEmpty())
    }

    @Test
    fun `should create CommandeWithLignesAndReferences with multiple lignes`() {
        val lignes = listOf(
            LigneWithReference(1L, 5, 10.50, 1111111L, "Produit A", 100),
            LigneWithReference(2L, 3, 8.99, 2222222L, "Produit B", 50),
            LigneWithReference(3L, 10, 15.75, 3333333L, "Produit C", 200)
        )


        val commande = CommandeWithLignesAndReferences(
            nCommande = 54321L,
            lignes = lignes
        )


        assertEquals(54321L, commande.nCommande)
        assertEquals(3, commande.lignes.size)
        assertEquals("Produit A", commande.lignes[0].referenceLibelle)
        assertEquals("Produit B", commande.lignes[1].referenceLibelle)
        assertEquals("Produit C", commande.lignes[2].referenceLibelle)
    }

    @Test
    fun `two CommandeWithLignesAndReferences with same data should be equal`() {

        val lignes1 = listOf(
            LigneWithReference(1L, 5, 10.50, 1234567L, "Doliprane", 100)
        )
        val lignes2 = listOf(
            LigneWithReference(1L, 5, 10.50, 1234567L, "Doliprane", 100)
        )


        val commande1 = CommandeWithLignesAndReferences(12345L, lignes1)
        val commande2 = CommandeWithLignesAndReferences(12345L, lignes2)

        // Then
        assertEquals(commande1, commande2)
        assertEquals(commande1.hashCode(), commande2.hashCode())
    }

    @Test
    fun `two CommandeWithLignesAndReferences with different nCommande should not be equal`() {

        val lignes = listOf(
            LigneWithReference(1L, 5, 10.50, 1234567L, "Doliprane", 100)
        )


        val commande1 = CommandeWithLignesAndReferences(12345L, lignes)
        val commande2 = CommandeWithLignesAndReferences(99999L, lignes)


        assertNotEquals(commande1, commande2)
    }

    @Test
    fun `two CommandeWithLignesAndReferences with different lignes should not be equal`() {

        val lignes1 = listOf(
            LigneWithReference(1L, 5, 10.50, 1234567L, "Doliprane", 100)
        )
        val lignes2 = listOf(
            LigneWithReference(2L, 3, 8.99, 7654321L, "Ibuprofène", 50)
        )


        val commande1 = CommandeWithLignesAndReferences(12345L, lignes1)
        val commande2 = CommandeWithLignesAndReferences(12345L, lignes2)


        assertNotEquals(commande1, commande2)
    }

    @Test
    fun `copy should create new instance with same values`() {

        val lignes = listOf(
            LigneWithReference(1L, 5, 10.50, 1234567L, "Doliprane", 100)
        )
        val original = CommandeWithLignesAndReferences(12345L, lignes)


        val copy = original.copy()


        assertEquals(original, copy)
        assertEquals(original.nCommande, copy.nCommande)
        assertEquals(original.lignes, copy.lignes)
    }

    @Test
    fun `copy with modified nCommande should change only nCommande`() {

        val lignes = listOf(
            LigneWithReference(1L, 5, 10.50, 1234567L, "Doliprane", 100)
        )
        val original = CommandeWithLignesAndReferences(12345L, lignes)


        val modified = original.copy(nCommande = 99999L)


        assertEquals(99999L, modified.nCommande)
        assertEquals(original.lignes, modified.lignes)
        assertNotEquals(original, modified)
    }

    @Test
    fun `copy with modified lignes should change only lignes`() {

        val originalLignes = listOf(
            LigneWithReference(1L, 5, 10.50, 1234567L, "Doliprane", 100)
        )
        val newLignes = listOf(
            LigneWithReference(2L, 3, 8.99, 7654321L, "Ibuprofène", 50)
        )
        val original = CommandeWithLignesAndReferences(12345L, originalLignes)


        val modified = original.copy(lignes = newLignes)


        assertEquals(original.nCommande, modified.nCommande)
        assertEquals(newLignes, modified.lignes)
        assertNotEquals(original, modified)
    }

    @Test
    fun `toString should contain all properties`() {

        val lignes = listOf(
            LigneWithReference(1L, 5, 10.50, 1234567L, "Doliprane", 100)
        )
        val commande = CommandeWithLignesAndReferences(12345L, lignes)


        val stringRepresentation = commande.toString()


        assertTrue(stringRepresentation.contains("12345"))
        assertTrue(stringRepresentation.contains("CommandeWithLignesAndReferences"))
    }



    @Test
    fun `should create LigneWithReference with valid data`() {

        val ligne = LigneWithReference(
            idLigneCommande = 1L,
            quantite = 5,
            prixDAchat = 10.50,
            referenceCip = 1234567L,
            referenceLibelle = "Doliprane 1000mg",
            referenceStockPhysique = 100
        )


        assertEquals(1L, ligne.idLigneCommande)
        assertEquals(5, ligne.quantite)
        assertEquals(10.50, ligne.prixDAchat)
        assertEquals(1234567L, ligne.referenceCip)
        assertEquals("Doliprane 1000mg", ligne.referenceLibelle)
        assertEquals(100, ligne.referenceStockPhysique)
    }

    @Test
    fun `should create LigneWithReference with zero quantite`() {

        val ligne = LigneWithReference(
            idLigneCommande = 1L,
            quantite = 0,
            prixDAchat = 10.50,
            referenceCip = 1234567L,
            referenceLibelle = "Test",
            referenceStockPhysique = 0
        )


        assertEquals(0, ligne.quantite)
        assertEquals(0, ligne.referenceStockPhysique)
    }

    @Test
    fun `should create LigneWithReference with negative stock`() {

        val ligne = LigneWithReference(
            idLigneCommande = 1L,
            quantite = 5,
            prixDAchat = 10.50,
            referenceCip = 1234567L,
            referenceLibelle = "Test",
            referenceStockPhysique = -10
        )


        assertEquals(-10, ligne.referenceStockPhysique)
    }

    @Test
    fun `two LigneWithReference with same data should be equal`() {

        val ligne1 = LigneWithReference(1L, 5, 10.50, 1234567L, "Doliprane", 100)
        val ligne2 = LigneWithReference(1L, 5, 10.50, 1234567L, "Doliprane", 100)


        assertEquals(ligne1, ligne2)
        assertEquals(ligne1.hashCode(), ligne2.hashCode())
    }

    @Test
    fun `two LigneWithReference with different idLigneCommande should not be equal`() {

        val ligne1 = LigneWithReference(1L, 5, 10.50, 1234567L, "Doliprane", 100)
        val ligne2 = LigneWithReference(2L, 5, 10.50, 1234567L, "Doliprane", 100)


        assertNotEquals(ligne1, ligne2)
    }

    @Test
    fun `two LigneWithReference with different quantite should not be equal`() {

        val ligne1 = LigneWithReference(1L, 5, 10.50, 1234567L, "Doliprane", 100)
        val ligne2 = LigneWithReference(1L, 10, 10.50, 1234567L, "Doliprane", 100)

        assertNotEquals(ligne1, ligne2)
    }

    @Test
    fun `two LigneWithReference with different prixDAchat should not be equal`() {

        val ligne1 = LigneWithReference(1L, 5, 10.50, 1234567L, "Doliprane", 100)
        val ligne2 = LigneWithReference(1L, 5, 15.99, 1234567L, "Doliprane", 100)

        assertNotEquals(ligne1, ligne2)
    }

    @Test
    fun `copy should create new LigneWithReference with same values`() {

        val original = LigneWithReference(1L, 5, 10.50, 1234567L, "Doliprane", 100)


        val copy = original.copy()


        assertEquals(original, copy)
    }

    @Test
    fun `copy with modified quantite should change only quantite`() {

        val original = LigneWithReference(1L, 5, 10.50, 1234567L, "Doliprane", 100)


        val modified = original.copy(quantite = 10)


        assertEquals(1L, modified.idLigneCommande)
        assertEquals(10, modified.quantite)
        assertEquals(10.50, modified.prixDAchat)
        assertEquals(1234567L, modified.referenceCip)
        assertEquals("Doliprane", modified.referenceLibelle)
        assertEquals(100, modified.referenceStockPhysique)
        assertNotEquals(original, modified)
    }

    @Test
    fun `copy with modified referenceLibelle should change only referenceLibelle`() {

        val original = LigneWithReference(1L, 5, 10.50, 1234567L, "Doliprane", 100)


        val modified = original.copy(referenceLibelle = "Ibuprofène")


        assertEquals("Ibuprofène", modified.referenceLibelle)
        assertEquals(original.idLigneCommande, modified.idLigneCommande)
        assertEquals(original.quantite, modified.quantite)
        assertNotEquals(original, modified)
    }

    @Test
    fun `toString should contain all properties for LigneWithReference`() {

        val ligne = LigneWithReference(1L, 5, 10.50, 1234567L, "Doliprane", 100)


        val stringRepresentation = ligne.toString()


        assertTrue(stringRepresentation.contains("1"))
        assertTrue(stringRepresentation.contains("5"))
        assertTrue(stringRepresentation.contains("10.5"))
        assertTrue(stringRepresentation.contains("1234567"))
        assertTrue(stringRepresentation.contains("Doliprane"))
        assertTrue(stringRepresentation.contains("100"))
    }


    @Test
    fun `should calculate total price for a ligne`() {
        // Given
        val ligne = LigneWithReference(
            idLigneCommande = 1L,
            quantite = 5,
            prixDAchat = 10.50,
            referenceCip = 1234567L,
            referenceLibelle = "Doliprane",
            referenceStockPhysique = 100
        )


        val totalPrice = ligne.quantite * ligne.prixDAchat


        assertEquals(52.50, totalPrice, 0.01)
    }

    @Test
    fun `should check if stock is sufficient for ligne`() {

        val ligne = LigneWithReference(
            idLigneCommande = 1L,
            quantite = 5,
            prixDAchat = 10.50,
            referenceCip = 1234567L,
            referenceLibelle = "Doliprane",
            referenceStockPhysique = 100
        )


        val isStockSufficient = ligne.referenceStockPhysique >= ligne.quantite


        assertTrue(isStockSufficient)
    }

    @Test
    fun `should calculate total price for entire commande`() {

        val lignes = listOf(
            LigneWithReference(1L, 5, 10.50, 1111111L, "Produit A", 100),   // 52.50
            LigneWithReference(2L, 3, 8.99, 2222222L, "Produit B", 50),     // 26.97
            LigneWithReference(3L, 2, 15.00, 3333333L, "Produit C", 200)    // 30.00
        )
        val commande = CommandeWithLignesAndReferences(12345L, lignes)


        val totalPrice = commande.lignes.sumOf { it.quantite * it.prixDAchat }


        assertEquals(109.47, totalPrice, 0.01)
    }

    @Test
    fun `should get total quantity for entire commande`() {

        val lignes = listOf(
            LigneWithReference(1L, 5, 10.50, 1111111L, "Produit A", 100),
            LigneWithReference(2L, 3, 8.99, 2222222L, "Produit B", 50),
            LigneWithReference(3L, 2, 15.00, 3333333L, "Produit C", 200)
        )
        val commande = CommandeWithLignesAndReferences(12345L, lignes)


        val totalQuantity = commande.lignes.sumOf { it.quantite }


        assertEquals(10, totalQuantity)
    }

    @Test
    fun `should filter lignes by stock availability`() {

        val lignes = listOf(
            LigneWithReference(1L, 5, 10.50, 1111111L, "Disponible", 100),
            LigneWithReference(2L, 3, 8.99, 2222222L, "Rupture", 0),
            LigneWithReference(3L, 2, 15.00, 3333333L, "Disponible", 50)
        )
        val commande = CommandeWithLignesAndReferences(12345L, lignes)


        val availableLignes = commande.lignes.filter { it.referenceStockPhysique > 0 }


        assertEquals(2, availableLignes.size)
        assertEquals("Disponible", availableLignes[0].referenceLibelle)
    }
}
