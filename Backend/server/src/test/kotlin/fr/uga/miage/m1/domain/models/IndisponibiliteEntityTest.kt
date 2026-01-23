package fr.uga.miage.m1.models

import fr.uga.miage.m1.models.enums.StatutIndisponibilite
import io.mockk.mockk
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName
import java.time.LocalDate

@DisplayName("Tests pour IndisponibiliteEntity")
class IndisponibiliteEntityTest {

    private fun createSpecialiteMock(): SpecialiteEntity {
        return mockk<SpecialiteEntity>(relaxed = true)
    }

    @Test
    fun `devrait créer une instance avec tous les attributs`() {
        val specialite = createSpecialiteMock()
        val dateDebut = LocalDate.of(2026, 1, 1)
        val dateFin = LocalDate.of(2026, 12, 31)

        val indispo = IndisponibiliteEntity(
            idIndisponibilite = 1L,
            dateDebut = dateDebut,
            dateFin = dateFin,
            statut = StatutIndisponibilite.RUPTURE_DE_STOCK,
            specialite = specialite
        )

        assertEquals(1L, indispo.idIndisponibilite)
        assertEquals(dateDebut, indispo.dateDebut)
        assertEquals(dateFin, indispo.dateFin)
        assertEquals(StatutIndisponibilite.RUPTURE_DE_STOCK, indispo.statut)
        assertEquals(specialite, indispo.specialite)
    }

    @Test
    fun `devrait permettre de modifier le statut`() {
        val specialite = createSpecialiteMock()
        val indispo = IndisponibiliteEntity(
            idIndisponibilite = 1L,
            dateDebut = LocalDate.now(),
            dateFin = LocalDate.now().plusMonths(1),
            statut = StatutIndisponibilite.RUPTURE_DE_STOCK,
            specialite = specialite
        )

        indispo.statut = StatutIndisponibilite.REMISE_A_DISPOSITION

        assertEquals(StatutIndisponibilite.REMISE_A_DISPOSITION, indispo.statut)
    }

    @Test
    fun `devrait implémenter equals correctement`() {
        val specialite = createSpecialiteMock()
        val dateDebut = LocalDate.of(2026, 1, 1)
        val dateFin = LocalDate.of(2026, 12, 31)

        val indispo1 = IndisponibiliteEntity(
            1L, dateDebut, dateFin,
            StatutIndisponibilite.RUPTURE_DE_STOCK, specialite
        )
        val indispo2 = IndisponibiliteEntity(
            1L, dateDebut, dateFin,
            StatutIndisponibilite.RUPTURE_DE_STOCK, specialite
        )

        assertEquals(indispo1, indispo2)
    }

    @Test
    fun `devrait distinguer deux indisponibilités avec ID différents`() {
        val specialite = createSpecialiteMock()
        val dateDebut = LocalDate.of(2026, 1, 1)
        val dateFin = LocalDate.of(2026, 12, 31)

        val indispo1 = IndisponibiliteEntity(
            1L, dateDebut, dateFin,
            StatutIndisponibilite.RUPTURE_DE_STOCK, specialite
        )
        val indispo2 = IndisponibiliteEntity(
            2L, dateDebut, dateFin,
            StatutIndisponibilite.RUPTURE_DE_STOCK, specialite
        )

        assertNotEquals(indispo1, indispo2)
    }

    @Test
    fun `devrait distinguer deux indisponibilités avec dates différentes`() {
        val specialite = createSpecialiteMock()

        val indispo1 = IndisponibiliteEntity(
            1L,
            LocalDate.of(2026, 1, 1),
            LocalDate.of(2026, 12, 31),
            StatutIndisponibilite.RUPTURE_DE_STOCK,
            specialite
        )
        val indispo2 = IndisponibiliteEntity(
            1L,
            LocalDate.of(2026, 2, 1),
            LocalDate.of(2026, 12, 31),
            StatutIndisponibilite.RUPTURE_DE_STOCK,
            specialite
        )

        assertNotEquals(indispo1, indispo2)
    }

