package fr.uga.miage.m1.models

import io.mockk.mockk
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour ReferenceEntity")
class ReferenceEntityTest {

    private fun createSpecialiteMock(): SpecialiteEntity {
        return mockk<SpecialiteEntity>(relaxed = true)
    }

    private fun createLigneCommandeMock(): LigneCommandeEntity {
        return mockk<LigneCommandeEntity>(relaxed = true)
    }

    @Test
    fun `devrait créer une instance avec tous les attributs`() {
        val specialite = createSpecialiteMock()
        val ligne1 = createLigneCommandeMock()
        val ligne2 = createLigneCommandeMock()

        val reference = ReferenceEntity(
            cip = 3400123456789L,
            libelleReference = "Doliprane 1000mg comprimés",
            prix = 12.99,
            stockPhysique = 100,
            stockLogique = 90,
            specialite = specialite,
            lignesCommande = setOf(ligne1, ligne2)
        )

        assertEquals(3400123456789L, reference.cip)
        assertEquals("Doliprane 1000mg comprimés", reference.libelleReference)
        assertEquals(12.99, reference.prix, 0.001)
        assertEquals(100, reference.stockPhysique)
        assertEquals(90, reference.stockLogique)
        assertEquals(specialite, reference.specialite)
        assertEquals(2, reference.lignesCommande.size)
    }

    @Test
    fun `devrait créer une instance avec Set vide de lignes de commande`() {
        val specialite = createSpecialiteMock()

        val reference = ReferenceEntity(
            cip = 3400123456789L,
            libelleReference = "Doliprane 1000mg",
            prix = 12.99,
            stockPhysique = 100,
            stockLogique = 90,
            specialite = specialite,
            lignesCommande = emptySet()
        )

        assertTrue(reference.lignesCommande.isEmpty())
    }

    @Test
    fun `devrait permettre de modifier le stock physique`() {
        val specialite = createSpecialiteMock()

        val reference = ReferenceEntity(
            cip = 3400123456789L,
            libelleReference = "Doliprane 1000mg",
            prix = 12.99,
            stockPhysique = 100,
            stockLogique = 90,
            specialite = specialite,
            lignesCommande = emptySet()
        )

        reference.stockPhysique = 150

        assertEquals(150, reference.stockPhysique)
    }

    @Test
    fun `devrait permettre de modifier le stock logique`() {
        val specialite = createSpecialiteMock()

        val reference = ReferenceEntity(
            cip = 3400123456789L,
            libelleReference = "Doliprane 1000mg",
            prix = 12.99,
            stockPhysique = 100,
            stockLogique = 90,
            specialite = specialite,
            lignesCommande = emptySet()
        )

        reference.stockLogique = 80

        assertEquals(80, reference.stockLogique)
    }

