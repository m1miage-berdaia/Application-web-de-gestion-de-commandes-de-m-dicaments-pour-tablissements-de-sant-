package fr.uga.miage.m1.domain.models

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour SpecialiteDetail")
class SpecialiteDetailTest {

    private fun createSubstanceDetail(): SubstanceDetail {
        return SubstanceDetail(
            codeSubstance = 12345L,
            denominationSubstance = "Paracétamol",
            dosageSubstance = "500 mg",
            referenceSubstance = "REF-12345"
        )
    }

    private fun createGroupeGeneriqueDetail(): GroupeGeneriqueDetail {
        return GroupeGeneriqueDetail(
            idGroupe = 1L,
            libelleGroupe = "Groupe Paracétamol"
        )
    }

    @Test
    fun `devrait créer une instance avec tous les attributs non null`() {
        val substance1 = createSubstanceDetail()
        val substance2 = SubstanceDetail(67890L, "Caféine", "100 mg", "REF-67890")
        val groupe = createGroupeGeneriqueDetail()

        val specialite = SpecialiteDetail(
            cis = 67890123L,
            denomination = "Doliprane",
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            substances = listOf(substance1, substance2),
            groupeGenerique = groupe,
            typeGenerique = "PRINCEPS"
        )

        assertEquals(67890123L, specialite.cis)
        assertEquals("Doliprane", specialite.denomination)
        assertEquals("Comprimé", specialite.formePharmaceutique)
        assertEquals("Orale", specialite.voieAdministration)
        assertEquals("Sanofi", specialite.titulaire)
        assertEquals(2, specialite.substances.size)
        assertEquals(groupe, specialite.groupeGenerique)
        assertEquals("PRINCEPS", specialite.typeGenerique)
    }

    @Test
    fun `devrait créer une instance avec dénomination null`() {
        val specialite = SpecialiteDetail(
            cis = 67890123L,
            denomination = null,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            substances = emptyList(),
            groupeGenerique = null,
            typeGenerique = "PRINCEPS"
        )

        assertNull(specialite.denomination)
    }

    @Test
    fun `devrait créer une instance avec groupeGenerique null`() {
        val specialite = SpecialiteDetail(
            cis = 67890123L,
            denomination = "Doliprane",
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            substances = emptyList(),
            groupeGenerique = null,
            typeGenerique = "PRINCEPS"
        )

        assertNull(specialite.groupeGenerique)
    }

    @Test
    fun `devrait créer une instance avec collection vide de substances`() {
        val specialite = SpecialiteDetail(
            cis = 67890123L,
            denomination = "Doliprane",
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            substances = emptyList(),
            groupeGenerique = null,
            typeGenerique = "PRINCEPS"
        )

        assertTrue(specialite.substances.isEmpty())
    }

