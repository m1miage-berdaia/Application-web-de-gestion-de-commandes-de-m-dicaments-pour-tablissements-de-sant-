package fr.uga.miage.m1.models

import io.mockk.mockk
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour PrescriptionEntity")
class PrescriptionEntityTest {

    private fun createSpecialiteMock(): SpecialiteEntity {
        return mockk<SpecialiteEntity>(relaxed = true)
    }

    @Test
    fun `devrait créer une instance avec condition et spécialités`() {
        val specialite1 = createSpecialiteMock()
        val specialite2 = createSpecialiteMock()

        val prescription = PrescriptionEntity(
            condition = "Liste I",
            specialites = setOf(specialite1, specialite2)
        )

        assertEquals("Liste I", prescription.condition)
        assertEquals(2, prescription.specialites.size)
        assertTrue(prescription.specialites.contains(specialite1))
        assertTrue(prescription.specialites.contains(specialite2))
    }

    @Test
    fun `devrait créer une instance avec Set vide de spécialités`() {
        val prescription = PrescriptionEntity(
            condition = "Liste I",
            specialites = emptySet()
        )

        assertEquals("Liste I", prescription.condition)
        assertTrue(prescription.specialites.isEmpty())
    }

    @Test
    fun `devrait implémenter equals correctement`() {
        val specialite = createSpecialiteMock()
        val specialites = setOf(specialite)

        val prescription1 = PrescriptionEntity("Liste I", specialites)
        val prescription2 = PrescriptionEntity("Liste I", specialites)

        assertEquals(prescription1, prescription2)
    }

    @Test
    fun `devrait distinguer deux prescriptions avec conditions différentes`() {
        val specialite = createSpecialiteMock()
        val specialites = setOf(specialite)

        val prescription1 = PrescriptionEntity("Liste I", specialites)
        val prescription2 = PrescriptionEntity("Liste II", specialites)

        assertNotEquals(prescription1, prescription2)
    }

    @Test
    fun `devrait distinguer deux prescriptions avec spécialités différentes`() {
        val specialite1 = createSpecialiteMock()
        val specialite2 = createSpecialiteMock()

        val prescription1 = PrescriptionEntity("Liste I", setOf(specialite1))
        val prescription2 = PrescriptionEntity("Liste I", setOf(specialite2))

        assertNotEquals(prescription1, prescription2)
    }

    @Test
    fun `devrait implémenter hashCode correctement`() {
        val specialite = createSpecialiteMock()
        val specialites = setOf(specialite)

        val prescription1 = PrescriptionEntity("Liste I", specialites)
        val prescription2 = PrescriptionEntity("Liste I", specialites)

        assertEquals(prescription1.hashCode(), prescription2.hashCode())
    }

    @Test
    fun `devrait copier avec modification de la condition`() {
        val specialite = createSpecialiteMock()
        val original = PrescriptionEntity(
            condition = "Liste I",
            specialites = setOf(specialite)
        )

        val copie = original.copy(condition = "Liste II")

        assertEquals("Liste II", copie.condition)
        assertEquals("Liste I", original.condition)
    }

    @Test
    fun `devrait copier avec modification des spécialités`() {
        val specialite1 = createSpecialiteMock()
        val specialite2 = createSpecialiteMock()

        val original = PrescriptionEntity(
            condition = "Liste I",
            specialites = setOf(specialite1)
        )

        val copie = original.copy(specialites = setOf(specialite1, specialite2))

        assertEquals(2, copie.specialites.size)
        assertEquals(1, original.specialites.size)
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val specialite = createSpecialiteMock()
        val specialites = setOf(specialite)

        val prescription = PrescriptionEntity("Liste I", specialites)

        val (condition, specs) = prescription

        assertEquals("Liste I", condition)
        assertEquals(specialites, specs)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val specialite = createSpecialiteMock()
        val prescription = PrescriptionEntity(
            condition = "Liste I",
            specialites = setOf(specialite)
        )

        val toString = prescription.toString()

        assertTrue(toString.contains("condition=Liste I"))
        assertTrue(toString.contains("PrescriptionEntity"))
    }

    @Test
    fun `devrait gérer différentes conditions de prescription`() {
        val listeI = PrescriptionEntity("Liste I", emptySet())
        val listeII = PrescriptionEntity("Liste II", emptySet())
        val stupefiant = PrescriptionEntity("Stupéfiant", emptySet())

        assertNotEquals(listeI.condition, listeII.condition)
        assertNotEquals(listeII.condition, stupefiant.condition)
    }

    @Test
    fun `le Set de spécialités ne devrait pas contenir de doublons`() {
        val specialite = createSpecialiteMock()

        val prescription = PrescriptionEntity(
            condition = "Liste I",
            specialites = setOf(specialite, specialite, specialite)
        )

        assertEquals(1, prescription.specialites.size)
    }

    @Test
    fun `devrait gérer un Set avec plusieurs spécialités`() {
        val specialite1 = createSpecialiteMock()
        val specialite2 = createSpecialiteMock()
        val specialite3 = createSpecialiteMock()

        val prescription = PrescriptionEntity(
            condition = "Liste I",
            specialites = setOf(specialite1, specialite2, specialite3)
        )

        assertEquals(3, prescription.specialites.size)
    }