    @Test
    fun `devrait distinguer deux indisponibilités avec statut différent`() {
        val specialite = createSpecialiteMock()
        val dateDebut = LocalDate.of(2026, 1, 1)
        val dateFin = LocalDate.of(2026, 12, 31)

        val indispo1 = IndisponibiliteEntity(
            1L, dateDebut, dateFin,
            StatutIndisponibilite.RUPTURE_DE_STOCK, specialite
        )
        val indispo2 = IndisponibiliteEntity(
            1L, dateDebut, dateFin,
            StatutIndisponibilite.TENSION_APPROVISIONNEMENT, specialite
        )

        assertNotEquals(indispo1, indispo2)
    }

    @Test
    fun `devrait implémenter hashCode correctement`() {
        val specialite = createSpecialiteMock()
        val dateDebut = LocalDate.of(2026, 1, 1)
        val dateFin = LocalDate.of(2026, 12, 31)

        val indispo1 = IndisponibiliteEntity(
            1L, dateDebut, dateFin,
            StatutIndisponibilite.RUPTURE_DE_STOCK, specialite
        )
        val indispo2 = IndisponibiliteEntity(
            1L, dateDebut, dateFin,
            StatutIndisponibilite.RUPTURE_DE_STOCK, specialite
        )

        assertEquals(indispo1.hashCode(), indispo2.hashCode())
    }

    @Test
    fun `devrait copier avec modification du statut`() {
        val specialite = createSpecialiteMock()
        val original = IndisponibiliteEntity(
            1L,
            LocalDate.of(2026, 1, 1),
            LocalDate.of(2026, 12, 31),
            StatutIndisponibilite.RUPTURE_DE_STOCK,
            specialite
        )

        val copie = original.copy(statut = StatutIndisponibilite.REMISE_A_DISPOSITION)

        assertEquals(StatutIndisponibilite.REMISE_A_DISPOSITION, copie.statut)
        assertEquals(StatutIndisponibilite.RUPTURE_DE_STOCK, original.statut)
    }

    @Test
    fun `devrait copier avec modification des dates`() {
        val specialite = createSpecialiteMock()
        val original = IndisponibiliteEntity(
            1L,
            LocalDate.of(2026, 1, 1),
            LocalDate.of(2026, 12, 31),
            StatutIndisponibilite.RUPTURE_DE_STOCK,
            specialite
        )

        val nouvelleDateDebut = LocalDate.of(2026, 2, 1)
        val copie = original.copy(dateDebut = nouvelleDateDebut)

        assertEquals(nouvelleDateDebut, copie.dateDebut)
        assertEquals(LocalDate.of(2026, 1, 1), original.dateDebut)
    }

    @Test
    fun `devrait permettre la destructuration`() {
        val specialite = createSpecialiteMock()
        val dateDebut = LocalDate.of(2026, 1, 1)
        val dateFin = LocalDate.of(2026, 12, 31)

        val indispo = IndisponibiliteEntity(
            1L, dateDebut, dateFin,
            StatutIndisponibilite.RUPTURE_DE_STOCK, specialite
        )

        val (id, debut, fin, statut, spec) = indispo

        assertEquals(1L, id)
        assertEquals(dateDebut, debut)
        assertEquals(dateFin, fin)
        assertEquals(StatutIndisponibilite.RUPTURE_DE_STOCK, statut)
        assertEquals(specialite, spec)
    }

    @Test
    fun `devrait générer un toString lisible`() {
        val specialite = createSpecialiteMock()
        val indispo = IndisponibiliteEntity(
            1L,
            LocalDate.of(2026, 1, 1),
            LocalDate.of(2026, 12, 31),
            StatutIndisponibilite.RUPTURE_DE_STOCK,
            specialite
        )

        val toString = indispo.toString()

        assertTrue(toString.contains("idIndisponibilite=1"))
        assertTrue(toString.contains("2026-01-01"))
        assertTrue(toString.contains("2026-12-31"))
    }

    @Test
    fun `devrait gérer le statut NULL`() {
        val specialite = createSpecialiteMock()
        val indispo = IndisponibiliteEntity(
            1L,
            LocalDate.of(2026, 1, 1),
            LocalDate.of(2026, 12, 31),
            StatutIndisponibilite.NULL,
            specialite
        )

        assertEquals(StatutIndisponibilite.NULL, indispo.statut)
    }