    @Test
    fun `devrait implémenter equals correctement`() {
        val substance = createSubstanceDetail()
        val groupe = createGroupeGeneriqueDetail()
        val substances = listOf(substance)

        val specialite1 = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", substances, groupe, "PRINCEPS"
        )
        val specialite2 = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", substances, groupe, "PRINCEPS"
        )

        assertEquals(specialite1, specialite2)
    }

    @Test
    fun `devrait distinguer deux spécialités avec CIS différents`() {
        val specialite1 = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )
        val specialite2 = SpecialiteDetail(
            12345678L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )

        assertNotEquals(specialite1, specialite2)
    }

    @Test
    fun `devrait distinguer deux spécialités avec dénominations différentes`() {
        val specialite1 = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )
        val specialite2 = SpecialiteDetail(
            67890123L, "Efferalgan", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )

        assertNotEquals(specialite1, specialite2)
    }

    @Test
    fun `devrait distinguer deux spécialités avec formes pharmaceutiques différentes`() {
        val specialite1 = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )
        val specialite2 = SpecialiteDetail(
            67890123L, "Doliprane", "Gélule", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )

        assertNotEquals(specialite1, specialite2)
    }

    @Test
    fun `devrait distinguer deux spécialités avec voies d'administration différentes`() {
        val specialite1 = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )
        val specialite2 = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Injectable",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )

        assertNotEquals(specialite1, specialite2)
    }

    @Test
    fun `devrait distinguer deux spécialités avec types génériques différents`() {
        val specialite1 = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )
        val specialite2 = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "GENERIQUE"
        )

        assertNotEquals(specialite1, specialite2)
    }

    @Test
    fun `devrait implémenter hashCode correctement`() {
        val substance = createSubstanceDetail()
        val groupe = createGroupeGeneriqueDetail()
        val substances = listOf(substance)

        val specialite1 = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", substances, groupe, "PRINCEPS"
        )
        val specialite2 = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", substances, groupe, "PRINCEPS"
        )

        assertEquals(specialite1.hashCode(), specialite2.hashCode())
    }

    @Test
    fun `devrait copier avec modification de la dénomination`() {
        val original = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )

        val copie = original.copy(denomination = "Efferalgan")

        assertEquals("Efferalgan", copie.denomination)
        assertEquals("Doliprane", original.denomination)
    }

    @Test
    fun `devrait copier avec modification de la forme pharmaceutique`() {
        val original = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )

        val copie = original.copy(formePharmaceutique = "Gélule")

        assertEquals("Gélule", copie.formePharmaceutique)
        assertEquals("Comprimé", original.formePharmaceutique)
    }

    @Test
    fun `devrait copier avec modification des substances`() {
        val original = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )
        val substance = createSubstanceDetail()

        val copie = original.copy(substances = listOf(substance))

        assertEquals(1, copie.substances.size)
        assertTrue(original.substances.isEmpty())
    }

    @Test
    fun `devrait copier avec passage de dénomination à null`() {
        val original = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )

        val copie = original.copy(denomination = null)

        assertNull(copie.denomination)
        assertNotNull(original.denomination)
    }

    @Test
    fun `devrait copier avec ajout d'un groupe générique`() {
        val original = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )
        val groupe = createGroupeGeneriqueDetail()

        val copie = original.copy(groupeGenerique = groupe)

        assertNotNull(copie.groupeGenerique)
        assertNull(original.groupeGenerique)
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val substance = createSubstanceDetail()
        val groupe = createGroupeGeneriqueDetail()
        val substances = listOf(substance)

        val specialite = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", substances, groupe, "PRINCEPS"
        )

        val (cis, denom, forme, voie, titul, subst, grp, typeGen) = specialite

        assertEquals(67890123L, cis)
        assertEquals("Doliprane", denom)
        assertEquals("Comprimé", forme)
        assertEquals("Orale", voie)
        assertEquals("Sanofi", titul)
        assertEquals(substances, subst)
        assertEquals(groupe, grp)
        assertEquals("PRINCEPS", typeGen)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val specialite = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )

        val toString = specialite.toString()

        assertTrue(toString.contains("cis=67890123"))
        assertTrue(toString.contains("denomination=Doliprane"))
        assertTrue(toString.contains("formePharmaceutique=Comprimé"))
        assertTrue(toString.contains("titulaire=Sanofi"))
    }

    @Test
    fun `devrait accepter une dénomination vide`() {
        val specialite = SpecialiteDetail(
            67890123L, "", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )

        assertEquals("", specialite.denomination)
    }

    @Test
    fun `devrait accepter un titulaire vide`() {
        val specialite = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "", emptyList(), null, "PRINCEPS"
        )

        assertEquals("", specialite.titulaire)
    }

    @Test
    fun `devrait gérer plusieurs substances`() {
        val substance1 = SubstanceDetail(1L, "Paracétamol", "500 mg", null)
        val substance2 = SubstanceDetail(2L, "Caféine", "100 mg", null)
        val substance3 = SubstanceDetail(3L, "Codéine", "30 mg", null)

        val specialite = SpecialiteDetail(
            67890123L, "Médicament composé", "Comprimé", "Orale",
            "Sanofi", listOf(substance1, substance2, substance3), null, "PRINCEPS"
        )

        assertEquals(3, specialite.substances.size)
    }

    @Test
    fun `devrait gérer différents types génériques`() {
        val princeps = SpecialiteDetail(
            1L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )
        val generique = SpecialiteDetail(
            2L, "Paracétamol Biogaran", "Comprimé", "Orale",
            "Biogaran", emptyList(), null, "GENERIQUE"
        )

        assertNotEquals(princeps.typeGenerique, generique.typeGenerique)
    }

    @Test
    fun `devrait pouvoir utiliser l'objet dans un HashSet`() {
        val specialite1 = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )
        val specialite2 = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )
        val specialite3 = SpecialiteDetail(
            12345678L, "Efferalgan", "Comprimé", "Orale",
            "UPSA", emptyList(), null, "PRINCEPS"
        )

        val set = hashSetOf(specialite1, specialite2, specialite3)

        assertEquals(2, set.size)
    }

    @Test
    fun `devrait pouvoir utiliser l'objet dans une HashMap`() {
        val specialite1 = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )
        val specialite2 = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )

        val map = hashMapOf<SpecialiteDetail, String>()
        map[specialite1] = "Premier"
        map[specialite2] = "Second"

        assertEquals(1, map.size)
        assertEquals("Second", map[specialite1])
    }

    @Test
    fun `equals devrait retourner true pour la même instance`() {
        val specialite = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )

        assertEquals(specialite, specialite)
    }

    @Test
    fun `equals devrait retourner false pour null`() {
        val specialite = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )

        assertNotEquals(specialite, null)
    }

    @Test
    fun `equals devrait retourner false pour un objet d'un autre type`() {
        val specialite = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )

        assertNotEquals(specialite, "String")
    }

    @Test
    fun `devrait gérer un accès sécurisé à la dénomination avec Elvis operator`() {
        val specialite = SpecialiteDetail(
            67890123L, null, "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )

        val denomination = specialite.denomination ?: "Dénomination inconnue"

        assertEquals("Dénomination inconnue", denomination)
    }

    @Test
    fun `devrait gérer un accès sécurisé au groupe générique avec Elvis operator`() {
        val specialite = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", emptyList(), null, "PRINCEPS"
        )

        val libelleGroupe = specialite.groupeGenerique?.libelleGroupe ?: "Aucun groupe"

        assertEquals("Aucun groupe", libelleGroupe)
    }

    @Test
    fun `devrait vérifier si la spécialité contient une substance spécifique`() {
        val paracetamol = SubstanceDetail(1L, "Paracétamol", "500 mg", null)
        val cafeine = SubstanceDetail(2L, "Caféine", "100 mg", null)

        val specialite = SpecialiteDetail(
            67890123L, "Doliprane", "Comprimé", "Orale",
            "Sanofi", listOf(paracetamol, cafeine), null, "PRINCEPS"
        )

        assertTrue(specialite.substances.any { it.denominationSubstance == "Paracétamol" })
    }
}