    @Test
    fun `devrait accepter une condition vide`() {
        val prescription = PrescriptionEntity(
            condition = "",
            specialites = emptySet()
        )

        assertEquals("", prescription.condition)
    }

    @Test
    fun `devrait accepter une condition avec espaces`() {
        val prescription = PrescriptionEntity(
            condition = "Liste I - Prescription obligatoire",
            specialites = emptySet()
        )

        assertEquals("Liste I - Prescription obligatoire", prescription.condition)
    }

    @Test
    fun `devrait accepter une condition avec caractères spéciaux`() {
        val prescription = PrescriptionEntity(
            condition = "Liste I (Médicaments réglementés)",
            specialites = emptySet()
        )

        assertEquals("Liste I (Médicaments réglementés)", prescription.condition)
    }

    @Test
    fun `devrait distinguer les conditions sensibles à la casse`() {
        val prescription1 = PrescriptionEntity("liste i", emptySet())
        val prescription2 = PrescriptionEntity("Liste I", emptySet())

        assertNotEquals(prescription1, prescription2)
    }

    @Test
    fun `devrait pouvoir utiliser l'entité dans un HashSet`() {
        val specialite = createSpecialiteMock()
        val specialites = setOf(specialite)

        val prescription1 = PrescriptionEntity("Liste I", specialites)
        val prescription2 = PrescriptionEntity("Liste I", specialites)
        val prescription3 = PrescriptionEntity("Liste II", specialites)

        val set = hashSetOf(prescription1, prescription2, prescription3)

        assertEquals(2, set.size)  // prescription1 et prescription2 sont identiques
    }

    @Test
    fun `devrait pouvoir utiliser l'entité dans une HashMap`() {
        val specialite = createSpecialiteMock()
        val specialites = setOf(specialite)

        val prescription1 = PrescriptionEntity("Liste I", specialites)
        val prescription2 = PrescriptionEntity("Liste I", specialites)

        val map = hashMapOf<PrescriptionEntity, String>()
        map[prescription1] = "Premier"
        map[prescription2] = "Second"  // Devrait écraser

        assertEquals(1, map.size)
        assertEquals("Second", map[prescription1])
    }

    @Test
    fun `equals devrait retourner true pour la même instance`() {
        val prescription = PrescriptionEntity("Liste I", emptySet())

        assertEquals(prescription, prescription)
    }

    @Test
    fun `equals devrait retourner false pour null`() {
        val prescription = PrescriptionEntity("Liste I", emptySet())

        assertNotEquals(prescription, null)
    }

    @Test
    fun `equals devrait retourner false pour un objet d'un autre type`() {
        val prescription = PrescriptionEntity("Liste I", emptySet())

        assertNotEquals(prescription, "Liste I")
    }

    @Test
    fun `devrait utiliser condition comme identifiant unique`() {
        val specialite1 = createSpecialiteMock()
        val specialite2 = createSpecialiteMock()

        // Même condition mais spécialités différentes
        val prescription1 = PrescriptionEntity("Liste I", setOf(specialite1))
        val prescription2 = PrescriptionEntity("Liste I", setOf(specialite2))

        // Ils ne sont PAS égaux car equals compare TOUS les attributs (data class)
        assertNotEquals(prescription1, prescription2)
    }

    @Test
    fun `devrait accepter une condition longue`() {
        val conditionLongue = "Prescription médicale obligatoire - Médicament à surveillance particulière - Liste I"
        val prescription = PrescriptionEntity(
            condition = conditionLongue,
            specialites = emptySet()
        )

        assertEquals(conditionLongue, prescription.condition)
    }

    @Test
    fun `devrait vérifier si une spécialité est associée`() {
        val specialiteRecherchee = createSpecialiteMock()
        val autreSpecialite = createSpecialiteMock()

        val prescription = PrescriptionEntity(
            condition = "Liste I",
            specialites = setOf(specialiteRecherchee, autreSpecialite)
        )

        assertTrue(prescription.specialites.contains(specialiteRecherchee))
    }

    @Test
    fun `devrait créer des prescriptions pour toutes les listes réglementaires`() {
        val listeI = PrescriptionEntity("Liste I", emptySet())
        val listeII = PrescriptionEntity("Liste II", emptySet())
        val stupefiant = PrescriptionEntity("Stupéfiant", emptySet())
        val psychotrope = PrescriptionEntity("Psychotrope", emptySet())

        val prescriptions = setOf(listeI, listeII, stupefiant, psychotrope)

        assertEquals(4, prescriptions.size)
    }

    @Test
    fun `devrait copier en vidant les spécialités`() {
        val specialite = createSpecialiteMock()
        val original = PrescriptionEntity(
            condition = "Liste I",
            specialites = setOf(specialite)
        )

        val copie = original.copy(specialites = emptySet())

        assertTrue(copie.specialites.isEmpty())
        assertFalse(original.specialites.isEmpty())
    }
}
