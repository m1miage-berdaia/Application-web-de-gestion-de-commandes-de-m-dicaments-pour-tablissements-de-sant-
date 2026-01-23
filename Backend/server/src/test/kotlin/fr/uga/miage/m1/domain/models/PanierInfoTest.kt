package fr.uga.miage.m1.domain.models

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour PanierInfo")
class PanierInfoTest {

    @Test
    fun `devrait créer une instance avec nCommande`() {
        val panier = PanierInfo(nCommande = 1L)

        assertEquals(1L, panier.nCommande)
    }

    @Test
    fun `devrait implémenter equals correctement`() {
        val panier1 = PanierInfo(1L)
        val panier2 = PanierInfo(1L)

        assertEquals(panier1, panier2)
    }

    @Test
    fun `devrait distinguer deux paniers avec nCommande différents`() {
        val panier1 = PanierInfo(1L)
        val panier2 = PanierInfo(2L)

        assertNotEquals(panier1, panier2)
    }

    @Test
    fun `devrait implémenter hashCode correctement`() {
        val panier1 = PanierInfo(1L)
        val panier2 = PanierInfo(1L)

        assertEquals(panier1.hashCode(), panier2.hashCode())
    }

    @Test
    fun `devrait avoir des hashCode différents pour des nCommande différents`() {
        val panier1 = PanierInfo(1L)
        val panier2 = PanierInfo(2L)

        assertNotEquals(panier1.hashCode(), panier2.hashCode())
    }

    @Test
    fun `devrait copier avec modification du nCommande`() {
        val original = PanierInfo(1L)
        val copie = original.copy(nCommande = 2L)

        assertEquals(2L, copie.nCommande)
        assertEquals(1L, original.nCommande)
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val panier = PanierInfo(123L)

        val (nCommande) = panier

        assertEquals(123L, nCommande)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val panier = PanierInfo(1L)
        val toString = panier.toString()

        assertTrue(toString.contains("nCommande=1"))
        assertTrue(toString.contains("PanierInfo"))
    }

    @Test
    fun `devrait accepter nCommande égal à zéro`() {
        val panier = PanierInfo(0L)

        assertEquals(0L, panier.nCommande)
    }

    @Test
    fun `devrait accepter un nCommande négatif`() {
        val panier = PanierInfo(-1L)

        assertEquals(-1L, panier.nCommande)
    }

    @Test
    fun `devrait accepter un très grand nCommande`() {
        val panier = PanierInfo(Long.MAX_VALUE)

        assertEquals(Long.MAX_VALUE, panier.nCommande)
    }

    @Test
    fun `devrait accepter un très petit nCommande`() {
        val panier = PanierInfo(Long.MIN_VALUE)

        assertEquals(Long.MIN_VALUE, panier.nCommande)
    }

    @Test
    fun `devrait pouvoir utiliser l'objet dans un HashSet`() {
        val panier1 = PanierInfo(1L)
        val panier2 = PanierInfo(1L)
        val panier3 = PanierInfo(2L)

        val set = hashSetOf(panier1, panier2, panier3)

        assertEquals(2, set.size)  // panier1 et panier2 sont identiques
        assertTrue(set.contains(panier1))
        assertTrue(set.contains(panier3))
    }

    @Test
    fun `devrait pouvoir utiliser l'objet dans une HashMap`() {
        val panier1 = PanierInfo(1L)
        val panier2 = PanierInfo(1L)

        val map = hashMapOf<PanierInfo, String>()
        map[panier1] = "Premier"
        map[panier2] = "Second"  // Devrait écraser

        assertEquals(1, map.size)
        assertEquals("Second", map[panier1])
    }

    @Test
    fun `devrait être utilisable comme clé de Map`() {
        val panier = PanierInfo(1L)
        val map = mapOf(panier to "Panier actif")

        assertEquals("Panier actif", map[panier])
    }

    @Test
    fun `devrait créer plusieurs instances distinctes`() {
        val panier1 = PanierInfo(1L)
        val panier2 = PanierInfo(2L)
        val panier3 = PanierInfo(3L)

        assertEquals(1L, panier1.nCommande)
        assertEquals(2L, panier2.nCommande)
        assertEquals(3L, panier3.nCommande)

        assertNotEquals(panier1, panier2)
        assertNotEquals(panier2, panier3)
        assertNotEquals(panier1, panier3)
    }

    @Test
    fun `equals devrait retourner true pour la même instance`() {
        val panier = PanierInfo(1L)

        assertEquals(panier, panier)
    }

    @Test
    fun `equals devrait retourner false pour null`() {
        val panier = PanierInfo(1L)

        assertNotEquals(panier, null)
    }

    @Test
    fun `equals devrait retourner false pour un objet d'un autre type`() {
        val panier = PanierInfo(1L)

        assertNotEquals(panier, "String")
        assertNotEquals(panier, 1L)
    }

    @Test
    fun `devrait fonctionner avec des IDs séquentiels`() {
        val paniers = (1L..10L).map { PanierInfo(it) }

        assertEquals(10, paniers.size)
        assertEquals(1L, paniers.first().nCommande)
        assertEquals(10L, paniers.last().nCommande)
    }
}