    @Test
    fun `devrait implémenter equals correctement`() {
        val specialite = createSpecialiteMock()
        val lignes = emptySet<LigneCommandeEntity>()

        val reference1 = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, lignes
        )
        val reference2 = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, lignes
        )

        assertEquals(reference1, reference2)
    }

    @Test
    fun `devrait distinguer deux références avec CIP différents`() {
        val specialite = createSpecialiteMock()
        val lignes = emptySet<LigneCommandeEntity>()

        val reference1 = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, lignes
        )
        val reference2 = ReferenceEntity(
            3400987654321L, "Doliprane 1000mg", 12.99, 100, 90, specialite, lignes
        )

        assertNotEquals(reference1, reference2)
    }

    @Test
    fun `devrait distinguer deux références avec libellés différents`() {
        val specialite = createSpecialiteMock()
        val lignes = emptySet<LigneCommandeEntity>()

        val reference1 = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, lignes
        )
        val reference2 = ReferenceEntity(
            3400123456789L, "Doliprane 500mg", 12.99, 100, 90, specialite, lignes
        )

        assertNotEquals(reference1, reference2)
    }

    @Test
    fun `devrait distinguer deux références avec prix différents`() {
        val specialite = createSpecialiteMock()
        val lignes = emptySet<LigneCommandeEntity>()

        val reference1 = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, lignes
        )
        val reference2 = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 14.99, 100, 90, specialite, lignes
        )

        assertNotEquals(reference1, reference2)
    }

    @Test
    fun `devrait distinguer deux références avec stocks différents`() {
        val specialite = createSpecialiteMock()
        val lignes = emptySet<LigneCommandeEntity>()

        val reference1 = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, lignes
        )
        val reference2 = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 50, 40, specialite, lignes
        )

        assertNotEquals(reference1, reference2)
    }

    @Test
    fun `devrait implémenter hashCode correctement`() {
        val specialite = createSpecialiteMock()
        val lignes = emptySet<LigneCommandeEntity>()

        val reference1 = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, lignes
        )
        val reference2 = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, lignes
        )

        assertEquals(reference1.hashCode(), reference2.hashCode())
    }

    @Test
    fun `devrait copier avec modification du prix`() {
        val specialite = createSpecialiteMock()

        val original = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, emptySet()
        )

        val copie = original.copy(prix = 14.99)

        assertEquals(14.99, copie.prix, 0.001)
        assertEquals(12.99, original.prix, 0.001)
    }

    @Test
    fun `devrait copier avec modification du stock physique`() {
        val specialite = createSpecialiteMock()

        val original = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, emptySet()
        )

        val copie = original.copy(stockPhysique = 150)

        assertEquals(150, copie.stockPhysique)
        assertEquals(100, original.stockPhysique)
    }

    @Test
    fun `devrait copier avec modification du stock logique`() {
        val specialite = createSpecialiteMock()

        val original = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, emptySet()
        )

        val copie = original.copy(stockLogique = 80)

        assertEquals(80, copie.stockLogique)
        assertEquals(90, original.stockLogique)
    }

    @Test
    fun `devrait copier avec ajout de lignes de commande`() {
        val specialite = createSpecialiteMock()
        val ligne = createLigneCommandeMock()

        val original = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, emptySet()
        )

        val copie = original.copy(lignesCommande = setOf(ligne))

        assertEquals(1, copie.lignesCommande.size)
        assertTrue(original.lignesCommande.isEmpty())
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val specialite = createSpecialiteMock()
        val ligne = createLigneCommandeMock()
        val lignes = setOf(ligne)

        val reference = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, lignes
        )

        val (cip, libelle, prix, stockPhys, stockLog, spec, lignesCmd) = reference

        assertEquals(3400123456789L, cip)
        assertEquals("Doliprane 1000mg", libelle)
        assertEquals(12.99, prix, 0.001)
        assertEquals(100, stockPhys)
        assertEquals(90, stockLog)
        assertEquals(specialite, spec)
        assertEquals(lignes, lignesCmd)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val specialite = createSpecialiteMock()

        val reference = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, emptySet()
        )

        val toString = reference.toString()

        assertTrue(toString.contains("cip=3400123456789"))
        assertTrue(toString.contains("libelleReference=Doliprane 1000mg"))
        assertTrue(toString.contains("prix=12.99"))
    }

    @Test
    fun `devrait accepter un prix à zéro`() {
        val specialite = createSpecialiteMock()

        val reference = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 0.0, 100, 90, specialite, emptySet()
        )

        assertEquals(0.0, reference.prix, 0.001)
    }

    @Test
    fun `devrait accepter des stocks à zéro`() {
        val specialite = createSpecialiteMock()

        val reference = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 0, 0, specialite, emptySet()
        )

        assertEquals(0, reference.stockPhysique)
        assertEquals(0, reference.stockLogique)
    }

    @Test
    fun `devrait accepter un libellé vide`() {
        val specialite = createSpecialiteMock()

        val reference = ReferenceEntity(
            3400123456789L, "", 12.99, 100, 90, specialite, emptySet()
        )

        assertEquals("", reference.libelleReference)
    }

    @Test
    fun `devrait accepter un libellé jusqu'à 1000 caractères`() {
        val specialite = createSpecialiteMock()
        val libelleLong = "A".repeat(1000)

        val reference = ReferenceEntity(
            3400123456789L, libelleLong, 12.99, 100, 90, specialite, emptySet()
        )

        assertEquals(1000, reference.libelleReference.length)
    }

    @Test
    fun `devrait calculer la différence entre stock physique et logique`() {
        val specialite = createSpecialiteMock()

        val reference = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, emptySet()
        )

        val difference = reference.stockPhysique - reference.stockLogique

        assertEquals(10, difference)
    }

    @Test
    fun `devrait vérifier si le produit est en rupture de stock`() {
        val specialite = createSpecialiteMock()

        val reference = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 0, 0, specialite, emptySet()
        )

        assertTrue(reference.stockPhysique == 0)
        assertTrue(reference.stockLogique == 0)
    }

    @Test
    fun `devrait gérer des stocks négatifs`() {
        val specialite = createSpecialiteMock()

        val reference = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, -10, -5, specialite, emptySet()
        )

        assertEquals(-10, reference.stockPhysique)
        assertEquals(-5, reference.stockLogique)
    }

    @Test
    fun `le Set de lignesCommande ne devrait pas contenir de doublons`() {
        val specialite = createSpecialiteMock()
        val ligne = createLigneCommandeMock()

        val reference = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90,
            specialite, setOf(ligne, ligne, ligne)
        )

        assertEquals(1, reference.lignesCommande.size)
    }

    @Test
    fun `devrait gérer plusieurs lignes de commande`() {
        val specialite = createSpecialiteMock()
        val ligne1 = createLigneCommandeMock()
        val ligne2 = createLigneCommandeMock()
        val ligne3 = createLigneCommandeMock()

        val reference = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90,
            specialite, setOf(ligne1, ligne2, ligne3)
        )

        assertEquals(3, reference.lignesCommande.size)
    }

    @Test
    fun `devrait pouvoir utiliser l'entité dans un HashSet`() {
        val specialite = createSpecialiteMock()
        val lignes = emptySet<LigneCommandeEntity>()

        val reference1 = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, lignes
        )
        val reference2 = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, lignes
        )
        val reference3 = ReferenceEntity(
            3400987654321L, "Doliprane 500mg", 8.99, 50, 40, specialite, lignes
        )

        val set = hashSetOf(reference1, reference2, reference3)

        assertEquals(2, set.size)
    }

    @Test
    fun `devrait pouvoir utiliser l'entité dans une HashMap`() {
        val specialite = createSpecialiteMock()
        val lignes = emptySet<LigneCommandeEntity>()

        val reference1 = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, lignes
        )
        val reference2 = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, lignes
        )

        val map = hashMapOf<ReferenceEntity, String>()
        map[reference1] = "Premier"
        map[reference2] = "Second"

        assertEquals(1, map.size)
        assertEquals("Second", map[reference1])
    }

    @Test
    fun `equals devrait retourner true pour la même instance`() {
        val specialite = createSpecialiteMock()

        val reference = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, emptySet()
        )

        assertEquals(reference, reference)
    }

    @Test
    fun `equals devrait retourner false pour null`() {
        val specialite = createSpecialiteMock()

        val reference = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, emptySet()
        )

        assertNotEquals(reference, null)
    }

    @Test
    fun `equals devrait retourner false pour un objet d'un autre type`() {
        val specialite = createSpecialiteMock()

        val reference = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, emptySet()
        )

        assertNotEquals(reference, "String")
    }

    @Test
    fun `devrait calculer la valeur du stock`() {
        val specialite = createSpecialiteMock()

        val reference = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 10.0, 100, 90, specialite, emptySet()
        )

        val valeurStockPhysique = reference.stockPhysique * reference.prix
        val valeurStockLogique = reference.stockLogique * reference.prix

        assertEquals(1000.0, valeurStockPhysique, 0.01)
        assertEquals(900.0, valeurStockLogique, 0.01)
    }

    @Test
    fun `devrait décrémenter le stock après une commande`() {
        val specialite = createSpecialiteMock()

        val reference = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, emptySet()
        )

        val quantiteCommandee = 20
        reference.stockPhysique -= quantiteCommandee
        reference.stockLogique -= quantiteCommandee

        assertEquals(80, reference.stockPhysique)
        assertEquals(70, reference.stockLogique)
    }

    @Test
    fun `devrait incrémenter le stock après une livraison`() {
        val specialite = createSpecialiteMock()

        val reference = ReferenceEntity(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite, emptySet()
        )

        val quantiteLivree = 50
        reference.stockPhysique += quantiteLivree
        reference.stockLogique += quantiteLivree

        assertEquals(150, reference.stockPhysique)
        assertEquals(140, reference.stockLogique)
    }
}
