package fr.uga.miage.m1.domain.models

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour SubstanceDetail")
class SubstanceDetailTest {

    @Test
    fun `devrait créer une instance avec tous les attributs non null`() {
        val substance = SubstanceDetail(
            codeSubstance = 12345L,
            denominationSubstance = "Paracétamol",
            dosageSubstance = "500 mg",
            referenceSubstance = "REF-12345"
        )

        assertEquals(12345L, substance.codeSubstance)
        assertEquals("Paracétamol", substance.denominationSubstance)
        assertEquals("500 mg", substance.dosageSubstance)
        assertEquals("REF-12345", substance.referenceSubstance)
    }

    @Test
    fun `devrait créer une instance avec dosage null`() {
        val substance = SubstanceDetail(
            codeSubstance = 12345L,
            denominationSubstance = "Paracétamol",
            dosageSubstance = null,
            referenceSubstance = "REF-12345"
        )

        assertNull(substance.dosageSubstance)
        assertNotNull(substance.referenceSubstance)
    }

    @Test
    fun `devrait créer une instance avec référence null`() {
        val substance = SubstanceDetail(
            codeSubstance = 12345L,
            denominationSubstance = "Paracétamol",
            dosageSubstance = "500 mg",
            referenceSubstance = null
        )

        assertNull(substance.referenceSubstance)
        assertNotNull(substance.dosageSubstance)
    }

    @Test
    fun `devrait créer une instance avec dosage et référence null`() {
        val substance = SubstanceDetail(
            codeSubstance = 12345L,
            denominationSubstance = "Paracétamol",
            dosageSubstance = null,
            referenceSubstance = null
        )

        assertNull(substance.dosageSubstance)
        assertNull(substance.referenceSubstance)
    }

    @Test
    fun `devrait implémenter equals correctement`() {
        val substance1 = SubstanceDetail(12345L, "Paracétamol", "500 mg", "REF-12345")
        val substance2 = SubstanceDetail(12345L, "Paracétamol", "500 mg", "REF-12345")

        assertEquals(substance1, substance2)
    }

    @Test
    fun `devrait distinguer deux substances avec codes différents`() {
        val substance1 = SubstanceDetail(12345L, "Paracétamol", "500 mg", "REF-12345")
        val substance2 = SubstanceDetail(67890L, "Paracétamol", "500 mg", "REF-12345")

        assertNotEquals(substance1, substance2)
    }

    @Test
    fun `devrait distinguer deux substances avec dénominations différentes`() {
        val substance1 = SubstanceDetail(12345L, "Paracétamol", "500 mg", "REF-12345")
        val substance2 = SubstanceDetail(12345L, "Ibuprofène", "500 mg", "REF-12345")

        assertNotEquals(substance1, substance2)
    }

    @Test
    fun `devrait distinguer deux substances avec dosages différents`() {
        val substance1 = SubstanceDetail(12345L, "Paracétamol", "500 mg", "REF-12345")
        val substance2 = SubstanceDetail(12345L, "Paracétamol", "1000 mg", "REF-12345")

        assertNotEquals(substance1, substance2)
    }

    @Test
    fun `devrait distinguer deux substances avec références différentes`() {
        val substance1 = SubstanceDetail(12345L, "Paracétamol", "500 mg", "REF-12345")
        val substance2 = SubstanceDetail(12345L, "Paracétamol", "500 mg", "REF-67890")

        assertNotEquals(substance1, substance2)
    }

    @Test
    fun `devrait implémenter hashCode correctement`() {
        val substance1 = SubstanceDetail(12345L, "Paracétamol", "500 mg", "REF-12345")
        val substance2 = SubstanceDetail(12345L, "Paracétamol", "500 mg", "REF-12345")

        assertEquals(substance1.hashCode(), substance2.hashCode())
    }

    @Test
    fun `devrait copier avec modification du dosage`() {
        val original = SubstanceDetail(12345L, "Paracétamol", "500 mg", "REF-12345")
        val copie = original.copy(dosageSubstance = "1000 mg")

        assertEquals("1000 mg", copie.dosageSubstance)
        assertEquals("500 mg", original.dosageSubstance)
    }

    @Test
    fun `devrait copier avec passage du dosage à null`() {
        val original = SubstanceDetail(12345L, "Paracétamol", "500 mg", "REF-12345")
        val copie = original.copy(dosageSubstance = null)

        assertNull(copie.dosageSubstance)
        assertNotNull(original.dosageSubstance)
    }

    @Test
    fun `devrait copier avec modification de la référence`() {
        val original = SubstanceDetail(12345L, "Paracétamol", "500 mg", "REF-12345")
        val copie = original.copy(referenceSubstance = "REF-99999")

        assertEquals("REF-99999", copie.referenceSubstance)
        assertEquals("REF-12345", original.referenceSubstance)
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val substance = SubstanceDetail(12345L, "Paracétamol", "500 mg", "REF-12345")

        val (code, denom, dosage, ref) = substance

        assertEquals(12345L, code)
        assertEquals("Paracétamol", denom)
        assertEquals("500 mg", dosage)
        assertEquals("REF-12345", ref)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val substance = SubstanceDetail(12345L, "Paracétamol", "500 mg", "REF-12345")
        val toString = substance.toString()

        assertTrue(toString.contains("codeSubstance=12345"))
        assertTrue(toString.contains("denominationSubstance=Paracétamol"))
        assertTrue(toString.contains("dosageSubstance=500 mg"))
        assertTrue(toString.contains("referenceSubstance=REF-12345"))
    }

    @Test
    fun `devrait accepter une dénomination vide`() {
        val substance = SubstanceDetail(12345L, "", "500 mg", "REF-12345")

        assertEquals("", substance.denominationSubstance)
    }

    @Test
    fun `devrait accepter un dosage vide`() {
        val substance = SubstanceDetail(12345L, "Paracétamol", "", "REF-12345")

        assertEquals("", substance.dosageSubstance)
    }

    @Test
    fun `devrait gérer différents formats de dosage`() {
        val dosages = listOf(
            "500 mg",
            "1 g",
            "0.5 mg/ml",
            "100 UI"
        )

        dosages.forEach { dosage ->
            val substance = SubstanceDetail(12345L, "Substance", dosage, "REF")
            assertEquals(dosage, substance.dosageSubstance)
        }
    }

    @Test
    fun `devrait pouvoir utiliser l'objet dans un HashSet`() {
        val substance1 = SubstanceDetail(12345L, "Paracétamol", "500 mg", "REF-12345")
        val substance2 = SubstanceDetail(12345L, "Paracétamol", "500 mg", "REF-12345")
        val substance3 = SubstanceDetail(67890L, "Ibuprofène", "400 mg", "REF-67890")

        val set = hashSetOf(substance1, substance2, substance3)

        assertEquals(2, set.size)
    }

    @Test
    fun `equals devrait retourner true pour la même instance`() {
        val substance = SubstanceDetail(12345L, "Paracétamol", "500 mg", "REF-12345")

        assertEquals(substance, substance)
    }

    @Test
    fun `devrait gérer un accès sécurisé au dosage avec Elvis operator`() {
        val substance = SubstanceDetail(12345L, "Paracétamol", null, "REF-12345")

        val dosage = substance.dosageSubstance ?: "Dosage non spécifié"

        assertEquals("Dosage non spécifié", dosage)
    }
}
