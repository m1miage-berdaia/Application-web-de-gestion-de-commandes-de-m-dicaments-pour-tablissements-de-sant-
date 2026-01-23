package fr.uga.miage.m1.domain.models

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour GroupeGeneriqueDetail")
class GroupeGeneriqueDetailTest {

    @Test
    fun `devrait créer une instance avec libellé non null`() {
        val groupe = GroupeGeneriqueDetail(
            idGroupe = 1L,
            libelleGroupe = "Antalgiques"
        )

        assertEquals(1L, groupe.idGroupe)
        assertEquals("Antalgiques", groupe.libelleGroupe)
    }

    @Test
    fun `devrait créer une instance avec libellé null`() {
        val groupe = GroupeGeneriqueDetail(
            idGroupe = 1L,
            libelleGroupe = null
        )

        assertEquals(1L, groupe.idGroupe)
        assertNull(groupe.libelleGroupe)
    }

    @Test
    fun `devrait implémenter equals correctement`() {
        val groupe1 = GroupeGeneriqueDetail(1L, "Antalgiques")
        val groupe2 = GroupeGeneriqueDetail(1L, "Antalgiques")

        assertEquals(groupe1, groupe2)
    }

    @Test
    fun `devrait distinguer deux groupes avec ID différents`() {
        val groupe1 = GroupeGeneriqueDetail(1L, "Antalgiques")
        val groupe2 = GroupeGeneriqueDetail(2L, "Antalgiques")

        assertNotEquals(groupe1, groupe2)
    }

    @Test
    fun `devrait distinguer deux groupes avec libellé différent`() {
        val groupe1 = GroupeGeneriqueDetail(1L, "Antalgiques")
        val groupe2 = GroupeGeneriqueDetail(1L, "Anti-inflammatoires")

        assertNotEquals(groupe1, groupe2)
    }

    @Test
    fun `devrait distinguer un groupe avec libellé null d'un avec libellé non null`() {
        val groupe1 = GroupeGeneriqueDetail(1L, "Antalgiques")
        val groupe2 = GroupeGeneriqueDetail(1L, null)

        assertNotEquals(groupe1, groupe2)
    }

    @Test
    fun `devrait être égaux si les deux ont libellé null`() {
        val groupe1 = GroupeGeneriqueDetail(1L, null)
        val groupe2 = GroupeGeneriqueDetail(1L, null)

        assertEquals(groupe1, groupe2)
    }

    @Test
    fun `devrait implémenter hashCode correctement`() {
        val groupe1 = GroupeGeneriqueDetail(1L, "Antalgiques")
        val groupe2 = GroupeGeneriqueDetail(1L, "Antalgiques")

        assertEquals(groupe1.hashCode(), groupe2.hashCode())
    }

    @Test
    fun `devrait copier avec modification du libellé`() {
        val original = GroupeGeneriqueDetail(1L, "Antalgiques")
        val copie = original.copy(libelleGroupe = "Anti-inflammatoires")

        assertEquals(1L, copie.idGroupe)
        assertEquals("Anti-inflammatoires", copie.libelleGroupe)
        assertEquals("Antalgiques", original.libelleGroupe)
    }

    @Test
    fun `devrait copier avec modification de l'ID`() {
        val original = GroupeGeneriqueDetail(1L, "Antalgiques")
        val copie = original.copy(idGroupe = 2L)

        assertEquals(2L, copie.idGroupe)
        assertEquals("Antalgiques", copie.libelleGroupe)
        assertEquals(1L, original.idGroupe)
    }

    @Test
    fun `devrait copier et passer le libellé à null`() {
        val original = GroupeGeneriqueDetail(1L, "Antalgiques")
        val copie = original.copy(libelleGroupe = null)

        assertEquals(1L, copie.idGroupe)
        assertNull(copie.libelleGroupe)
        assertNotNull(original.libelleGroupe)
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val groupe = GroupeGeneriqueDetail(1L, "Antalgiques")

        val (idGroupe, libelleGroupe) = groupe

        assertEquals(1L, idGroupe)
        assertEquals("Antalgiques", libelleGroupe)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val groupe = GroupeGeneriqueDetail(1L, "Antalgiques")
        val toString = groupe.toString()

        assertTrue(toString.contains("idGroupe=1"))
        assertTrue(toString.contains("libelleGroupe=Antalgiques"))
    }

    @Test
    fun `devrait générer un toString avec null`() {
        val groupe = GroupeGeneriqueDetail(1L, null)
        val toString = groupe.toString()

        assertTrue(toString.contains("idGroupe=1"))
        assertTrue(toString.contains("libelleGroupe=null"))
    }

    @Test
    fun `devrait accepter un libellé vide`() {
        val groupe = GroupeGeneriqueDetail(1L, "")

        assertEquals(1L, groupe.idGroupe)
        assertEquals("", groupe.libelleGroupe)
    }
}
