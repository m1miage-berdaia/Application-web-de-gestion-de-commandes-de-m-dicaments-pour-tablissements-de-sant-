package fr.uga.miage.m1.domain.models

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour Prescription")
class PrescriptionTest {

    @Test
    fun `devrait créer une instance avec une condition`() {
        val prescription = Prescription(condition = "Liste I")

        assertEquals("Liste I", prescription.condition)
    }

    @Test
    fun `devrait implémenter equals correctement`() {
        val prescription1 = Prescription("Liste I")
        val prescription2 = Prescription("Liste I")

        assertEquals(prescription1, prescription2)
    }

    @Test
    fun `devrait distinguer deux prescriptions avec conditions différentes`() {
        val prescription1 = Prescription("Liste I")
        val prescription2 = Prescription("Liste II")

        assertNotEquals(prescription1, prescription2)
    }

    @Test
    fun `devrait implémenter hashCode correctement`() {
        val prescription1 = Prescription("Liste I")
        val prescription2 = Prescription("Liste I")

        assertEquals(prescription1.hashCode(), prescription2.hashCode())
    }

    @Test
    fun `devrait avoir des hashCode différents pour des conditions différentes`() {
        val prescription1 = Prescription("Liste I")
        val prescription2 = Prescription("Liste II")

        assertNotEquals(prescription1.hashCode(), prescription2.hashCode())
    }

    @Test
    fun `devrait copier avec modification de la condition`() {
        val original = Prescription("Liste I")
        val copie = original.copy(condition = "Liste II")

        assertEquals("Liste II", copie.condition)
        assertEquals("Liste I", original.condition)
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val prescription = Prescription("Liste I")

        val (condition) = prescription

        assertEquals("Liste I", condition)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val prescription = Prescription("Liste I")
        val toString = prescription.toString()

        assertTrue(toString.contains("condition=Liste I"))
        assertTrue(toString.contains("Prescription"))
    }

    @Test
    fun `devrait accepter une condition vide`() {
        val prescription = Prescription("")

        assertEquals("", prescription.condition)
    }

    @Test
    fun `devrait accepter une condition avec espaces`() {
        val prescription = Prescription("Liste I avec espaces")

        assertEquals("Liste I avec espaces", prescription.condition)
    }

    @Test
    fun `devrait accepter une condition longue`() {
        val conditionLongue = "Prescription médicale obligatoire - Médicament à surveillance particulière - Liste I"
        val prescription = Prescription(conditionLongue)

        assertEquals(conditionLongue, prescription.condition)
    }

    @Test
    fun `devrait accepter une condition avec caractères spéciaux`() {
        val prescription = Prescription("Liste I - Prescription (obligatoire)")

        assertEquals("Liste I - Prescription (obligatoire)", prescription.condition)
    }

    @Test
    fun `devrait accepter une condition avec accents`() {
        val prescription = Prescription("Médicament réglementé")

        assertEquals("Médicament réglementé", prescription.condition)
    }

    @Test
    fun `devrait pouvoir utiliser l'objet dans un HashSet`() {
        val prescription1 = Prescription("Liste I")
        val prescription2 = Prescription("Liste I")
        val prescription3 = Prescription("Liste II")

        val set = hashSetOf(prescription1, prescription2, prescription3)

        assertEquals(2, set.size)  // prescription1 et prescription2 sont identiques
        assertTrue(set.contains(prescription1))
        assertTrue(set.contains(prescription3))
    }

    @Test
    fun `devrait pouvoir utiliser l'objet dans une HashMap`() {
        val prescription1 = Prescription("Liste I")
        val prescription2 = Prescription("Liste I")

        val map = hashMapOf<Prescription, String>()
        map[prescription1] = "Première"
        map[prescription2] = "Seconde"  // Devrait écraser

        assertEquals(1, map.size)
        assertEquals("Seconde", map[prescription1])
    }

    @Test
    fun `devrait être utilisable comme clé de Map`() {
        val prescription = Prescription("Liste I")
        val map = mapOf(prescription to "Médicament sur ordonnance")

        assertEquals("Médicament sur ordonnance", map[prescription])
    }

    @Test
    fun `devrait gérer différentes listes de prescription`() {
        val listeI = Prescription("Liste I")
        val listeII = Prescription("Liste II")
        val stupefiant = Prescription("Stupéfiant")

        assertNotEquals(listeI, listeII)
        assertNotEquals(listeII, stupefiant)
        assertNotEquals(listeI, stupefiant)
    }

    @Test
    fun `equals devrait retourner true pour la même instance`() {
        val prescription = Prescription("Liste I")

        assertEquals(prescription, prescription)
    }

    @Test
    fun `equals devrait retourner false pour null`() {
        val prescription = Prescription("Liste I")

        assertNotEquals(prescription, null)
    }

    @Test
    fun `equals devrait retourner false pour un objet d'un autre type`() {
        val prescription = Prescription("Liste I")

        assertNotEquals(prescription, "Liste I")
        assertNotEquals(prescription, 1)
    }

    @Test
    fun `devrait distinguer les conditions sensibles à la casse`() {
        val prescription1 = Prescription("liste i")
        val prescription2 = Prescription("Liste I")

        assertNotEquals(prescription1, prescription2)
    }

    @Test
    fun `devrait gérer une condition avec seulement des espaces`() {
        val prescription = Prescription("   ")

        assertEquals("   ", prescription.condition)
        assertEquals(3, prescription.condition.length)
    }

    @Test
    fun `devrait créer plusieurs instances distinctes`() {
        val listeI = Prescription("Liste I")
        val listeII = Prescription("Liste II")
        val stupefiant = Prescription("Stupéfiant")
        val aucune = Prescription("Aucune")

        val prescriptions = setOf(listeI, listeII, stupefiant, aucune)

        assertEquals(4, prescriptions.size)
    }

    @Test
    fun `devrait gérer une condition avec retour à la ligne`() {
        val prescription = Prescription("Liste I\nPrescription obligatoire")

        assertTrue(prescription.condition.contains("\n"))
    }

    @Test
    fun `devrait gérer une condition avec tabulations`() {
        val prescription = Prescription("Liste\tI")

        assertTrue(prescription.condition.contains("\t"))
    }
}
