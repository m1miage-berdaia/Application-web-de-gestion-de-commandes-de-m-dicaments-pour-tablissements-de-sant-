package fr.uga.miage.m1.models

import io.mockk.mockk
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName
import java.time.LocalDate

@DisplayName("Tests pour LivraisonEntity")
class LivraisonEntityTest {

    private fun createLigneCommandeMock(): LigneCommandeEntity {
        return mockk<LigneCommandeEntity>(relaxed = true)
    }

    @Test
    fun `devrait créer une instance avec tous les attributs`() {
        val date = LocalDate.of(2026, 1, 23)
        val ligne1 = createLigneCommandeMock()
        val ligne2 = createLigneCommandeMock()

        val livraison = LivraisonEntity(
            idLivraison = 1L,
            dateLivraison = date,
            lignesCommande = setOf(ligne1, ligne2)
        )

        assertEquals(1L, livraison.idLivraison)
        assertEquals(date, livraison.dateLivraison)
        assertEquals(2, livraison.lignesCommande.size)
        assertTrue(livraison.lignesCommande.contains(ligne1))
        assertTrue(livraison.lignesCommande.contains(ligne2))
    }

    @Test
    fun `devrait créer une instance avec un Set vide de lignes`() {
        val date = LocalDate.of(2026, 1, 23)

        val livraison = LivraisonEntity(
            idLivraison = 1L,
            dateLivraison = date,
            lignesCommande = emptySet()
        )

        assertEquals(1L, livraison.idLivraison)
        assertEquals(date, livraison.dateLivraison)
        assertTrue(livraison.lignesCommande.isEmpty())
    }

    @Test
    fun `devrait implémenter equals correctement`() {
        val date = LocalDate.of(2026, 1, 23)
        val ligne = createLigneCommandeMock()
        val lignes = setOf(ligne)

        val livraison1 = LivraisonEntity(1L, date, lignes)
        val livraison2 = LivraisonEntity(1L, date, lignes)

        assertEquals(livraison1, livraison2)
    }

    @Test
    fun `devrait distinguer deux livraisons avec ID différents`() {
        val date = LocalDate.of(2026, 1, 23)
        val ligne = createLigneCommandeMock()
        val lignes = setOf(ligne)

        val livraison1 = LivraisonEntity(1L, date, lignes)
        val livraison2 = LivraisonEntity(2L, date, lignes)

        assertNotEquals(livraison1, livraison2)
    }

    @Test
    fun `devrait distinguer deux livraisons avec dates différentes`() {
        val ligne = createLigneCommandeMock()
        val lignes = setOf(ligne)

        val livraison1 = LivraisonEntity(1L, LocalDate.of(2026, 1, 23), lignes)
        val livraison2 = LivraisonEntity(1L, LocalDate.of(2026, 1, 24), lignes)

        assertNotEquals(livraison1, livraison2)
    }

    @Test
    fun `devrait distinguer deux livraisons avec lignes différentes`() {
        val date = LocalDate.of(2026, 1, 23)
        val ligne1 = createLigneCommandeMock()
        val ligne2 = createLigneCommandeMock()

        val livraison1 = LivraisonEntity(1L, date, setOf(ligne1))
        val livraison2 = LivraisonEntity(1L, date, setOf(ligne2))

        assertNotEquals(livraison1, livraison2)
    }

    @Test
    fun `devrait implémenter hashCode correctement`() {
        val date = LocalDate.of(2026, 1, 23)
        val ligne = createLigneCommandeMock()
        val lignes = setOf(ligne)

        val livraison1 = LivraisonEntity(1L, date, lignes)
        val livraison2 = LivraisonEntity(1L, date, lignes)

        assertEquals(livraison1.hashCode(), livraison2.hashCode())
    }

    @Test
    fun `devrait copier avec modification de la date`() {
        val ligne = createLigneCommandeMock()
        val original = LivraisonEntity(
            idLivraison = 1L,
            dateLivraison = LocalDate.of(2026, 1, 23),
            lignesCommande = setOf(ligne)
        )

        val nouvelleDate = LocalDate.of(2026, 1, 24)
        val copie = original.copy(dateLivraison = nouvelleDate)

        assertEquals(nouvelleDate, copie.dateLivraison)
        assertEquals(LocalDate.of(2026, 1, 23), original.dateLivraison)
        assertEquals(1L, copie.idLivraison)
    }

