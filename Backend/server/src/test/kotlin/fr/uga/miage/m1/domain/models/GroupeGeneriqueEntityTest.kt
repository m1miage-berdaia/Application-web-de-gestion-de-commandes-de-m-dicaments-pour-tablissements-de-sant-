package fr.uga.miage.m1.models

import io.mockk.mockk
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour GroupeGeneriqueEntity")
class GroupeGeneriqueEntityTest {

    private fun createSpecialiteMock(): SpecialiteEntity {
        return mockk<SpecialiteEntity>(relaxed = true)
    }

    @Test
    fun `devrait créer une instance avec libellé et sans spécialités`() {
        val groupe = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol"
        )

        assertEquals(1L, groupe.idGroupe)
        assertEquals("Paracétamol", groupe.libelleGroupe)
        assertTrue(groupe.specialites.isEmpty())
    }

    @Test
    fun `devrait créer une instance avec libellé null`() {
        val groupe = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = null
        )

        assertEquals(1L, groupe.idGroupe)
        assertNull(groupe.libelleGroupe)
        assertTrue(groupe.specialites.isEmpty())
    }

    @Test
    fun `devrait créer une instance avec des spécialités`() {
        val specialite1 = createSpecialiteMock()
        val specialite2 = createSpecialiteMock()
        val specialites = setOf(specialite1, specialite2)

        val groupe = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol",
            specialites = specialites
        )

        assertEquals(1L, groupe.idGroupe)
        assertEquals(2, groupe.specialites.size)
        assertTrue(groupe.specialites.contains(specialite1))
        assertTrue(groupe.specialites.contains(specialite2))
    }

    @Test
    fun `equals devrait être basé uniquement sur l'ID`() {
        val groupe1 = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol"
        )
        val groupe2 = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Ibuprofène"
        )

        assertEquals(groupe1, groupe2)
    }

    @Test
    fun `equals devrait distinguer deux groupes avec ID différents`() {
        val groupe1 = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol"
        )
        val groupe2 = GroupeGeneriqueEntity(
            idGroupe = 2L,
            libelleGroupe = "Paracétamol"
        )

        assertNotEquals(groupe1, groupe2)
    }

    @Test
    fun `equals devrait retourner true pour la même instance`() {
        val groupe = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol"
        )

        assertEquals(groupe, groupe)
    }

    @Test
    fun `equals devrait retourner false pour null`() {
        val groupe = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol"
        )

        assertNotEquals(groupe, null)
    }

    @Test
    fun `equals devrait retourner false pour un objet d'un autre type`() {
        val groupe = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol"
        )

        assertNotEquals(groupe, "String")
    }

    @Test
    fun `hashCode devrait être basé uniquement sur l'ID`() {
        val groupe1 = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol"
        )
        val groupe2 = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Ibuprofène"
        )

        assertEquals(groupe1.hashCode(), groupe2.hashCode())
    }

    @Test
    fun `hashCode devrait être différent pour des ID différents`() {
        val groupe1 = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol"
        )
        val groupe2 = GroupeGeneriqueEntity(
            idGroupe = 2L,
            libelleGroupe = "Paracétamol"
        )

        assertNotEquals(groupe1.hashCode(), groupe2.hashCode())
    }

    @Test
    fun `devrait copier avec modification du libellé`() {
        val original = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol"
        )

        val copie = original.copy(libelleGroupe = "Ibuprofène")

        assertEquals(1L, copie.idGroupe)
        assertEquals("Ibuprofène", copie.libelleGroupe)
        assertEquals("Paracétamol", original.libelleGroupe)
    }

    @Test
    fun `devrait copier avec ajout de spécialités`() {
        val original = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol"
        )

        val specialite = createSpecialiteMock()
        val copie = original.copy(specialites = setOf(specialite))

        assertEquals(1, copie.specialites.size)
        assertTrue(original.specialites.isEmpty())
    }

    @Test
    fun `devrait copier avec passage du libellé à null`() {
        val original = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol"
        )

        val copie = original.copy(libelleGroupe = null)

        assertNull(copie.libelleGroupe)
        assertNotNull(original.libelleGroupe)
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val specialite = createSpecialiteMock()
        val groupe = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol",
            specialites = setOf(specialite)
        )

        val (id, libelle, specialites) = groupe

        assertEquals(1L, id)
        assertEquals("Paracétamol", libelle)
        assertEquals(1, specialites.size)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val groupe = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol"
        )

        val toString = groupe.toString()

        assertTrue(toString.contains("idGroupe=1"))
        assertTrue(toString.contains("libelleGroupe=Paracétamol"))
    }

    @Test
    fun `devrait accepter un libellé vide`() {
        val groupe = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = ""
        )

        assertEquals("", groupe.libelleGroupe)
    }

    @Test
    fun `devrait accepter un libellé long jusqu'à 1000 caractères`() {
        val libelleLong = "A".repeat(1000)
        val groupe = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = libelleLong
        )

        assertEquals(1000, groupe.libelleGroupe?.length)
        assertEquals(libelleLong, groupe.libelleGroupe)
    }

    @Test
    fun `devrait gérer un Set vide de spécialités par défaut`() {
        val groupe = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol"
        )

        assertNotNull(groupe.specialites)
        assertTrue(groupe.specialites.isEmpty())
        assertEquals(0, groupe.specialites.size)
    }

    @Test
    fun `devrait gérer un Set avec plusieurs spécialités`() {
        val specialite1 = createSpecialiteMock()
        val specialite2 = createSpecialiteMock()
        val specialite3 = createSpecialiteMock()

        val groupe = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol",
            specialites = setOf(specialite1, specialite2, specialite3)
        )

        assertEquals(3, groupe.specialites.size)
    }

    @Test
    fun `le Set de spécialités ne devrait pas contenir de doublons`() {
        val specialite = createSpecialiteMock()

        val groupe = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol",
            specialites = setOf(specialite, specialite, specialite)
        )

        assertEquals(1, groupe.specialites.size)
    }

    @Test
    fun `devrait pouvoir utiliser l'entité dans une HashMap basée sur equals et hashCode`() {
        val groupe1 = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol"
        )
        val groupe2 = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Ibuprofène"
        )

        val map = hashMapOf<GroupeGeneriqueEntity, String>()
        map[groupe1] = "Premier"
        map[groupe2] = "Second"

        assertEquals(1, map.size)
        assertEquals("Second", map[groupe1])
    }

    @Test
    fun `devrait pouvoir utiliser l'entité dans un HashSet`() {
        val groupe1 = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Paracétamol"
        )
        val groupe2 = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = "Ibuprofène"  // Même ID
        )
        val groupe3 = GroupeGeneriqueEntity(
            idGroupe = 2L,
            libelleGroupe = "Paracétamol"
        )

        val set = hashSetOf(groupe1, groupe2, groupe3)

        assertEquals(2, set.size)
    }

    @Test
    fun `devrait gérer un libellé avec caractères spéciaux`() {
        val libelleSpecial = "Paracétamol 500mg - Générique (DCI) à usage pédiatrique"
        val groupe = GroupeGeneriqueEntity(
            idGroupe = 1L,
            libelleGroupe = libelleSpecial
        )

        assertEquals(libelleSpecial, groupe.libelleGroupe)
    }
}
