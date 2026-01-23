package fr.uga.miage.m1.domain.models

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour LigneCommandeDetail")
class LigneCommandeDetailTest {

    @Test
    fun `devrait créer une instance avec tous les attributs`() {
        val ligne = LigneCommandeDetail(
            idLigneCommande = 1L,
            quantite = 50,
            prixDAchat = 12.99,
            livrable = 1,
            referenceCip = 3400123456789L,
            referenceLibelle = "Doliprane 1000mg",
            referencePrix = 15.50,
            referenceStockLogique = 100
        )

        assertEquals(1L, ligne.idLigneCommande)
        assertEquals(50, ligne.quantite)
        assertEquals(12.99, ligne.prixDAchat, 0.001)
        assertEquals(1, ligne.livrable)
        assertEquals(3400123456789L, ligne.referenceCip)
        assertEquals("Doliprane 1000mg", ligne.referenceLibelle)
        assertEquals(15.50, ligne.referencePrix, 0.001)
        assertEquals(100, ligne.referenceStockLogique)
    }

    @Test
    fun `devrait implémenter equals correctement`() {
        val ligne1 = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400123456789L,
            "Doliprane", 15.50, 100
        )
        val ligne2 = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400123456789L,
            "Doliprane", 15.50, 100
        )

        assertEquals(ligne1, ligne2)
    }

    @Test
    fun `devrait distinguer deux lignes avec ID différents`() {
        val ligne1 = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400123456789L,
            "Doliprane", 15.50, 100
        )
        val ligne2 = LigneCommandeDetail(
            2L, 50, 12.99, 1, 3400123456789L,
            "Doliprane", 15.50, 100
        )

        assertNotEquals(ligne1, ligne2)
    }

    @Test
    fun `devrait distinguer deux lignes avec quantité différente`() {
        val ligne1 = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400123456789L,
            "Doliprane", 15.50, 100
        )
        val ligne2 = LigneCommandeDetail(
            1L, 100, 12.99, 1, 3400123456789L,
            "Doliprane", 15.50, 100
        )

        assertNotEquals(ligne1, ligne2)
    }

    @Test
    fun `devrait distinguer deux lignes avec prix d'achat différent`() {
        val ligne1 = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400123456789L,
            "Doliprane", 15.50, 100
        )
        val ligne2 = LigneCommandeDetail(
            1L, 50, 13.99, 1, 3400123456789L,
            "Doliprane", 15.50, 100
        )

        assertNotEquals(ligne1, ligne2)
    }

    @Test
    fun `devrait distinguer deux lignes avec CIP différent`() {
        val ligne1 = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400123456789L,
            "Doliprane", 15.50, 100
        )
        val ligne2 = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400987654321L,
            "Doliprane", 15.50, 100
        )

        assertNotEquals(ligne1, ligne2)
    }

    @Test
    fun `devrait implémenter hashCode correctement`() {
        val ligne1 = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400123456789L,
            "Doliprane", 15.50, 100
        )
        val ligne2 = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400123456789L,
            "Doliprane", 15.50, 100
        )

        assertEquals(ligne1.hashCode(), ligne2.hashCode())
    }

    @Test
    fun `devrait copier avec modification de la quantité`() {
        val original = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400123456789L,
            "Doliprane", 15.50, 100
        )
        val copie = original.copy(quantite = 100)

        assertEquals(100, copie.quantite)
        assertEquals(50, original.quantite)
        assertEquals(1L, copie.idLigneCommande)
    }

    @Test
    fun `devrait copier avec modification du prix d'achat`() {
        val original = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400123456789L,
            "Doliprane", 15.50, 100
        )
        val copie = original.copy(prixDAchat = 14.99)

        assertEquals(14.99, copie.prixDAchat, 0.001)
        assertEquals(12.99, original.prixDAchat, 0.001)
    }

    @Test
    fun `devrait copier avec modification du stock logique`() {
        val original = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400123456789L,
            "Doliprane", 15.50, 100
        )
        val copie = original.copy(referenceStockLogique = 200)

        assertEquals(200, copie.referenceStockLogique)
        assertEquals(100, original.referenceStockLogique)
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val ligne = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400123456789L,
            "Doliprane", 15.50, 100
        )

        val (id, quantite, prixAchat, livrable, cip, libelle, prix, stock) = ligne

        assertEquals(1L, id)
        assertEquals(50, quantite)
        assertEquals(12.99, prixAchat, 0.001)
        assertEquals(1, livrable)
        assertEquals(3400123456789L, cip)
        assertEquals("Doliprane", libelle)
        assertEquals(15.50, prix, 0.001)
        assertEquals(100, stock)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val ligne = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400123456789L,
            "Doliprane", 15.50, 100
        )
        val toString = ligne.toString()

        assertTrue(toString.contains("idLigneCommande=1"))
        assertTrue(toString.contains("quantite=50"))
        assertTrue(toString.contains("prixDAchat=12.99"))
        assertTrue(toString.contains("referenceCip=3400123456789"))
        assertTrue(toString.contains("referenceLibelle=Doliprane"))
    }

    @Test
    fun `devrait accepter une quantité à zéro`() {
        val ligne = LigneCommandeDetail(
            1L, 0, 12.99, 0, 3400123456789L,
            "Test", 15.50, 0
        )

        assertEquals(0, ligne.quantite)
        assertEquals(0, ligne.livrable)
        assertEquals(0, ligne.referenceStockLogique)
    }

    @Test
    fun `devrait accepter un prix à zéro`() {
        val ligne = LigneCommandeDetail(
            1L, 50, 0.0, 1, 3400123456789L,
            "Test", 0.0, 100
        )

        assertEquals(0.0, ligne.prixDAchat, 0.001)
        assertEquals(0.0, ligne.referencePrix, 0.001)
    }

    @Test
    fun `devrait gérer des prix avec plusieurs décimales`() {
        val ligne = LigneCommandeDetail(
            1L, 50, 12.456, 1, 3400123456789L,
            "Test", 15.789, 100
        )

        assertEquals(12.456, ligne.prixDAchat, 0.001)
        assertEquals(15.789, ligne.referencePrix, 0.001)
    }

    @Test
    fun `devrait accepter un libellé vide`() {
        val ligne = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400123456789L,
            "", 15.50, 100
        )

        assertEquals("", ligne.referenceLibelle)
    }

    @Test
    fun `devrait accepter un libellé long`() {
        val libelleLong = "Paracétamol 1000mg comprimés effervescents boîte de 100"
        val ligne = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400123456789L,
            libelleLong, 15.50, 100
        )

        assertEquals(libelleLong, ligne.referenceLibelle)
    }

    @Test
    fun `devrait distinguer livrable 0 et 1`() {
        val ligne1 = LigneCommandeDetail(
            1L, 50, 12.99, 0, 3400123456789L,
            "Test", 15.50, 100
        )
        val ligne2 = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400123456789L,
            "Test", 15.50, 100
        )

        assertNotEquals(ligne1, ligne2)
        assertEquals(0, ligne1.livrable)
        assertEquals(1, ligne2.livrable)
    }

    @Test
    fun `devrait calculer la différence prix de vente moins prix d'achat`() {
        val ligne = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400123456789L,
            "Doliprane", 15.50, 100
        )

        val marge = ligne.referencePrix - ligne.prixDAchat

        assertEquals(2.51, marge, 0.01)
    }

    @Test
    fun `devrait calculer le montant total de la ligne`() {
        val ligne = LigneCommandeDetail(
            1L, 50, 12.99, 1, 3400123456789L,
            "Doliprane", 15.50, 100
        )

        val montantTotal = ligne.quantite * ligne.prixDAchat

        assertEquals(649.50, montantTotal, 0.01)
    }
}