    @Test
    fun `devrait copier avec modification de l'ID`() {
        val ligne = createLigneCommandeMock()
        val original = LivraisonEntity(
            idLivraison = 1L,
            dateLivraison = LocalDate.of(2026, 1, 23),
            lignesCommande = setOf(ligne)
        )

        val copie = original.copy(idLivraison = 2L)

        assertEquals(2L, copie.idLivraison)
        assertEquals(1L, original.idLivraison)
    }

    @Test
    fun `devrait copier avec modification des lignes de commande`() {
        val ligne1 = createLigneCommandeMock()
        val ligne2 = createLigneCommandeMock()
        val original = LivraisonEntity(
            idLivraison = 1L,
            dateLivraison = LocalDate.of(2026, 1, 23),
            lignesCommande = setOf(ligne1)
        )

        val copie = original.copy(lignesCommande = setOf(ligne1, ligne2))

        assertEquals(2, copie.lignesCommande.size)
        assertEquals(1, original.lignesCommande.size)
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val date = LocalDate.of(2026, 1, 23)
        val ligne = createLigneCommandeMock()
        val lignes = setOf(ligne)

        val livraison = LivraisonEntity(1L, date, lignes)

        val (id, dateLiv, lignesCmd) = livraison

        assertEquals(1L, id)
        assertEquals(date, dateLiv)
        assertEquals(lignes, lignesCmd)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val date = LocalDate.of(2026, 1, 23)
        val ligne = createLigneCommandeMock()

        val livraison = LivraisonEntity(1L, date, setOf(ligne))

        val toString = livraison.toString()

        assertTrue(toString.contains("idLivraison=1"))
        assertTrue(toString.contains("2026-01-23"))
    }

    @Test
    fun `devrait gérer une livraison avec date dans le passé`() {
        val datePassee = LocalDate.of(2020, 1, 1)
        val livraison = LivraisonEntity(
            idLivraison = 1L,
            dateLivraison = datePassee,
            lignesCommande = emptySet()
        )

        assertTrue(livraison.dateLivraison.isBefore(LocalDate.now()))
    }

    @Test
    fun `devrait gérer une livraison avec date dans le futur`() {
        val dateFuture = LocalDate.of(2027, 12, 31)
        val livraison = LivraisonEntity(
            idLivraison = 1L,
            dateLivraison = dateFuture,
            lignesCommande = emptySet()
        )

        assertTrue(livraison.dateLivraison.isAfter(LocalDate.now()))
    }

    @Test
    fun `devrait gérer une livraison avec date du jour`() {
        val aujourd_hui = LocalDate.now()
        val livraison = LivraisonEntity(
            idLivraison = 1L,
            dateLivraison = aujourd_hui,
            lignesCommande = emptySet()
        )

        assertEquals(aujourd_hui, livraison.dateLivraison)
    }

    @Test
    fun `le Set de lignes ne devrait pas contenir de doublons`() {
        val date = LocalDate.of(2026, 1, 23)
        val ligne = createLigneCommandeMock()

        val livraison = LivraisonEntity(
            idLivraison = 1L,
            dateLivraison = date,
            lignesCommande = setOf(ligne, ligne, ligne)
        )

        assertEquals(1, livraison.lignesCommande.size)
    }

    @Test
    fun `devrait gérer un Set avec plusieurs lignes de commande`() {
        val date = LocalDate.of(2026, 1, 23)
        val ligne1 = createLigneCommandeMock()
        val ligne2 = createLigneCommandeMock()
        val ligne3 = createLigneCommandeMock()

        val livraison = LivraisonEntity(
            idLivraison = 1L,
            dateLivraison = date,
            lignesCommande = setOf(ligne1, ligne2, ligne3)
        )

        assertEquals(3, livraison.lignesCommande.size)
    }

