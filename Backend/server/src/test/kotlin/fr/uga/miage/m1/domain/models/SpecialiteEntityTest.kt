package fr.uga.miage.m1.models

import fr.uga.miage.m1.models.enums.TypeGenerique
import io.mockk.mockk
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour SpecialiteEntity")
class SpecialiteEntityTest {

    private fun createGroupeGeneriqueMock(): GroupeGeneriqueEntity {
        return mockk<GroupeGeneriqueEntity>(relaxed = true)
    }

    private fun createReferenceMock(): ReferenceEntity {
        return mockk<ReferenceEntity>(relaxed = true)
    }

    private fun createSubstanceMock(): SubstanceEntity {
        return mockk<SubstanceEntity>(relaxed = true)
    }

    private fun createPrescriptionMock(): PrescriptionEntity {
        return mockk<PrescriptionEntity>(relaxed = true)
    }

    private fun createIndisponibiliteMock(): IndisponibiliteEntity {
        return mockk<IndisponibiliteEntity>(relaxed = true)
    }

    @Test
    fun `devrait créer une instance avec tous les attributs non null`() {
        val groupe = createGroupeGeneriqueMock()
        val reference = createReferenceMock()
        val substance = createSubstanceMock()
        val prescription = createPrescriptionMock()
        val indisponibilite = createIndisponibiliteMock()

        val specialite = SpecialiteEntity(
            cis = 67890123L,
            description = "Doliprane 1000mg",
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = groupe,
            references = setOf(reference),
            typegenerique = TypeGenerique.PRINCEPS,
            substances = setOf(substance),
            prescriptions = setOf(prescription),
            indisponibilites = setOf(indisponibilite)
        )

        assertEquals(67890123L, specialite.cis)
        assertEquals("Doliprane 1000mg", specialite.description)
        assertEquals("Comprimé", specialite.formePharmaceutique)
        assertEquals("Orale", specialite.voieAdministration)
        assertEquals("Sanofi", specialite.titulaire)
        assertEquals(groupe, specialite.groupeGenerique)
        assertEquals(1, specialite.references.size)
        assertEquals(TypeGenerique.PRINCEPS, specialite.typegenerique)
        assertEquals(1, specialite.substances.size)
        assertEquals(1, specialite.prescriptions.size)
        assertEquals(1, specialite.indisponibilites.size)
    }

    @Test
    fun `devrait créer une instance avec description null`() {
        val specialite = SpecialiteEntity(
            cis = 67890123L,
            description = null,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )

        assertNull(specialite.description)
    }

    @Test
    fun `devrait créer une instance avec description par défaut null`() {
        val specialite = SpecialiteEntity(
            cis = 67890123L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )

        assertNull(specialite.description)
    }

    @Test
    fun `devrait créer une instance avec groupeGenerique null`() {
        val specialite = SpecialiteEntity(
            cis = 67890123L,
            description = "Doliprane",
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )

        assertNull(specialite.groupeGenerique)
    }

    @Test
    fun `devrait créer une instance avec collections vides par défaut`() {
        val specialite = SpecialiteEntity(
            cis = 67890123L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )

        assertTrue(specialite.references.isEmpty())
        assertTrue(specialite.substances.isEmpty())
        assertTrue(specialite.prescriptions.isEmpty())
        assertTrue(specialite.indisponibilites.isEmpty())
    }

    @Test
    fun `equals devrait être basé uniquement sur le CIS`() {
        val specialite1 = SpecialiteEntity(
            cis = 67890123L,
            description = "Doliprane",
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )
        val specialite2 = SpecialiteEntity(
            cis = 67890123L,
            description = "Efferalgan",  // Description différente
            formePharmaceutique = "Gélule",  // Forme différente
            voieAdministration = "Injectable",  // Voie différente
            titulaire = "UPSA",  // Titulaire différent
            groupeGenerique = null,
            typegenerique = TypeGenerique.GENERIQUE  // Type différent
        )

        assertEquals(specialite1, specialite2)  // Égaux car même CIS
    }

    @Test
    fun `equals devrait distinguer deux spécialités avec CIS différents`() {
        val specialite1 = SpecialiteEntity(
            cis = 67890123L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )
        val specialite2 = SpecialiteEntity(
            cis = 12345678L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )

        assertNotEquals(specialite1, specialite2)
    }

