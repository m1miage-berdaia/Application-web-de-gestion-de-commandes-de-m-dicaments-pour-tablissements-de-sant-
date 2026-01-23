package fr.uga.miage.m1.domain.models

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour FillPanierResult")
class FillPanierResultTest {

    @Test
    fun `devrait créer une instance avec tous les attributs`() {
        val lignes = listOf(
            LigneCopied(123456L, "Doliprane", 10, "AJOUT"),
            LigneCopied(789012L, "Ibuprofène", 5, "MISE_A_JOUR")
        )

        val result = FillPanierResult(
            nPanier = 1L,
            commandeTypeId = 2L,
            commandeTypeNom = "Commande Standard",
            lignesCopiees = lignes
        )

        assertEquals(1L, result.nPanier)
        assertEquals(2L, result.commandeTypeId)
        assertEquals("Commande Standard", result.commandeTypeNom)
        assertEquals(2, result.lignesCopiees.size)
    }

    @Test
    fun `devrait supporter une liste vide de lignes`() {
        val result = FillPanierResult(
            nPanier = 1L,
            commandeTypeId = 2L,
            commandeTypeNom = "Test",
            lignesCopiees = emptyList()
        )

        assertTrue(result.lignesCopiees.isEmpty())
    }

    @Test
    fun `devrait implémenter equals correctement`() {
        val lignes = listOf(LigneCopied(123L, "Test", 1, "AJOUT"))

        val result1 = FillPanierResult(1L, 2L, "Test", lignes)
        val result2 = FillPanierResult(1L, 2L, "Test", lignes)

        assertEquals(result1, result2)
    }

    @Test
    fun `devrait distinguer deux instances différentes`() {
        val lignes = listOf(LigneCopied(123L, "Test", 1, "AJOUT"))

        val result1 = FillPanierResult(1L, 2L, "Test", lignes)
        val result2 = FillPanierResult(2L, 2L, "Test", lignes)

        assertNotEquals(result1, result2)
    }

    @Test
    fun `devrait implémenter hashCode correctement`() {
        val lignes = listOf(LigneCopied(123L, "Test", 1, "AJOUT"))

        val result1 = FillPanierResult(1L, 2L, "Test", lignes)
        val result2 = FillPanierResult(1L, 2L, "Test", lignes)

        assertEquals(result1.hashCode(), result2.hashCode())
    }

    @Test
    fun `devrait copier avec modification`() {
        val lignes = listOf(LigneCopied(123L, "Test", 1, "AJOUT"))
        val original = FillPanierResult(1L, 2L, "Original", lignes)

        val copie = original.copy(commandeTypeNom = "Modifié")

        assertEquals(1L, copie.nPanier)
        assertEquals("Modifié", copie.commandeTypeNom)
        assertEquals("Original", original.commandeTypeNom)
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val lignes = listOf(LigneCopied(123L, "Test", 1, "AJOUT"))
        val result = FillPanierResult(1L, 2L, "Test", lignes)

        val (nPanier, commandeTypeId, commandeTypeNom, lignesCopiees) = result

        assertEquals(1L, nPanier)
        assertEquals(2L, commandeTypeId)
        assertEquals("Test", commandeTypeNom)
        assertEquals(lignes, lignesCopiees)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val lignes = listOf(LigneCopied(123L, "Test", 1, "AJOUT"))
        val result = FillPanierResult(1L, 2L, "Test", lignes)

        val toString = result.toString()

        assertTrue(toString.contains("nPanier=1"))
        assertTrue(toString.contains("commandeTypeId=2"))
        assertTrue(toString.contains("commandeTypeNom=Test"))
    }
}

@DisplayName("Tests pour LigneCopied")
class LigneCopiedTest {

    @Test
    fun `devrait créer une instance avec tous les attributs`() {
        val ligne = LigneCopied(
            cip = 123456789L,
            nomReference = "Doliprane 1000mg",
            quantite = 100,
            action = "AJOUT"
        )

        assertEquals(123456789L, ligne.cip)
        assertEquals("Doliprane 1000mg", ligne.nomReference)
        assertEquals(100, ligne.quantite)
        assertEquals("AJOUT", ligne.action)
    }

    @Test
    fun `devrait implémenter equals correctement`() {
        val ligne1 = LigneCopied(123L, "Test", 10, "AJOUT")
        val ligne2 = LigneCopied(123L, "Test", 10, "AJOUT")

        assertEquals(ligne1, ligne2)
    }

    @Test
    fun `devrait distinguer deux lignes différentes par CIP`() {
        val ligne1 = LigneCopied(123L, "Test", 10, "AJOUT")
        val ligne2 = LigneCopied(456L, "Test", 10, "AJOUT")

        assertNotEquals(ligne1, ligne2)
    }

    @Test
    fun `devrait distinguer deux lignes différentes par quantité`() {
        val ligne1 = LigneCopied(123L, "Test", 10, "AJOUT")
        val ligne2 = LigneCopied(123L, "Test", 20, "AJOUT")

        assertNotEquals(ligne1, ligne2)
    }

    @Test
    fun `devrait distinguer deux lignes différentes par action`() {
        val ligne1 = LigneCopied(123L, "Test", 10, "AJOUT")
        val ligne2 = LigneCopied(123L, "Test", 10, "SUPPRESSION")

        assertNotEquals(ligne1, ligne2)
    }

    @Test
    fun `devrait copier avec modification de quantité`() {
        val original = LigneCopied(123L, "Test", 10, "AJOUT")
        val copie = original.copy(quantite = 20)

        assertEquals(20, copie.quantite)
        assertEquals(10, original.quantite)
        assertEquals(123L, copie.cip)
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val ligne = LigneCopied(123L, "Doliprane", 10, "AJOUT")

        val (cip, nomReference, quantite, action) = ligne

        assertEquals(123L, cip)
        assertEquals("Doliprane", nomReference)
        assertEquals(10, quantite)
        assertEquals("AJOUT", action)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val ligne = LigneCopied(123L, "Doliprane", 10, "AJOUT")
        val toString = ligne.toString()

        assertTrue(toString.contains("cip=123"))
        assertTrue(toString.contains("nomReference=Doliprane"))
        assertTrue(toString.contains("quantite=10"))
        assertTrue(toString.contains("action=AJOUT"))
    }

    @Test
    fun `devrait accepter une quantité nulle`() {
        val ligne = LigneCopied(123L, "Test", 0, "SUPPRESSION")

        assertEquals(0, ligne.quantite)
    }
}
