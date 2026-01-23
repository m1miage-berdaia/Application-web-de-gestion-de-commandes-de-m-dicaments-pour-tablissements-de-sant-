package fr.uga.miage.m1.domain.models

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour Reference")
class ReferenceTest {

    @Test
    fun `devrait créer une instance avec tous les attributs`() {
        val reference = Reference(
            cip = 3400123456789L,
            libelleReference = "Doliprane 1000mg comprimés",
            prix = 12.99,
            denomination = "Paracétamol",
            stockPhysique = 100,
            stockLogique = 90,
            specialiteCis = 67890123L
        )

        assertEquals(3400123456789L, reference.cip)
        assertEquals("Doliprane 1000mg comprimés", reference.libelleReference)
        assertEquals(12.99, reference.prix, 0.001)
        assertEquals("Paracétamol", reference.denomination)
        assertEquals(100, reference.stockPhysique)
        assertEquals(90, reference.stockLogique)
        assertEquals(67890123L, reference.specialiteCis)
    }

    @Test
    fun `devrait implémenter equals correctement`() {
        val reference1 = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )
        val reference2 = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )

        assertEquals(reference1, reference2)
    }

    @Test
    fun `devrait distinguer deux références avec CIP différents`() {
        val reference1 = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )
        val reference2 = Reference(
            3400987654321L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )

        assertNotEquals(reference1, reference2)
    }

    @Test
    fun `devrait distinguer deux références avec libellés différents`() {
        val reference1 = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )
        val reference2 = Reference(
            3400123456789L, "Doliprane 500mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )

        assertNotEquals(reference1, reference2)
    }

    @Test
    fun `devrait distinguer deux références avec prix différents`() {
        val reference1 = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )
        val reference2 = Reference(
            3400123456789L, "Doliprane 1000mg", 14.99,
            "Paracétamol", 100, 90, 67890123L
        )

        assertNotEquals(reference1, reference2)
    }

    @Test
    fun `devrait distinguer deux références avec stocks différents`() {
        val reference1 = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )
        val reference2 = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 50, 40, 67890123L
        )

        assertNotEquals(reference1, reference2)
    }

    @Test
    fun `devrait implémenter hashCode correctement`() {
        val reference1 = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )
        val reference2 = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )

        assertEquals(reference1.hashCode(), reference2.hashCode())
    }

    @Test
    fun `devrait copier avec modification du prix`() {
        val original = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )

        val copie = original.copy(prix = 14.99)

        assertEquals(14.99, copie.prix, 0.001)
        assertEquals(12.99, original.prix, 0.001)
        assertEquals(original.cip, copie.cip)
    }

    @Test
    fun `devrait copier avec modification du stock physique`() {
        val original = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )

        val copie = original.copy(stockPhysique = 150)

        assertEquals(150, copie.stockPhysique)
        assertEquals(100, original.stockPhysique)
    }

    @Test
    fun `devrait copier avec modification du stock logique`() {
        val original = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )

        val copie = original.copy(stockLogique = 80)

        assertEquals(80, copie.stockLogique)
        assertEquals(90, original.stockLogique)
    }

    @Test
    fun `devrait copier avec modification du libellé`() {
        val original = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )

        val copie = original.copy(libelleReference = "Doliprane 500mg")

        assertEquals("Doliprane 500mg", copie.libelleReference)
        assertEquals("Doliprane 1000mg", original.libelleReference)
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val reference = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )

        val (cip, libelle, prix, denom, stockPhys, stockLog, cis) = reference

        assertEquals(3400123456789L, cip)
        assertEquals("Doliprane 1000mg", libelle)
        assertEquals(12.99, prix, 0.001)
        assertEquals("Paracétamol", denom)
        assertEquals(100, stockPhys)
        assertEquals(90, stockLog)
        assertEquals(67890123L, cis)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val reference = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )

        val toString = reference.toString()

        assertTrue(toString.contains("cip=3400123456789"))
        assertTrue(toString.contains("libelleReference=Doliprane 1000mg"))
        assertTrue(toString.contains("prix=12.99"))
        assertTrue(toString.contains("denomination=Paracétamol"))
    }

    @Test
    fun `devrait accepter un prix à zéro`() {
        val reference = Reference(
            3400123456789L, "Doliprane 1000mg", 0.0,
            "Paracétamol", 100, 90, 67890123L
        )

        assertEquals(0.0, reference.prix, 0.001)
    }

    @Test
    fun `devrait accepter des stocks à zéro`() {
        val reference = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 0, 0, 67890123L
        )

        assertEquals(0, reference.stockPhysique)
        assertEquals(0, reference.stockLogique)
    }

    @Test
    fun `devrait accepter un libellé vide`() {
        val reference = Reference(
            3400123456789L, "", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )

        assertEquals("", reference.libelleReference)
    }

    @Test
    fun `devrait accepter une dénomination vide`() {
        val reference = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "", 100, 90, 67890123L
        )

        assertEquals("", reference.denomination)
    }

    @Test
    fun `devrait gérer des prix avec plusieurs décimales`() {
        val reference = Reference(
            3400123456789L, "Doliprane 1000mg", 12.456789,
            "Paracétamol", 100, 90, 67890123L
        )

        assertEquals(12.456789, reference.prix, 0.000001)
    }

    @Test
    fun `devrait calculer la différence entre stock physique et logique`() {
        val reference = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )

        val difference = reference.stockPhysique - reference.stockLogique

        assertEquals(10, difference)
    }

    @Test
    fun `devrait vérifier si stock logique supérieur au stock physique`() {
        val reference = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 80, 100, 67890123L
        )

        assertTrue(reference.stockLogique > reference.stockPhysique)
    }

    @Test
    fun `devrait vérifier si le produit est en rupture de stock`() {
        val reference = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 0, 0, 67890123L
        )

        assertTrue(reference.stockPhysique == 0)
        assertTrue(reference.stockLogique == 0)
    }

    @Test
    fun `devrait accepter des stocks négatifs`() {
        val reference = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", -10, -5, 67890123L
        )

        assertEquals(-10, reference.stockPhysique)
        assertEquals(-5, reference.stockLogique)
    }

    @Test
    fun `devrait accepter un prix négatif`() {
        val reference = Reference(
            3400123456789L, "Doliprane 1000mg", -5.99,
            "Paracétamol", 100, 90, 67890123L
        )

        assertEquals(-5.99, reference.prix, 0.001)
    }

    @Test
    fun `devrait pouvoir utiliser l'objet dans un HashSet`() {
        val reference1 = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )
        val reference2 = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )
        val reference3 = Reference(
            3400987654321L, "Doliprane 500mg", 8.99,
            "Paracétamol", 50, 40, 67890123L
        )

        val set = hashSetOf(reference1, reference2, reference3)

        assertEquals(2, set.size)  // reference1 et reference2 sont identiques
    }

    @Test
    fun `devrait pouvoir utiliser l'objet dans une HashMap`() {
        val reference1 = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )
        val reference2 = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )

        val map = hashMapOf<Reference, String>()
        map[reference1] = "Premier"
        map[reference2] = "Second"  // Devrait écraser

        assertEquals(1, map.size)
        assertEquals("Second", map[reference1])
    }

    @Test
    fun `equals devrait retourner true pour la même instance`() {
        val reference = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )

        assertEquals(reference, reference)
    }

    @Test
    fun `equals devrait retourner false pour null`() {
        val reference = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )

        assertNotEquals(reference, null)
    }

    @Test
    fun `equals devrait retourner false pour un objet d'un autre type`() {
        val reference = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 100, 90, 67890123L
        )

        assertNotEquals(reference, "String")
    }

    @Test
    fun `devrait accepter un libellé long`() {
        val libelleLong = "Doliprane 1000mg Paracétamol comprimés effervescents sécables boîte de 100"
        val reference = Reference(
            3400123456789L, libelleLong, 12.99,
            "Paracétamol", 100, 90, 67890123L
        )

        assertEquals(libelleLong, reference.libelleReference)
    }

    @Test
    fun `devrait accepter une dénomination longue`() {
        val denominationLongue = "Paracétamol (DCI) - Antalgique et antipyrétique"
        val reference = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            denominationLongue, 100, 90, 67890123L
        )

        assertEquals(denominationLongue, reference.denomination)
    }

    @Test
    fun `devrait gérer des stocks très élevés`() {
        val reference = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99,
            "Paracétamol", 999999, 888888, 67890123L
        )

        assertEquals(999999, reference.stockPhysique)
        assertEquals(888888, reference.stockLogique)
    }

    @Test
    fun `devrait gérer un prix très élevé`() {
        val reference = Reference(
            3400123456789L, "Médicament rare", 9999.99,
            "Substance active", 10, 8, 67890123L
        )

        assertEquals(9999.99, reference.prix, 0.01)
    }

    @Test
    fun `devrait calculer la valeur du stock`() {
        val reference = Reference(
            3400123456789L, "Doliprane 1000mg", 10.00,
            "Paracétamol", 100, 90, 67890123L
        )

        val valeurStockPhysique = reference.stockPhysique * reference.prix
        val valeurStockLogique = reference.stockLogique * reference.prix

        assertEquals(1000.0, valeurStockPhysique, 0.01)
        assertEquals(900.0, valeurStockLogique, 0.01)
    }
}
