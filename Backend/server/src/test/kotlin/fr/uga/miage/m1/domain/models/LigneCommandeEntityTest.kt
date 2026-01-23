package fr.uga.miage.m1.models

import io.mockk.mockk
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour LigneCommandeEntity")
class LigneCommandeEntityTest {

    private fun createCommandeMock(): CommandeEntity {
        return mockk<CommandeEntity>(relaxed = true)
    }

    private fun createReferenceMock(): ReferenceEntity {
        return mockk<ReferenceEntity>(relaxed = true)
    }

    private fun createLivraisonMock(): LivraisonEntity {
        return mockk<LivraisonEntity>(relaxed = true)
    }

    @Test
    fun `devrait créer une instance avec tous les attributs`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val ligne = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        assertEquals(1L, ligne.idLigneCommande)
        assertEquals(12.99, ligne.prixDAchat, 0.001)
        assertEquals(1, ligne.livrable)
        assertEquals(50, ligne.quantite)
        assertEquals(commande, ligne.commande)
        assertEquals(reference, ligne.reference)
        assertTrue(ligne.livraisons.isEmpty())
    }

    @Test
    fun `devrait créer une instance avec des livraisons`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()
        val livraison1 = createLivraisonMock()
        val livraison2 = createLivraisonMock()
        val livraisons = setOf(livraison1, livraison2)

        val ligne = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = livraisons,
            reference = reference
        )

        assertEquals(2, ligne.livraisons.size)
        assertTrue(ligne.livraisons.contains(livraison1))
        assertTrue(ligne.livraisons.contains(livraison2))
    }

    @Test
    fun `devrait permettre de modifier livrable`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val ligne = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        ligne.livrable = 0

        assertEquals(0, ligne.livrable)
    }

    @Test
    fun `devrait permettre de modifier le Set de livraisons`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()
        val livraison1 = createLivraisonMock()

        val ligne = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        ligne.livraisons = setOf(livraison1)

        assertEquals(1, ligne.livraisons.size)
        assertTrue(ligne.livraisons.contains(livraison1))
    }

    @Test
    fun `equals devrait être basé uniquement sur l'ID`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val ligne1 = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )
        val ligne2 = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 99.99,  // Prix différent
            livrable = 0,        // Livrable différent
            quantite = 100,      // Quantité différente
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        assertEquals(ligne1, ligne2)  // Égaux car même ID
    }

    @Test
    fun `equals devrait distinguer deux lignes avec ID différents`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val ligne1 = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )
        val ligne2 = LigneCommandeEntity(
            idLigneCommande = 2L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        assertNotEquals(ligne1, ligne2)
    }

    @Test
    fun `equals devrait retourner true pour la même instance`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val ligne = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        assertEquals(ligne, ligne)
    }

    @Test
    fun `equals devrait retourner false pour null`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val ligne = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        assertNotEquals(ligne, null)
    }

    @Test
    fun `equals devrait retourner false pour un objet d'un autre type`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val ligne = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        assertNotEquals(ligne, "String")
    }

    @Test
    fun `hashCode devrait être basé uniquement sur l'ID`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val ligne1 = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )
        val ligne2 = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 99.99,
            livrable = 0,
            quantite = 100,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        assertEquals(ligne1.hashCode(), ligne2.hashCode())
    }

    @Test
    fun `hashCode devrait être différent pour des ID différents`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val ligne1 = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )
        val ligne2 = LigneCommandeEntity(
            idLigneCommande = 2L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        assertNotEquals(ligne1.hashCode(), ligne2.hashCode())
    }

    @Test
    fun `devrait copier avec modification du prix`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val original = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        val copie = original.copy(prixDAchat = 14.99)

        assertEquals(14.99, copie.prixDAchat, 0.001)
        assertEquals(12.99, original.prixDAchat, 0.001)
    }

    @Test
    fun `devrait copier avec modification de la quantité`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val original = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        val copie = original.copy(quantite = 100)

        assertEquals(100, copie.quantite)
        assertEquals(50, original.quantite)
    }

    @Test
    fun `devrait copier avec ajout de livraisons`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()
        val livraison = createLivraisonMock()

        val original = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        val copie = original.copy(livraisons = setOf(livraison))

        assertEquals(1, copie.livraisons.size)
        assertTrue(original.livraisons.isEmpty())
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()
        val livraison = createLivraisonMock()

        val ligne = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = setOf(livraison),
            reference = reference
        )

        val (id, prix, livrable, qte, cmd, livraisons, ref) = ligne

        assertEquals(1L, id)
        assertEquals(12.99, prix, 0.001)
        assertEquals(1, livrable)
        assertEquals(50, qte)
        assertEquals(commande, cmd)
        assertEquals(1, livraisons.size)
        assertEquals(reference, ref)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val ligne = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        val toString = ligne.toString()

        assertTrue(toString.contains("idLigneCommande=1"))
        assertTrue(toString.contains("prixDAchat=12.99"))
        assertTrue(toString.contains("quantite=50"))
    }

    @Test
    fun `devrait accepter une quantité à zéro`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val ligne = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 0,
            quantite = 0,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        assertEquals(0, ligne.quantite)
        assertEquals(0, ligne.livrable)
    }

    @Test
    fun `devrait accepter un prix à zéro`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val ligne = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 0.0,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        assertEquals(0.0, ligne.prixDAchat, 0.001)
    }

    @Test
    fun `devrait gérer des prix avec plusieurs décimales`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val ligne = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.456789,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        assertEquals(12.456789, ligne.prixDAchat, 0.000001)
    }

    @Test
    fun `devrait gérer livrable égal à 0 (non livrable)`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val ligne = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 0,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        assertEquals(0, ligne.livrable)
        assertFalse(ligne.livrable == 1)
    }

    @Test
    fun `devrait gérer livrable égal à 1 (livrable)`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val ligne = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        assertEquals(1, ligne.livrable)
        assertTrue(ligne.livrable == 1)
    }

    @Test
    fun `le Set de livraisons ne devrait pas contenir de doublons`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()
        val livraison = createLivraisonMock()

        val ligne = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = setOf(livraison, livraison, livraison),
            reference = reference
        )

        assertEquals(1, ligne.livraisons.size)
    }

    @Test
    fun `devrait pouvoir utiliser l'entité dans une HashMap`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val ligne1 = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )
        val ligne2 = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 99.99,  // Même ID, prix différent
            livrable = 0,
            quantite = 100,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        val map = hashMapOf<LigneCommandeEntity, String>()
        map[ligne1] = "Premier"
        map[ligne2] = "Second"  // Devrait écraser

        assertEquals(1, map.size)
        assertEquals("Second", map[ligne1])
    }

    @Test
    fun `devrait pouvoir utiliser l'entité dans un HashSet`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val ligne1 = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )
        val ligne2 = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 99.99,  // Même ID
            livrable = 0,
            quantite = 100,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )
        val ligne3 = LigneCommandeEntity(
            idLigneCommande = 2L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        val set = hashSetOf(ligne1, ligne2, ligne3)

        assertEquals(2, set.size)  // ligne1 et ligne2 sont identiques
    }

    @Test
    fun `devrait calculer le montant total de la ligne`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()

        val ligne = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        val montantTotal = ligne.quantite * ligne.prixDAchat

        assertEquals(649.50, montantTotal, 0.01)
    }

    @Test
    fun `devrait ajouter progressivement des livraisons`() {
        val commande = createCommandeMock()
        val reference = createReferenceMock()
        val livraison1 = createLivraisonMock()
        val livraison2 = createLivraisonMock()

        val ligne = LigneCommandeEntity(
            idLigneCommande = 1L,
            prixDAchat = 12.99,
            livrable = 1,
            quantite = 50,
            commande = commande,
            livraisons = emptySet(),
            reference = reference
        )

        ligne.livraisons = setOf(livraison1)
        assertEquals(1, ligne.livraisons.size)

        ligne.livraisons = setOf(livraison1, livraison2)
        assertEquals(2, ligne.livraisons.size)
    }
}
