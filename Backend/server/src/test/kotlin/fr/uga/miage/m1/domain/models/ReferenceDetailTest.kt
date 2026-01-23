package fr.uga.miage.m1.domain.models

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour ReferenceDetail")
class ReferenceDetailTest {

    private fun createSpecialiteDetail(): SpecialiteDetail {
        return SpecialiteDetail(
            cis = 67890123L,
            denomination = "Doliprane",
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            substances = emptyList(),  // ou listOf(SubstanceDetail(...))
            groupeGenerique = null,
            typeGenerique = "PRINCEPS"
        )
    }

    @Test
    fun `devrait créer une instance avec tous les attributs et spécialité non null`() {
        val specialite = createSpecialiteDetail()
        val reference = ReferenceDetail(
            cip = 3400123456789L,
            libelleReference = "Doliprane 1000mg comprimés",
            prix = 12.99,
            stockPhysique = 100,
            stockLogique = 90,
            specialite = specialite
        )

        assertEquals(3400123456789L, reference.cip)
        assertEquals("Doliprane 1000mg comprimés", reference.libelleReference)
        assertEquals(12.99, reference.prix, 0.001)
        assertEquals(100, reference.stockPhysique)
        assertEquals(90, reference.stockLogique)
        assertEquals(specialite, reference.specialite)
        assertNotNull(reference.specialite)
    }

    @Test
    fun `devrait créer une instance avec spécialité null`() {
        val reference = ReferenceDetail(
            cip = 3400123456789L,
            libelleReference = "Doliprane 1000mg comprimés",
            prix = 12.99,
            stockPhysique = 100,
            stockLogique = 90,
            specialite = null
        )

        assertEquals(3400123456789L, reference.cip)
        assertNull(reference.specialite)
    }

    @Test
    fun `devrait implémenter equals correctement`() {
        val specialite = createSpecialiteDetail()

        val reference1 = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite
        )
        val reference2 = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite
        )

        assertEquals(reference1, reference2)
    }

    @Test
    fun `devrait distinguer deux références avec CIP différents`() {
        val specialite = createSpecialiteDetail()

        val reference1 = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite
        )
        val reference2 = ReferenceDetail(
            3400987654321L, "Doliprane 1000mg", 12.99, 100, 90, specialite
        )

        assertNotEquals(reference1, reference2)
    }

    @Test
    fun `devrait distinguer deux références avec libellés différents`() {
        val specialite = createSpecialiteDetail()

        val reference1 = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite
        )
        val reference2 = ReferenceDetail(
            3400123456789L, "Doliprane 500mg", 12.99, 100, 90, specialite
        )

        assertNotEquals(reference1, reference2)
    }

    @Test
    fun `devrait distinguer deux références avec prix différents`() {
        val specialite = createSpecialiteDetail()

        val reference1 = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite
        )
        val reference2 = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 14.99, 100, 90, specialite
        )

        assertNotEquals(reference1, reference2)
    }

    @Test
    fun `devrait distinguer deux références avec stocks différents`() {
        val specialite = createSpecialiteDetail()

        val reference1 = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite
        )
        val reference2 = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 50, 40, specialite
        )

        assertNotEquals(reference1, reference2)
    }

    @Test
    fun `devrait distinguer une référence avec spécialité null d'une avec spécialité non null`() {
        val specialite = createSpecialiteDetail()

        val reference1 = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite
        )
        val reference2 = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, null
        )

        assertNotEquals(reference1, reference2)
    }

    @Test
    fun `devrait être égales si les deux ont spécialité null`() {
        val reference1 = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, null
        )
        val reference2 = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, null
        )

        assertEquals(reference1, reference2)
    }

    @Test
    fun `devrait implémenter hashCode correctement`() {
        val specialite = createSpecialiteDetail()

        val reference1 = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite
        )
        val reference2 = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite
        )

        assertEquals(reference1.hashCode(), reference2.hashCode())
    }

    @Test
    fun `devrait copier avec modification du prix`() {
        val specialite = createSpecialiteDetail()
        val original = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite
        )

        val copie = original.copy(prix = 14.99)

        assertEquals(14.99, copie.prix, 0.001)
        assertEquals(12.99, original.prix, 0.001)
    }

    @Test
    fun `devrait copier avec modification du stock physique`() {
        val specialite = createSpecialiteDetail()
        val original = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite
        )

        val copie = original.copy(stockPhysique = 150)

        assertEquals(150, copie.stockPhysique)
        assertEquals(100, original.stockPhysique)
    }

    @Test
    fun `devrait copier avec modification du stock logique`() {
        val specialite = createSpecialiteDetail()
        val original = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite
        )

        val copie = original.copy(stockLogique = 80)

        assertEquals(80, copie.stockLogique)
        assertEquals(90, original.stockLogique)
    }

    @Test
    fun `devrait copier en passant la spécialité à null`() {
        val specialite = createSpecialiteDetail()
        val original = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite
        )

        val copie = original.copy(specialite = null)

        assertNull(copie.specialite)
        assertNotNull(original.specialite)
    }

    @Test
    fun `devrait copier en ajoutant une spécialité`() {
        val original = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, null
        )
        val specialite = createSpecialiteDetail()

        val copie = original.copy(specialite = specialite)

        assertNotNull(copie.specialite)
        assertNull(original.specialite)
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val specialite = createSpecialiteDetail()
        val reference = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite
        )

        val (cip, libelle, prix, stockPhys, stockLog, spec) = reference

        assertEquals(3400123456789L, cip)
        assertEquals("Doliprane 1000mg", libelle)
        assertEquals(12.99, prix, 0.001)
        assertEquals(100, stockPhys)
        assertEquals(90, stockLog)
        assertEquals(specialite, spec)
    }

    @Test
    fun `devrait accéder aux propriétés de la spécialité si non null`() {
        val specialite = createSpecialiteDetail()
        val reference = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, specialite
        )

        assertNotNull(reference.specialite)
        assertEquals(67890123L, reference.specialite?.cis)
        assertEquals("Doliprane", reference.specialite?.denomination)
        assertEquals("Sanofi", reference.specialite?.titulaire)
        assertEquals("Comprimé", reference.specialite?.formePharmaceutique)
        assertEquals("Orale", reference.specialite?.voieAdministration)
        assertEquals("PRINCEPS", reference.specialite?.typeGenerique)
    }

    @Test
    fun `devrait gérer un accès sécurisé à la spécialité avec Elvis operator`() {
        val reference = ReferenceDetail(
            3400123456789L, "Doliprane 1000mg", 12.99, 100, 90, null
        )

        val denomination = reference.specialite?.denomination ?: "Non spécifié"

        assertEquals("Non spécifié", denomination)
    }

    // Les autres tests restent identiques...
}
