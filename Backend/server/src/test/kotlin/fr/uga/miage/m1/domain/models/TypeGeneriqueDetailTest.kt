package fr.uga.miage.m1.domain.models

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour TypeGeneriqueDetail")
class TypeGeneriqueDetailTest {

    @Test
    fun `devrait créer une instance avec tous les attributs non null`() {
        val typeGenerique = TypeGeneriqueDetail(
            idTypeGenerique = 1,
            libelleGroupe = "Groupe Paracétamol",
            numeroGroupe = "G001"
        )

        assertEquals(1, typeGenerique.idTypeGenerique)
        assertEquals("Groupe Paracétamol", typeGenerique.libelleGroupe)
        assertEquals("G001", typeGenerique.numeroGroupe)
    }

    @Test
    fun `devrait créer une instance avec libelleGroupe null`() {
        val typeGenerique = TypeGeneriqueDetail(
            idTypeGenerique = 1,
            libelleGroupe = null,
            numeroGroupe = "G001"
        )

        assertEquals(1, typeGenerique.idTypeGenerique)
        assertNull(typeGenerique.libelleGroupe)
        assertEquals("G001", typeGenerique.numeroGroupe)
    }

    @Test
    fun `devrait créer une instance avec numeroGroupe null`() {
        val typeGenerique = TypeGeneriqueDetail(
            idTypeGenerique = 1,
            libelleGroupe = "Groupe Paracétamol",
            numeroGroupe = null
        )

        assertEquals(1, typeGenerique.idTypeGenerique)
        assertEquals("Groupe Paracétamol", typeGenerique.libelleGroupe)
        assertNull(typeGenerique.numeroGroupe)
    }

    @Test
    fun `devrait créer une instance avec libelleGroupe et numeroGroupe null`() {
        val typeGenerique = TypeGeneriqueDetail(
            idTypeGenerique = 1,
            libelleGroupe = null,
            numeroGroupe = null
        )

        assertEquals(1, typeGenerique.idTypeGenerique)
        assertNull(typeGenerique.libelleGroupe)
        assertNull(typeGenerique.numeroGroupe)
    }

    @Test
    fun `devrait implémenter equals correctement`() {
        val typeGenerique1 = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")
        val typeGenerique2 = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")

        assertEquals(typeGenerique1, typeGenerique2)
    }

    @Test
    fun `devrait distinguer deux types avec ID différents`() {
        val typeGenerique1 = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")
        val typeGenerique2 = TypeGeneriqueDetail(2, "Groupe Paracétamol", "G001")

        assertNotEquals(typeGenerique1, typeGenerique2)
    }

    @Test
    fun `devrait distinguer deux types avec libellés différents`() {
        val typeGenerique1 = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")
        val typeGenerique2 = TypeGeneriqueDetail(1, "Groupe Ibuprofène", "G001")

        assertNotEquals(typeGenerique1, typeGenerique2)
    }

    @Test
    fun `devrait distinguer deux types avec numéros différents`() {
        val typeGenerique1 = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")
        val typeGenerique2 = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G002")

        assertNotEquals(typeGenerique1, typeGenerique2)
    }

    @Test
    fun `devrait distinguer null et non-null pour libelleGroupe`() {
        val typeGenerique1 = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")
        val typeGenerique2 = TypeGeneriqueDetail(1, null, "G001")

        assertNotEquals(typeGenerique1, typeGenerique2)
    }

    @Test
    fun `devrait distinguer null et non-null pour numeroGroupe`() {
        val typeGenerique1 = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")
        val typeGenerique2 = TypeGeneriqueDetail(1, "Groupe Paracétamol", null)

        assertNotEquals(typeGenerique1, typeGenerique2)
    }

    @Test
    fun `devrait implémenter hashCode correctement`() {
        val typeGenerique1 = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")
        val typeGenerique2 = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")

        assertEquals(typeGenerique1.hashCode(), typeGenerique2.hashCode())
    }

    @Test
    fun `devrait copier avec modification du libellé`() {
        val original = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")
        val copie = original.copy(libelleGroupe = "Groupe Ibuprofène")

        assertEquals("Groupe Ibuprofène", copie.libelleGroupe)
        assertEquals("Groupe Paracétamol", original.libelleGroupe)
        assertEquals(original.idTypeGenerique, copie.idTypeGenerique)
        assertEquals(original.numeroGroupe, copie.numeroGroupe)
    }

