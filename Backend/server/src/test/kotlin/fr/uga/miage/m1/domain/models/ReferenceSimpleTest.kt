package fr.uga.miage.m1.domain.models

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour ReferenceSimple")
class ReferenceSimpleTest {

    @Test
    fun `devrait créer une instance avec CIP et prix`() {
        val reference = ReferenceSimple(
            cip = 3400123456789L,
            prix = 12.99
        )

        assertEquals(3400123456789L, reference.cip)
        assertEquals(12.99, reference.prix, 0.001)
    }

    @Test
    fun `devrait implémenter equals correctement`() {
        val reference1 = ReferenceSimple(3400123456789L, 12.99)
        val reference2 = ReferenceSimple(3400123456789L, 12.99)

        assertEquals(reference1, reference2)
    }

    @Test
    fun `devrait distinguer deux références avec CIP différents`() {
        val reference1 = ReferenceSimple(3400123456789L, 12.99)
        val reference2 = ReferenceSimple(3400987654321L, 12.99)

        assertNotEquals(reference1, reference2)
    }

    @Test
    fun `devrait distinguer deux références avec prix différents`() {
        val reference1 = ReferenceSimple(3400123456789L, 12.99)
        val reference2 = ReferenceSimple(3400123456789L, 14.99)

        assertNotEquals(reference1, reference2)
    }

    @Test
    fun `devrait implémenter hashCode correctement`() {
        val reference1 = ReferenceSimple(3400123456789L, 12.99)
        val reference2 = ReferenceSimple(3400123456789L, 12.99)

        assertEquals(reference1.hashCode(), reference2.hashCode())
    }

    @Test
    fun `devrait avoir des hashCode différents pour des références différentes`() {
        val reference1 = ReferenceSimple(3400123456789L, 12.99)
        val reference2 = ReferenceSimple(3400987654321L, 12.99)

        assertNotEquals(reference1.hashCode(), reference2.hashCode())
    }

    @Test
    fun `devrait copier avec modification du prix`() {
        val original = ReferenceSimple(3400123456789L, 12.99)
        val copie = original.copy(prix = 14.99)

        assertEquals(14.99, copie.prix, 0.001)
        assertEquals(12.99, original.prix, 0.001)
        assertEquals(original.cip, copie.cip)
    }

    @Test
    fun `devrait copier avec modification du CIP`() {
        val original = ReferenceSimple(3400123456789L, 12.99)
        val copie = original.copy(cip = 3400987654321L)

        assertEquals(3400987654321L, copie.cip)
        assertEquals(3400123456789L, original.cip)
        assertEquals(original.prix, copie.prix, 0.001)
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val reference = ReferenceSimple(3400123456789L, 12.99)

        val (cip, prix) = reference

        assertEquals(3400123456789L, cip)
        assertEquals(12.99, prix, 0.001)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val reference = ReferenceSimple(3400123456789L, 12.99)
        val toString = reference.toString()

        assertTrue(toString.contains("cip=3400123456789"))
        assertTrue(toString.contains("prix=12.99"))
        assertTrue(toString.contains("ReferenceSimple"))
    }

    @Test
    fun `devrait accepter un prix à zéro`() {
        val reference = ReferenceSimple(3400123456789L, 0.0)

        assertEquals(0.0, reference.prix, 0.001)
    }

    @Test
    fun `devrait accepter un prix négatif`() {
        val reference = ReferenceSimple(3400123456789L, -5.99)

        assertEquals(-5.99, reference.prix, 0.001)
    }

    @Test
    fun `devrait gérer des prix avec plusieurs décimales`() {
        val reference = ReferenceSimple(3400123456789L, 12.456789)

        assertEquals(12.456789, reference.prix, 0.000001)
    }

    @Test
    fun `devrait accepter un CIP à zéro`() {
        val reference = ReferenceSimple(0L, 12.99)

        assertEquals(0L, reference.cip)
    }

    @Test
    fun `devrait accepter un très grand CIP`() {
        val reference = ReferenceSimple(Long.MAX_VALUE, 12.99)

        assertEquals(Long.MAX_VALUE, reference.cip)
    }

    @Test
    fun `devrait accepter un très grand prix`() {
        val reference = ReferenceSimple(3400123456789L, 9999.99)

        assertEquals(9999.99, reference.prix, 0.01)
    }

    @Test
    fun `devrait pouvoir utiliser l'objet dans un HashSet`() {
        val reference1 = ReferenceSimple(3400123456789L, 12.99)
        val reference2 = ReferenceSimple(3400123456789L, 12.99)
        val reference3 = ReferenceSimple(3400987654321L, 8.99)

        val set = hashSetOf(reference1, reference2, reference3)

        assertEquals(2, set.size)  // reference1 et reference2 sont identiques
        assertTrue(set.contains(reference1))
        assertTrue(set.contains(reference3))
    }

    @Test
    fun `devrait pouvoir utiliser l'objet dans une HashMap`() {
        val reference1 = ReferenceSimple(3400123456789L, 12.99)
        val reference2 = ReferenceSimple(3400123456789L, 12.99)

        val map = hashMapOf<ReferenceSimple, String>()
        map[reference1] = "Premier"
        map[reference2] = "Second"  // Devrait écraser

        assertEquals(1, map.size)
        assertEquals("Second", map[reference1])
    }

    @Test
    fun `devrait être utilisable comme clé de Map`() {
        val reference = ReferenceSimple(3400123456789L, 12.99)
        val map = mapOf(reference to "Doliprane 1000mg")

        assertEquals("Doliprane 1000mg", map[reference])
    }

    @Test
    fun `equals devrait retourner true pour la même instance`() {
        val reference = ReferenceSimple(3400123456789L, 12.99)

        assertEquals(reference, reference)
    }

    @Test
    fun `equals devrait retourner false pour null`() {
        val reference = ReferenceSimple(3400123456789L, 12.99)

        assertNotEquals(reference, null)
    }

    @Test
    fun `equals devrait retourner false pour un objet d'un autre type`() {
        val reference = ReferenceSimple(3400123456789L, 12.99)

        assertNotEquals(reference, "String")
        assertNotEquals(reference, 3400123456789L)
    }

    @Test
    fun `devrait créer plusieurs instances distinctes`() {
        val reference1 = ReferenceSimple(3400123456789L, 12.99)
        val reference2 = ReferenceSimple(3400987654321L, 8.99)
        val reference3 = ReferenceSimple(3400555555555L, 15.50)

        assertNotEquals(reference1, reference2)
        assertNotEquals(reference2, reference3)
        assertNotEquals(reference1, reference3)
    }

    @Test
    fun `devrait gérer un prix très petit proche de zéro`() {
        val reference = ReferenceSimple(3400123456789L, 0.01)

        assertEquals(0.01, reference.prix, 0.001)
    }

    @Test
    fun `devrait fonctionner avec des CIPs séquentiels`() {
        val references = (1L..10L).map { ReferenceSimple(3400000000000L + it, 10.0 + it) }

        assertEquals(10, references.size)
        assertEquals(3400000000001L, references.first().cip)
        assertEquals(3400000000010L, references.last().cip)
        assertEquals(11.0, references.first().prix, 0.001)
        assertEquals(20.0, references.last().prix, 0.001)
    }
}