    @Test
    fun `equals devrait retourner true pour la même instance`() {
        val specialite = SpecialiteEntity(
            cis = 67890123L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )

        assertEquals(specialite, specialite)
    }

    @Test
    fun `equals devrait retourner false pour null`() {
        val specialite = SpecialiteEntity(
            cis = 67890123L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )

        assertNotEquals(specialite, null)
    }

    @Test
    fun `equals devrait retourner false pour un objet d'un autre type`() {
        val specialite = SpecialiteEntity(
            cis = 67890123L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )

        assertNotEquals(specialite, "String")
    }

    @Test
    fun `hashCode devrait être basé uniquement sur le CIS`() {
        val specialite1 = SpecialiteEntity(
            cis = 67890123L,
            description = "Doliprane",
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )
        val specialite2 = SpecialiteEntity(
            cis = 67890123L,
            description = "Efferalgan",
            formePharmaceutique = "Gélule",
            voieAdministration = "Injectable",
            titulaire = "UPSA",
            groupeGenerique = null,
            typegenerique = TypeGenerique.GENERIQUE
        )

        assertEquals(specialite1.hashCode(), specialite2.hashCode())
    }

    @Test
    fun `hashCode devrait être différent pour des CIS différents`() {
        val specialite1 = SpecialiteEntity(
            cis = 67890123L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )
        val specialite2 = SpecialiteEntity(
            cis = 12345678L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )

        assertNotEquals(specialite1.hashCode(), specialite2.hashCode())
    }

    @Test
    fun `devrait copier avec modification de la description`() {
        val original = SpecialiteEntity(
            cis = 67890123L,
            description = "Doliprane",
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )

        val copie = original.copy(description = "Efferalgan")

        assertEquals("Efferalgan", copie.description)
        assertEquals("Doliprane", original.description)
    }

    @Test
    fun `devrait copier avec modification du type générique`() {
        val original = SpecialiteEntity(
            cis = 67890123L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )

        val copie = original.copy(typegenerique = TypeGenerique.GENERIQUE)

        assertEquals(TypeGenerique.GENERIQUE, copie.typegenerique)
        assertEquals(TypeGenerique.PRINCEPS, original.typegenerique)
    }

    @Test
    fun `devrait copier avec ajout d'un groupe générique`() {
        val original = SpecialiteEntity(
            cis = 67890123L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )
        val groupe = createGroupeGeneriqueMock()

        val copie = original.copy(groupeGenerique = groupe)

        assertNotNull(copie.groupeGenerique)
        assertNull(original.groupeGenerique)
    }

    @Test
    fun `devrait copier avec ajout de références`() {
        val original = SpecialiteEntity(
            cis = 67890123L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )
        val reference = createReferenceMock()

        val copie = original.copy(references = setOf(reference))

        assertEquals(1, copie.references.size)
        assertTrue(original.references.isEmpty())
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val groupe = createGroupeGeneriqueMock()
        val reference = createReferenceMock()
        val substance = createSubstanceMock()
        val prescription = createPrescriptionMock()
        val indisponibilite = createIndisponibiliteMock()

        val specialite = SpecialiteEntity(
            cis = 67890123L,
            description = "Doliprane",
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = groupe,
            references = setOf(reference),
            typegenerique = TypeGenerique.PRINCEPS,
            substances = setOf(substance),
            prescriptions = setOf(prescription),
            indisponibilites = setOf(indisponibilite)
        )

        val (cis, desc, forme, voie, titul, grp, refs, typeGen, subst, presc, indispo) = specialite

        assertEquals(67890123L, cis)
        assertEquals("Doliprane", desc)
        assertEquals("Comprimé", forme)
        assertEquals("Orale", voie)
        assertEquals("Sanofi", titul)
        assertEquals(groupe, grp)
        assertEquals(setOf(reference), refs)
        assertEquals(TypeGenerique.PRINCEPS, typeGen)
        assertEquals(setOf(substance), subst)
        assertEquals(setOf(prescription), presc)
        assertEquals(setOf(indisponibilite), indispo)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val specialite = SpecialiteEntity(
            cis = 67890123L,
            description = "Doliprane",
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )

        val toString = specialite.toString()

        assertTrue(toString.contains("cis=67890123"))
        assertTrue(toString.contains("description=Doliprane"))
        assertTrue(toString.contains("formePharmaceutique=Comprimé"))
    }