    @Test
    fun `devrait copier avec modification du numéro de groupe`() {
        val original = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")
        val copie = original.copy(numeroGroupe = "G002")

        assertEquals("G002", copie.numeroGroupe)
        assertEquals("G001", original.numeroGroupe)
    }

    @Test
    fun `devrait copier avec modification de l'ID`() {
        val original = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")
        val copie = original.copy(idTypeGenerique = 2)

        assertEquals(2, copie.idTypeGenerique)
        assertEquals(1, original.idTypeGenerique)
    }

    @Test
    fun `devrait copier avec passage de libelleGroupe à null`() {
        val original = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")
        val copie = original.copy(libelleGroupe = null)

        assertNull(copie.libelleGroupe)
        assertNotNull(original.libelleGroupe)
    }

    @Test
    fun `devrait copier avec passage de numeroGroupe à null`() {
        val original = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")
        val copie = original.copy(numeroGroupe = null)

        assertNull(copie.numeroGroupe)
        assertNotNull(original.numeroGroupe)
    }

    @Test
    fun `devrait copier avec ajout de libelleGroupe`() {
        val original = TypeGeneriqueDetail(1, null, "G001")
        val copie = original.copy(libelleGroupe = "Groupe Paracétamol")

        assertNotNull(copie.libelleGroupe)
        assertNull(original.libelleGroupe)
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val typeGenerique = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")

        val (id, libelle, numero) = typeGenerique

        assertEquals(1, id)
        assertEquals("Groupe Paracétamol", libelle)
        assertEquals("G001", numero)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val typeGenerique = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")
        val toString = typeGenerique.toString()

        assertTrue(toString.contains("idTypeGenerique=1"))
        assertTrue(toString.contains("libelleGroupe=Groupe Paracétamol"))
        assertTrue(toString.contains("numeroGroupe=G001"))
    }

    @Test
    fun `devrait générer un toString avec valeurs null`() {
        val typeGenerique = TypeGeneriqueDetail(1, null, null)
        val toString = typeGenerique.toString()

        assertTrue(toString.contains("idTypeGenerique=1"))
        assertTrue(toString.contains("libelleGroupe=null"))
        assertTrue(toString.contains("numeroGroupe=null"))
    }

    @Test
    fun `devrait accepter un ID à zéro`() {
        val typeGenerique = TypeGeneriqueDetail(0, "Groupe", "G000")

        assertEquals(0, typeGenerique.idTypeGenerique)
    }

    @Test
    fun `devrait accepter un ID négatif`() {
        val typeGenerique = TypeGeneriqueDetail(-1, "Groupe", "G000")

        assertEquals(-1, typeGenerique.idTypeGenerique)
    }

    @Test
    fun `devrait accepter un libellé vide`() {
        val typeGenerique = TypeGeneriqueDetail(1, "", "G001")

        assertEquals("", typeGenerique.libelleGroupe)
    }

    @Test
    fun `devrait accepter un numéro vide`() {
        val typeGenerique = TypeGeneriqueDetail(1, "Groupe Paracétamol", "")

        assertEquals("", typeGenerique.numeroGroupe)
    }

    @Test
    fun `devrait accepter un libellé long`() {
        val libelleLong = "Groupe générique de médicaments à base de Paracétamol 1000mg"
        val typeGenerique = TypeGeneriqueDetail(1, libelleLong, "G001")

        assertEquals(libelleLong, typeGenerique.libelleGroupe)
    }

    @Test
    fun `devrait gérer différents formats de numéro de groupe`() {
        val formats = listOf("G001", "GRP-001", "001", "PARA-001")

        formats.forEach { format ->
            val typeGenerique = TypeGeneriqueDetail(1, "Groupe", format)
            assertEquals(format, typeGenerique.numeroGroupe)
        }
    }

    @Test
    fun `devrait pouvoir utiliser l'objet dans un HashSet`() {
        val type1 = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")
        val type2 = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")
        val type3 = TypeGeneriqueDetail(2, "Groupe Ibuprofène", "G002")

        val set = hashSetOf(type1, type2, type3)

        assertEquals(2, set.size)
        assertTrue(set.contains(type1))
        assertTrue(set.contains(type3))
    }

