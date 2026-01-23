package fr.uga.miage.m1.domain.models

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour LigneCommandeSimple")
class LigneCommandeSimpleTest {

    @Test
    fun `devrait créer une instance avec tous les attributs`() {
        val ligne = LigneCommandeSimple(
            idLigneCommande = 1L,
            quantite = 50,
            prixDAchat = 12.99,
            livrable = 1
        )

        assertEquals(1L, ligne.idLigneCommande)
        assertEquals(50, ligne.quantite)
        assertEquals(12.99, ligne.prixDAchat, 0.001)
        assertEquals(1, ligne.livrable)
    }

    @Test
    fun `devrait implémenter equals correctement`() {
        val ligne1 = LigneCommandeSimple(1L, 50, 12.99, 1)
        val ligne2 = LigneCommandeSimple(1L, 50, 12.99, 1)

        assertEquals(ligne1, ligne2)
    }

    @Test
    fun `devrait distinguer deux lignes avec ID différents`() {
        val ligne1 = LigneCommandeSimple(1L, 50, 12.99, 1)
        val ligne2 = LigneCommandeSimple(2L, 50, 12.99, 1)

        assertNotEquals(ligne1, ligne2)
    }

    @Test
    fun `devrait distinguer deux lignes avec quantité différente`() {
        val ligne1 = LigneCommandeSimple(1L, 50, 12.99, 1)
        val ligne2 = LigneCommandeSimple(1L, 100, 12.99, 1)

        assertNotEquals(ligne1, ligne2)
    }

    @Test
    fun `devrait distinguer deux lignes avec prix d'achat différent`() {
        val ligne1 = LigneCommandeSimple(1L, 50, 12.99, 1)
        val ligne2 = LigneCommandeSimple(1L, 50, 13.99, 1)

        assertNotEquals(ligne1, ligne2)
    }

    @Test
    fun `devrait distinguer deux lignes avec livrable différent`() {
        val ligne1 = LigneCommandeSimple(1L, 50, 12.99, 0)
        val ligne2 = LigneCommandeSimple(1L, 50, 12.99, 1)

        assertNotEquals(ligne1, ligne2)
    }

    @Test
    fun `devrait implémenter hashCode correctement`() {
        val ligne1 = LigneCommandeSimple(1L, 50, 12.99, 1)
        val ligne2 = LigneCommandeSimple(1L, 50, 12.99, 1)

        assertEquals(ligne1.hashCode(), ligne2.hashCode())
    }

    @Test
    fun `devrait copier avec modification de la quantité`() {
        val original = LigneCommandeSimple(1L, 50, 12.99, 1)
        val copie = original.copy(quantite = 100)

        assertEquals(100, copie.quantite)
        assertEquals(50, original.quantite)
        assertEquals(1L, copie.idLigneCommande)
    }

    @Test
    fun `devrait copier avec modification du prix d'achat`() {
        val original = LigneCommandeSimple(1L, 50, 12.99, 1)
        val copie = original.copy(prixDAchat = 14.99)

        assertEquals(14.99, copie.prixDAchat, 0.001)
        assertEquals(12.99, original.prixDAchat, 0.001)
    }

    @Test
    fun `devrait copier avec modification du statut livrable`() {
        val original = LigneCommandeSimple(1L, 50, 12.99, 1)
        val copie = original.copy(livrable = 0)

        assertEquals(0, copie.livrable)
        assertEquals(1, original.livrable)
    }

    @Test
    fun `devrait copier avec modification de l'ID`() {
        val original = LigneCommandeSimple(1L, 50, 12.99, 1)
        val copie = original.copy(idLigneCommande = 2L)

        assertEquals(2L, copie.idLigneCommande)
        assertEquals(1L, original.idLigneCommande)
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val ligne = LigneCommandeSimple(1L, 50, 12.99, 1)

        val (id, quantite, prixAchat, livrable) = ligne

        assertEquals(1L, id)
        assertEquals(50, quantite)
        assertEquals(12.99, prixAchat, 0.001)
        assertEquals(1, livrable)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val ligne = LigneCommandeSimple(1L, 50, 12.99, 1)
        val toString = ligne.toString()

        assertTrue(toString.contains("idLigneCommande=1"))
        assertTrue(toString.contains("quantite=50"))
        assertTrue(toString.contains("prixDAchat=12.99"))
        assertTrue(toString.contains("livrable=1"))
    }

    @Test
    fun `devrait accepter une quantité à zéro`() {
        val ligne = LigneCommandeSimple(1L, 0, 12.99, 0)

        assertEquals(0, ligne.quantite)
        assertEquals(0, ligne.livrable)
    }

    @Test
    fun `devrait accepter un prix à zéro`() {
        val ligne = LigneCommandeSimple(1L, 50, 0.0, 1)

        assertEquals(0.0, ligne.prixDAchat, 0.001)
    }

    @Test
    fun `devrait gérer des prix avec plusieurs décimales`() {
        val ligne = LigneCommandeSimple(1L, 50, 12.456789, 1)

        assertEquals(12.456789, ligne.prixDAchat, 0.000001)
    }

    @Test
    fun `devrait accepter une quantité négative`() {
        val ligne = LigneCommandeSimple(1L, -10, 12.99, 1)

        assertEquals(-10, ligne.quantite)
    }

    @Test
    fun `devrait accepter un prix négatif`() {
        val ligne = LigneCommandeSimple(1L, 50, -5.99, 1)

        assertEquals(-5.99, ligne.prixDAchat, 0.001)
    }

    @Test
    fun `devrait calculer le montant total de la ligne`() {
        val ligne = LigneCommandeSimple(1L, 50, 12.99, 1)

        val montantTotal = ligne.quantite * ligne.prixDAchat

        assertEquals(649.50, montantTotal, 0.01)
    }

    @Test
    fun `devrait gérer livrable égal à 0 (non livrable)`() {
        val ligne = LigneCommandeSimple(1L, 50, 12.99, 0)

        assertEquals(0, ligne.livrable)
        assertFalse(ligne.livrable == 1)
    }

    @Test
    fun `devrait gérer livrable égal à 1 (livrable)`() {
        val ligne = LigneCommandeSimple(1L, 50, 12.99, 1)

        assertEquals(1, ligne.livrable)
        assertTrue(ligne.livrable == 1)
    }

    @Test
    fun `devrait créer une ligne avec quantité très élevée`() {
        val ligne = LigneCommandeSimple(1L, 999999, 12.99, 1)

        assertEquals(999999, ligne.quantite)
    }

    @Test
    fun `devrait créer une ligne avec prix très élevé`() {
        val ligne = LigneCommandeSimple(1L, 50, 9999.99, 1)

        assertEquals(9999.99, ligne.prixDAchat, 0.01)
    }
}