    @Test
    fun `devrait accepter une description vide`() {
        val specialite = SpecialiteEntity(
            cis = 67890123L,
            description = "",
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )

        assertEquals("", specialite.description)
    }

    @Test
    fun `devrait accepter une description jusqu'à 1000 caractères`() {
        val descriptionLongue = "A".repeat(1000)
        val specialite = SpecialiteEntity(
            cis = 67890123L,
            description = descriptionLongue,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )

        assertEquals(1000, specialite.description?.length)
    }

    @Test
    fun `devrait gérer tous les types génériques`() {
        val princeps = SpecialiteEntity(
            cis = 1L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )
        val generique = SpecialiteEntity(
            cis = 2L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Biogaran",
            groupeGenerique = null,
            typegenerique = TypeGenerique.GENERIQUE
        )

        assertEquals(TypeGenerique.PRINCEPS, princeps.typegenerique)
        assertEquals(TypeGenerique.GENERIQUE, generique.typegenerique)
    }

    @Test
    fun `devrait gérer plusieurs références`() {
        val ref1 = createReferenceMock()
        val ref2 = createReferenceMock()
        val ref3 = createReferenceMock()

        val specialite = SpecialiteEntity(
            cis = 67890123L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            references = setOf(ref1, ref2, ref3),
            typegenerique = TypeGenerique.PRINCEPS
        )

        assertEquals(3, specialite.references.size)
    }

    @Test
    fun `devrait gérer plusieurs substances`() {
        val sub1 = createSubstanceMock()
        val sub2 = createSubstanceMock()

        val specialite = SpecialiteEntity(
            cis = 67890123L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            substances = setOf(sub1, sub2),
            typegenerique = TypeGenerique.PRINCEPS
        )

        assertEquals(2, specialite.substances.size)
    }

    @Test
    fun `les Sets ne devraient pas contenir de doublons`() {
        val reference = createReferenceMock()
        val substance = createSubstanceMock()

        val specialite = SpecialiteEntity(
            cis = 67890123L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            references = setOf(reference, reference, reference),
            substances = setOf(substance, substance),
            typegenerique = TypeGenerique.PRINCEPS
        )

        assertEquals(1, specialite.references.size)
        assertEquals(1, specialite.substances.size)
    }

    @Test
    fun `devrait pouvoir utiliser l'entité dans une HashMap`() {
        val specialite1 = SpecialiteEntity(
            cis = 67890123L,
            description = "Doliprane",
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )
        val specialite2 = SpecialiteEntity(
            cis = 67890123L,
            description = "Efferalgan",  // Même CIS, description différente
            formePharmaceutique = "Gélule",
            voieAdministration = "Injectable",
            titulaire = "UPSA",
            groupeGenerique = null,
            typegenerique = TypeGenerique.GENERIQUE
        )

        val map = hashMapOf<SpecialiteEntity, String>()
        map[specialite1] = "Premier"
        map[specialite2] = "Second"  // Devrait écraser car même CIS

        assertEquals(1, map.size)
        assertEquals("Second", map[specialite1])
    }

    @Test
    fun `devrait pouvoir utiliser l'entité dans un HashSet`() {
        val specialite1 = SpecialiteEntity(
            cis = 67890123L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )
        val specialite2 = SpecialiteEntity(
            cis = 67890123L,
            formePharmaceutique = "Gélule",
            voieAdministration = "Injectable",
            titulaire = "UPSA",
            groupeGenerique = null,
            typegenerique = TypeGenerique.GENERIQUE
        )
        val specialite3 = SpecialiteEntity(
            cis = 12345678L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )

        val set = hashSetOf(specialite1, specialite2, specialite3)

        assertEquals(2, set.size)  // specialite1 et specialite2 sont identiques (même CIS)
    }

    @Test
    fun `devrait accepter un titulaire vide`() {
        val specialite = SpecialiteEntity(
            cis = 67890123L,
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "",
            groupeGenerique = null,
            typegenerique = TypeGenerique.PRINCEPS
        )

        assertEquals("", specialite.titulaire)
    }
}
