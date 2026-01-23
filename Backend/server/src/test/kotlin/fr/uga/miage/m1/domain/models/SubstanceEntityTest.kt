package fr.uga.miage.m1.models

import fr.uga.miage.m1.models.enums.NatureSubstance
import io.mockk.mockk
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour SubstanceEntity")
class SubstanceEntityTest {

    private fun createSpecialiteMock(): SpecialiteEntity {
        return mockk<SpecialiteEntity>(relaxed = true)
    }

    @Test
    fun `devrait créer une instance avec tous les attributs non null`() {
        val specialite1 = createSpecialiteMock()
        val specialite2 = createSpecialiteMock()

        val substance = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA,
            specialites = setOf(specialite1, specialite2)
        )

        assertEquals(12345L, substance.codeSubstance)
        assertEquals("Paracétamol", substance.nomSubstance)
        assertEquals("500 mg", substance.dosage)
        assertEquals("REF-12345", substance.reference)
        assertEquals(NatureSubstance.SA, substance.nature)
        assertEquals(2, substance.specialites.size)
    }

    @Test
    fun `devrait créer une instance avec dosage null`() {
        val substance = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = null,
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )

        assertNull(substance.dosage)
        assertNotNull(substance.reference)
    }

    @Test
    fun `devrait créer une instance avec référence null`() {
        val substance = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = null,
            nature = NatureSubstance.SA
        )

        assertNull(substance.reference)
        assertNotNull(substance.dosage)
    }

    @Test
    fun `devrait créer une instance avec dosage et référence null`() {
        val substance = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = null,
            reference = null,
            nature = NatureSubstance.SA
        )

        assertNull(substance.dosage)
        assertNull(substance.reference)
    }

    @Test
    fun `devrait créer une instance avec Set vide de spécialités par défaut`() {
        val substance = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )

        assertTrue(substance.specialites.isEmpty())
    }

    @Test
    fun `equals devrait être basé uniquement sur le codeSubstance`() {
        val substance1 = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )
        val substance2 = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Ibuprofène",  // Nom différent
            dosage = "1000 mg",  // Dosage différent
            reference = "REF-99999",  // Référence différente
            nature = NatureSubstance.FT  // Nature différente
        )

        assertEquals(substance1, substance2)  // Égaux car même codeSubstance
    }

    @Test
    fun `equals devrait distinguer deux substances avec codes différents`() {
        val substance1 = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )
        val substance2 = SubstanceEntity(
            codeSubstance = 67890L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )

        assertNotEquals(substance1, substance2)
    }

    @Test
    fun `equals devrait retourner true pour la même instance`() {
        val substance = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )

        assertEquals(substance, substance)
    }

    @Test
    fun `equals devrait retourner false pour null`() {
        val substance = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )

        assertNotEquals(substance, null)
    }

    @Test
    fun `equals devrait retourner false pour un objet d'un autre type`() {
        val substance = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )

        assertNotEquals(substance, "String")
        assertNotEquals(substance, 12345L)
    }

    @Test
    fun `hashCode devrait être basé uniquement sur le codeSubstance`() {
        val substance1 = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )
        val substance2 = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Ibuprofène",
            dosage = "1000 mg",
            reference = "REF-99999",
            nature = NatureSubstance.FT
        )

        assertEquals(substance1.hashCode(), substance2.hashCode())
    }

    @Test
    fun `hashCode devrait être différent pour des codes différents`() {
        val substance1 = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )
        val substance2 = SubstanceEntity(
            codeSubstance = 67890L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )

        assertNotEquals(substance1.hashCode(), substance2.hashCode())
    }

    @Test
    fun `devrait copier avec modification du nom`() {
        val original = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )

        val copie = original.copy(nomSubstance = "Ibuprofène")

        assertEquals("Ibuprofène", copie.nomSubstance)
        assertEquals("Paracétamol", original.nomSubstance)
    }

    @Test
    fun `devrait copier avec modification du dosage`() {
        val original = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )

        val copie = original.copy(dosage = "1000 mg")

        assertEquals("1000 mg", copie.dosage)
        assertEquals("500 mg", original.dosage)
    }

    @Test
    fun `devrait copier avec passage du dosage à null`() {
        val original = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )

        val copie = original.copy(dosage = null)

        assertNull(copie.dosage)
        assertNotNull(original.dosage)
    }

    @Test
    fun `devrait copier avec modification de la nature`() {
        val original = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )

        val copie = original.copy(nature = NatureSubstance.FT)

        assertEquals(NatureSubstance.FT, copie.nature)
        assertEquals(NatureSubstance.SA, original.nature)
    }

    @Test
    fun `devrait copier avec ajout de spécialités`() {
        val original = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )
        val specialite = createSpecialiteMock()

        val copie = original.copy(specialites = setOf(specialite))

        assertEquals(1, copie.specialites.size)
        assertTrue(original.specialites.isEmpty())
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val specialite = createSpecialiteMock()

        val substance = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA,
            specialites = setOf(specialite)
        )

        val (code, nom, dosage, ref, nat, specs) = substance

        assertEquals(12345L, code)
        assertEquals("Paracétamol", nom)
        assertEquals("500 mg", dosage)
        assertEquals("REF-12345", ref)
        assertEquals(NatureSubstance.SA, nat)
        assertEquals(setOf(specialite), specs)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val substance = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )

        val toString = substance.toString()

        assertTrue(toString.contains("codeSubstance=12345"))
        assertTrue(toString.contains("nomSubstance=Paracétamol"))
        assertTrue(toString.contains("dosage=500 mg"))
        assertTrue(toString.contains("reference=REF-12345"))
    }

    @Test
    fun `devrait accepter un nom vide`() {
        val substance = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )

        assertEquals("", substance.nomSubstance)
    }

    @Test
    fun `devrait accepter un nom jusqu'à 1000 caractères`() {
        val nomLong = "A".repeat(1000)

        val substance = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = nomLong,
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )

        assertEquals(1000, substance.nomSubstance.length)
    }

    @Test
    fun `devrait gérer toutes les natures de substance`() {
        val substanceSA = SubstanceEntity(
            1L, "Substance SA", "100 mg", "REF-1", NatureSubstance.SA
        )
        val substanceFT = SubstanceEntity(
            2L, "Substance FT", "200 mg", "REF-2", NatureSubstance.FT
        )

        assertEquals(NatureSubstance.SA, substanceSA.nature)
        assertEquals(NatureSubstance.FT, substanceFT.nature)
    }

    @Test
    fun `devrait gérer plusieurs spécialités`() {
        val spec1 = createSpecialiteMock()
        val spec2 = createSpecialiteMock()
        val spec3 = createSpecialiteMock()

        val substance = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA,
            specialites = setOf(spec1, spec2, spec3)
        )

        assertEquals(3, substance.specialites.size)
    }

    @Test
    fun `le Set de spécialités ne devrait pas contenir de doublons`() {
        val specialite = createSpecialiteMock()

        val substance = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA,
            specialites = setOf(specialite, specialite, specialite)
        )

        assertEquals(1, substance.specialites.size)
    }

    @Test
    fun `devrait pouvoir utiliser l'entité dans une HashMap`() {
        val substance1 = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )
        val substance2 = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Ibuprofène",  // Même code, nom différent
            dosage = "1000 mg",
            reference = "REF-99999",
            nature = NatureSubstance.FT
        )

        val map = hashMapOf<SubstanceEntity, String>()
        map[substance1] = "Premier"
        map[substance2] = "Second"  // Devrait écraser car même codeSubstance

        assertEquals(1, map.size)
        assertEquals("Second", map[substance1])
    }

    @Test
    fun `devrait pouvoir utiliser l'entité dans un HashSet`() {
        val substance1 = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )
        val substance2 = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Ibuprofène",
            dosage = "1000 mg",
            reference = "REF-99999",
            nature = NatureSubstance.FT
        )
        val substance3 = SubstanceEntity(
            codeSubstance = 67890L,
            nomSubstance = "Aspirine",
            dosage = "300 mg",
            reference = "REF-67890",
            nature = NatureSubstance.SA
        )

        val set = hashSetOf(substance1, substance2, substance3)

        assertEquals(2, set.size)  // substance1 et substance2 sont identiques (même code)
    }

    @Test
    fun `devrait accepter un dosage vide`() {
        val substance = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )

        assertEquals("", substance.dosage)
    }

    @Test
    fun `devrait accepter une référence vide`() {
        val substance = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol",
            dosage = "500 mg",
            reference = "",
            nature = NatureSubstance.SA
        )

        assertEquals("", substance.reference)
    }

    @Test
    fun `devrait gérer différents formats de dosage`() {
        val dosages = listOf(
            "500 mg",
            "1 g",
            "0.5 mg/ml",
            "100 UI",
            "2.5 mg par comprimé"
        )

        dosages.forEachIndexed { index, dosage ->
            val substance = SubstanceEntity(
                codeSubstance = index.toLong(),
                nomSubstance = "Substance $index",
                dosage = dosage,
                reference = "REF-$index",
                nature = NatureSubstance.SA
            )
            assertEquals(dosage, substance.dosage)
        }
    }

    @Test
    fun `devrait gérer différents formats de référence`() {
        val references = listOf(
            "REF-12345",
            "ABC-123",
            "2024-SUB-001",
            "PARA-500MG"
        )

        references.forEachIndexed { index, reference ->
            val substance = SubstanceEntity(
                codeSubstance = index.toLong(),
                nomSubstance = "Substance $index",
                dosage = "100 mg",
                reference = reference,
                nature = NatureSubstance.SA
            )
            assertEquals(reference, substance.reference)
        }
    }

    @Test
    fun `devrait pouvoir filtrer les substances par nature`() {
        val substancesSA = listOf(
            SubstanceEntity(1L, "Sub 1", "100 mg", "REF-1", NatureSubstance.SA),
            SubstanceEntity(2L, "Sub 2", "200 mg", "REF-2", NatureSubstance.SA)
        )
        val substancesFT = listOf(
            SubstanceEntity(3L, "Sub 3", "300 mg", "REF-3", NatureSubstance.FT)
        )

        val toutes = substancesSA + substancesFT

        val filtreesSA = toutes.filter { it.nature == NatureSubstance.SA }
        val filtreesFT = toutes.filter { it.nature == NatureSubstance.FT }

        assertEquals(2, filtreesSA.size)
        assertEquals(1, filtreesFT.size)
    }

    @Test
    fun `devrait pouvoir créer une map par code`() {
        val substances = listOf(
            SubstanceEntity(1L, "Paracétamol", "500 mg", "REF-1", NatureSubstance.SA),
            SubstanceEntity(2L, "Ibuprofène", "400 mg", "REF-2", NatureSubstance.SA),
            SubstanceEntity(3L, "Aspirine", "300 mg", "REF-3", NatureSubstance.FT)
        )

        val mapParCode = substances.associateBy { it.codeSubstance }

        assertEquals(3, mapParCode.size)
        assertEquals("Paracétamol", mapParCode[1L]?.nomSubstance)
        assertEquals("Ibuprofène", mapParCode[2L]?.nomSubstance)
        assertEquals("Aspirine", mapParCode[3L]?.nomSubstance)
    }

    @Test
    fun `devrait vérifier si le nom contient un mot-clé`() {
        val substance = SubstanceEntity(
            codeSubstance = 12345L,
            nomSubstance = "Paracétamol 1000mg",
            dosage = "1000 mg",
            reference = "REF-12345",
            nature = NatureSubstance.SA
        )

        assertTrue(substance.nomSubstance.contains("Paracétamol"))
        assertTrue(substance.nomSubstance.contains("1000mg"))
        assertFalse(substance.nomSubstance.contains("Ibuprofène"))
    }

    @Test
    fun `devrait gérer l'accès sécurisé au dosage avec Elvis operator`() {
        val substanceAvecDosage = SubstanceEntity(
            1L, "Substance 1", "500 mg", "REF-1", NatureSubstance.SA
        )
        val substanceSansDosage = SubstanceEntity(
            2L, "Substance 2", null, "REF-2", NatureSubstance.SA
        )

        val dosage1 = substanceAvecDosage.dosage ?: "Non spécifié"
        val dosage2 = substanceSansDosage.dosage ?: "Non spécifié"

        assertEquals("500 mg", dosage1)
        assertEquals("Non spécifié", dosage2)
    }

    @Test
    fun `devrait gérer l'accès sécurisé à la référence avec Elvis operator`() {
        val substanceAvecRef = SubstanceEntity(
            1L, "Substance 1", "500 mg", "REF-1", NatureSubstance.SA
        )
        val substanceSansRef = SubstanceEntity(
            2L, "Substance 2", "500 mg", null, NatureSubstance.SA
        )

        val ref1 = substanceAvecRef.reference ?: "N/A"
        val ref2 = substanceSansRef.reference ?: "N/A"

        assertEquals("REF-1", ref1)
        assertEquals("N/A", ref2)
    }
}