    @Test
    fun `devrait pouvoir utiliser l'objet dans une HashMap`() {
        val type1 = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")
        val type2 = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")

        val map = hashMapOf<TypeGeneriqueDetail, String>()
        map[type1] = "Premier"
        map[type2] = "Second"

        assertEquals(1, map.size)
        assertEquals("Second", map[type1])
    }

    @Test
    fun `equals devrait retourner true pour la même instance`() {
        val typeGenerique = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")

        assertEquals(typeGenerique, typeGenerique)
    }

    @Test
    fun `equals devrait retourner false pour null`() {
        val typeGenerique = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")

        assertNotEquals(typeGenerique, null)
    }

    @Test
    fun `equals devrait retourner false pour un objet d'un autre type`() {
        val typeGenerique = TypeGeneriqueDetail(1, "Groupe Paracétamol", "G001")

        assertNotEquals(typeGenerique, "String")
        assertNotEquals(typeGenerique, 1)
    }

    @Test
    fun `devrait gérer un accès sécurisé au libellé avec Elvis operator`() {
        val typeGenerique = TypeGeneriqueDetail(1, null, "G001")

        val libelle = typeGenerique.libelleGroupe ?: "Libellé non spécifié"

        assertEquals("Libellé non spécifié", libelle)
    }

    @Test
    fun `devrait gérer un accès sécurisé au numéro avec Elvis operator`() {
        val typeGenerique = TypeGeneriqueDetail(1, "Groupe Paracétamol", null)

        val numero = typeGenerique.numeroGroupe ?: "N/A"

        assertEquals("N/A", numero)
    }

    @Test
    fun `devrait pouvoir trier par ID`() {
        val types = listOf(
            TypeGeneriqueDetail(3, "Groupe C", "G003"),
            TypeGeneriqueDetail(1, "Groupe A", "G001"),
            TypeGeneriqueDetail(2, "Groupe B", "G002")
        )

        val triesParId = types.sortedBy { it.idTypeGenerique }

        assertEquals(1, triesParId[0].idTypeGenerique)
        assertEquals(2, triesParId[1].idTypeGenerique)
        assertEquals(3, triesParId[2].idTypeGenerique)
    }

    @Test
    fun `devrait pouvoir filtrer par libellé non null`() {
        val types = listOf(
            TypeGeneriqueDetail(1, "Groupe A", "G001"),
            TypeGeneriqueDetail(2, null, "G002"),
            TypeGeneriqueDetail(3, "Groupe C", "G003")
        )

        val avecLibelle = types.filter { it.libelleGroupe != null }

        assertEquals(2, avecLibelle.size)
    }

    @Test
    fun `devrait pouvoir filtrer par numéro de groupe`() {
        val types = listOf(
            TypeGeneriqueDetail(1, "Groupe A", "G001"),
            TypeGeneriqueDetail(2, "Groupe B", "G002"),
            TypeGeneriqueDetail(3, "Groupe C", "G001")
        )

        val groupeG001 = types.filter { it.numeroGroupe == "G001" }

        assertEquals(2, groupeG001.size)
    }

    @Test
    fun `devrait pouvoir créer une map par ID`() {
        val types = listOf(
            TypeGeneriqueDetail(1, "Groupe A", "G001"),
            TypeGeneriqueDetail(2, "Groupe B", "G002"),
            TypeGeneriqueDetail(3, "Groupe C", "G003")
        )

        val mapParId = types.associateBy { it.idTypeGenerique }

        assertEquals(3, mapParId.size)
        assertEquals("Groupe A", mapParId[1]?.libelleGroupe)
        assertEquals("Groupe B", mapParId[2]?.libelleGroupe)
    }

    @Test
    fun `devrait vérifier si le libellé contient un mot-clé`() {
        val typeGenerique = TypeGeneriqueDetail(1, "Groupe Paracétamol 1000mg", "G001")

        assertTrue(typeGenerique.libelleGroupe?.contains("Paracétamol") == true)
        assertFalse(typeGenerique.libelleGroupe?.contains("Ibuprofène") == true)
    }

    @Test
    fun `devrait gérer la comparaison avec safe call pour valeurs nullables`() {
        val type1 = TypeGeneriqueDetail(1, "Groupe A", null)
        val type2 = TypeGeneriqueDetail(2, null, "G001")

        assertNull(type1.numeroGroupe)
        assertNull(type2.libelleGroupe)
        assertNotNull(type1.libelleGroupe)
        assertNotNull(type2.numeroGroupe)
    }
}