    @Test
    fun `devrait gérer le statut RUPTURE_DE_STOCK`() {
        val specialite = createSpecialiteMock()
        val indispo = IndisponibiliteEntity(
            1L,
            LocalDate.of(2026, 1, 1),
            LocalDate.of(2026, 12, 31),
            StatutIndisponibilite.RUPTURE_DE_STOCK,
            specialite
        )

        assertEquals(StatutIndisponibilite.RUPTURE_DE_STOCK, indispo.statut)
    }

    @Test
    fun `devrait gérer le statut TENSION_APPROVISIONNEMENT`() {
        val specialite = createSpecialiteMock()
        val indispo = IndisponibiliteEntity(
            1L,
            LocalDate.of(2026, 1, 1),
            LocalDate.of(2026, 12, 31),
            StatutIndisponibilite.TENSION_APPROVISIONNEMENT,
            specialite
        )

        assertEquals(StatutIndisponibilite.TENSION_APPROVISIONNEMENT, indispo.statut)
    }

    @Test
    fun `devrait gérer le statut ARRET_COMMERCIALISATION`() {
        val specialite = createSpecialiteMock()
        val indispo = IndisponibiliteEntity(
            1L,
            LocalDate.of(2026, 1, 1),
            LocalDate.of(2026, 12, 31),
            StatutIndisponibilite.ARRET_COMMERCIALISATION,
            specialite
        )

        assertEquals(StatutIndisponibilite.ARRET_COMMERCIALISATION, indispo.statut)
    }

    @Test
    fun `devrait gérer le statut REMISE_A_DISPOSITION`() {
        val specialite = createSpecialiteMock()
        val indispo = IndisponibiliteEntity(
            1L,
            LocalDate.of(2026, 1, 1),
            LocalDate.of(2026, 12, 31),
            StatutIndisponibilite.REMISE_A_DISPOSITION,
            specialite
        )

        assertEquals(StatutIndisponibilite.REMISE_A_DISPOSITION, indispo.statut)
    }

    @Test
    fun `devrait permettre la transition de RUPTURE_DE_STOCK vers REMISE_A_DISPOSITION`() {
        val specialite = createSpecialiteMock()
        val indispo = IndisponibiliteEntity(
            1L,
            LocalDate.of(2026, 1, 1),
            LocalDate.of(2026, 12, 31),
            StatutIndisponibilite.RUPTURE_DE_STOCK,
            specialite
        )

        indispo.statut = StatutIndisponibilite.REMISE_A_DISPOSITION

        assertEquals(StatutIndisponibilite.REMISE_A_DISPOSITION, indispo.statut)
    }

    @Test
    fun `devrait permettre la transition de TENSION_APPROVISIONNEMENT vers RUPTURE_DE_STOCK`() {
        val specialite = createSpecialiteMock()
        val indispo = IndisponibiliteEntity(
            1L,
            LocalDate.of(2026, 1, 1),
            LocalDate.of(2026, 12, 31),
            StatutIndisponibilite.TENSION_APPROVISIONNEMENT,
            specialite
        )

        indispo.statut = StatutIndisponibilite.RUPTURE_DE_STOCK

        assertEquals(StatutIndisponibilite.RUPTURE_DE_STOCK, indispo.statut)
    }

    @Test
    fun `devrait calculer la durée de l'indisponibilité`() {
        val specialite = createSpecialiteMock()
        val dateDebut = LocalDate.of(2026, 1, 1)
        val dateFin = LocalDate.of(2026, 1, 31)

        val indispo = IndisponibiliteEntity(
            1L, dateDebut, dateFin,
            StatutIndisponibilite.RUPTURE_DE_STOCK, specialite
        )

        val dureeJours = java.time.temporal.ChronoUnit.DAYS.between(
            indispo.dateDebut,
            indispo.dateFin
        )

        assertEquals(30, dureeJours)
    }

    @Test
    fun `devrait gérer une période d'un jour`() {
        val specialite = createSpecialiteMock()
        val date = LocalDate.of(2026, 1, 15)

        val indispo = IndisponibiliteEntity(
            1L, date, date,
            StatutIndisponibilite.RUPTURE_DE_STOCK, specialite
        )

        assertEquals(date, indispo.dateDebut)
        assertEquals(date, indispo.dateFin)
    }
}