    @Test
    fun `devrait calculer le nombre de jours depuis la livraison`() {
        val dateLivraison = LocalDate.now().minusDays(10)
        val livraison = LivraisonEntity(
            idLivraison = 1L,
            dateLivraison = dateLivraison,
            lignesCommande = emptySet()
        )

        val joursDepuis = java.time.temporal.ChronoUnit.DAYS.between(
            livraison.dateLivraison,
            LocalDate.now()
        )

        assertEquals(10, joursDepuis)
    }

    @Test
    fun `devrait calculer le nombre de jours jusqu'à la livraison`() {
        val dateLivraison = LocalDate.now().plusDays(5)
        val livraison = LivraisonEntity(
            idLivraison = 1L,
            dateLivraison = dateLivraison,
            lignesCommande = emptySet()
        )

        val joursRestants = java.time.temporal.ChronoUnit.DAYS.between(
            LocalDate.now(),
            livraison.dateLivraison
        )

        assertEquals(5, joursRestants)
    }

    @Test
    fun `devrait vérifier si la livraison est déjà effectuée`() {
        val datePassee = LocalDate.now().minusDays(1)
        val livraison = LivraisonEntity(
            idLivraison = 1L,
            dateLivraison = datePassee,
            lignesCommande = emptySet()
        )

        assertTrue(livraison.dateLivraison.isBefore(LocalDate.now()))
    }

    @Test
    fun `devrait vérifier si la livraison est prévue`() {
        val dateFuture = LocalDate.now().plusDays(1)
        val livraison = LivraisonEntity(
            idLivraison = 1L,
            dateLivraison = dateFuture,
            lignesCommande = emptySet()
        )

        assertTrue(livraison.dateLivraison.isAfter(LocalDate.now()))
    }

    @Test
    fun `devrait pouvoir utiliser l'entité dans un HashSet`() {
        val date = LocalDate.of(2026, 1, 23)
        val ligne = createLigneCommandeMock()
        val lignes = setOf(ligne)

        val livraison1 = LivraisonEntity(1L, date, lignes)
        val livraison2 = LivraisonEntity(1L, date, lignes)
        val livraison3 = LivraisonEntity(2L, date, lignes)

        val set = hashSetOf(livraison1, livraison2, livraison3)

        assertEquals(2, set.size)  // livraison1 et livraison2 sont identiques
    }

    @Test
    fun `devrait pouvoir utiliser l'entité dans une HashMap`() {
        val date = LocalDate.of(2026, 1, 23)
        val ligne = createLigneCommandeMock()
        val lignes = setOf(ligne)

        val livraison1 = LivraisonEntity(1L, date, lignes)
        val livraison2 = LivraisonEntity(1L, date, lignes)

        val map = hashMapOf<LivraisonEntity, String>()
        map[livraison1] = "Premier"
        map[livraison2] = "Second"  // Devrait écraser

        assertEquals(1, map.size)
        assertEquals("Second", map[livraison1])
    }

    @Test
    fun `devrait gérer une livraison le premier jour de l'année`() {
        val date = LocalDate.of(2026, 1, 1)
        val livraison = LivraisonEntity(
            idLivraison = 1L,
            dateLivraison = date,
            lignesCommande = emptySet()
        )

        assertEquals(1, livraison.dateLivraison.dayOfMonth)
        assertEquals(1, livraison.dateLivraison.monthValue)
    }

    @Test
    fun `devrait gérer une livraison le dernier jour de l'année`() {
        val date = LocalDate.of(2026, 12, 31)
        val livraison = LivraisonEntity(
            idLivraison = 1L,
            dateLivraison = date,
            lignesCommande = emptySet()
        )

        assertEquals(31, livraison.dateLivraison.dayOfMonth)
        assertEquals(12, livraison.dateLivraison.monthValue)
    }

    @Test
    fun `devrait vérifier si la livraison contient une ligne spécifique`() {
        val date = LocalDate.of(2026, 1, 23)
        val ligneRecherchee = createLigneCommandeMock()
        val autreLigne = createLigneCommandeMock()

        val livraison = LivraisonEntity(
            idLivraison = 1L,
            dateLivraison = date,
            lignesCommande = setOf(ligneRecherchee, autreLigne)
        )

        assertTrue(livraison.lignesCommande.contains(ligneRecherchee))
    }
}
