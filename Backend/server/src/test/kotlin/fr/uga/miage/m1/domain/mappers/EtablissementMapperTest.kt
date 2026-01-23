package fr.uga.miage.m1.mappers


import fr.uga.miage.m1.models.EtablissementEntity
import fr.uga.miage.m1.models.enums.TypeEtablissement
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName

@DisplayName("Tests pour EtablissementMapper")
class EtablissementMapperTest {

    private lateinit var mapper: EtablissementMapper

    @BeforeEach
    fun setup() {
        mapper = EtablissementMapper()
    }

   

    @Test
    fun `toDomain devrait mapper correctement tous les champs`() {
        val etablissementEntity = mockk<EtablissementEntity> {
            every { siret } returns 98765432109876L
            every { nomEtablissement } returns "Hôpital Grenoble"
            every { type } returns TypeEtablissement.HOPITAL
            every { adresse } returns "Avenue des Jeux Olympiques"
            every { codePostal } returns 38100
            every { email } returns "info@hopital-grenoble.fr"
        }

        with(mapper) {
            val etablissement = etablissementEntity.toDomain()

            assertNotNull(etablissement)
            assertEquals(etablissementEntity.siret, etablissement.nSiret)
            assertEquals(etablissementEntity.nomEtablissement, etablissement.nom)
            assertEquals(etablissementEntity.type, etablissement.type)
            assertEquals(etablissementEntity.adresse, etablissement.adresse)
            assertEquals(etablissementEntity.codePostal, etablissement.codePostal)
            assertEquals(etablissementEntity.email, etablissement.email)
        }
    }

    @Test
    fun `toDomain devrait gérer un nom vide`() {
        val etablissementEntity = mockk<EtablissementEntity> {
            every { siret } returns 12345678901234L
            every { nomEtablissement } returns ""
            every { type } returns TypeEtablissement.PHARMACIE
            every { adresse } returns "123 Rue de la Paix"
            every { codePostal } returns 38000
            every { email } returns "contact@test.fr"
        }

        with(mapper) {
            val etablissement = etablissementEntity.toDomain()

            assertEquals("", etablissement.nom)
        }
    }

    @Test
    fun `toDomain devrait gérer une adresse vide`() {
        val etablissementEntity = mockk<EtablissementEntity> {
            every { siret } returns 12345678901234L
            every { nomEtablissement } returns "Pharmacie Test"
            every { type } returns TypeEtablissement.PHARMACIE
            every { adresse } returns ""
            every { codePostal } returns 38000
            every { email } returns "contact@test.fr"
        }

        with(mapper) {
            val etablissement = etablissementEntity.toDomain()

            assertEquals("", etablissement.adresse)
        }
    }

    @Test
    fun `toDomain devrait gérer un email vide`() {
        val etablissementEntity = mockk<EtablissementEntity> {
            every { siret } returns 12345678901234L
            every { nomEtablissement } returns "Pharmacie Test"
            every { type } returns TypeEtablissement.PHARMACIE
            every { adresse } returns "123 Rue de la Paix"
            every { codePostal } returns 38000
            every { email } returns ""
        }

        with(mapper) {
            val etablissement = etablissementEntity.toDomain()

            assertEquals("", etablissement.email)
        }
    }

    @Test
    fun `toDomain devrait gérer tous les types d'établissements`() {
        val types = listOf(
            TypeEtablissement.PHARMACIE,
            TypeEtablissement.HOPITAL,
            TypeEtablissement.CLINIQUE,
            TypeEtablissement.CABINET_MEDICAL,
            TypeEtablissement.EPHAD,
            TypeEtablissement.CENTRE_DE_SANTE,
            TypeEtablissement.AUTRE
        )

        types.forEachIndexed { index, typeEtab ->
            val etablissementEntity = mockk<EtablissementEntity> {
                every { siret } returns 12345678901234L + index
                every { nomEtablissement } returns "Établissement Test"
                every { type } returns typeEtab
                every { adresse } returns "Adresse Test"
                every { codePostal } returns 38000
                every { email } returns "test@test.fr"
            }

            with(mapper) {
                val etablissement = etablissementEntity.toDomain()
                assertEquals(typeEtab, etablissement.type)
            }
        }
    }

    @Test
    fun `toDomain devrait gérer différents codes postaux`() {
        val codesPostaux = listOf(38000, 75001, 69001, 13001, 59000)

        codesPostaux.forEachIndexed { index, codePostal ->
            val etablissementEntity = mockk<EtablissementEntity> {
                every { siret } returns 12345678901234L + index
                every { nomEtablissement } returns "Pharmacie $index"
                every { type } returns TypeEtablissement.PHARMACIE
                every { adresse } returns "Adresse $index"
                every { this@mockk.codePostal } returns codePostal
                every { email } returns "test$index@test.fr"
            }

            with(mapper) {
                val etablissement = etablissementEntity.toDomain()
                assertEquals(codePostal, etablissement.codePostal)
            }
        }
    }

    @Test
    fun `toDomain devrait gérer différents formats de SIRET`() {
        val sirets = listOf(
            12345678901234L,
            98765432109876L,
            11111111111111L,
            99999999999999L
        )

        sirets.forEach { siret ->
            val etablissementEntity = mockk<EtablissementEntity> {
                every { this@mockk.siret } returns siret
                every { nomEtablissement } returns "Établissement"
                every { type } returns TypeEtablissement.PHARMACIE
                every { adresse } returns "Adresse"
                every { codePostal } returns 38000
                every { email } returns "test@test.fr"
            }

            with(mapper) {
                val etablissement = etablissementEntity.toDomain()
                assertEquals(siret, etablissement.nSiret)
            }
        }
    }

    @Test
    fun `toDomain devrait gérer des adresses longues`() {
        val adresseLongue = "123 Avenue des Champs-Élysées, Résidence Les Jardins de la Fontaine, Bâtiment A, Escalier 2, 3ème étage"

        val etablissementEntity = mockk<EtablissementEntity> {
            every { siret } returns 12345678901234L
            every { nomEtablissement } returns "Pharmacie Test"
            every { type } returns TypeEtablissement.PHARMACIE
            every { adresse } returns adresseLongue
            every { codePostal } returns 38000
            every { email } returns "contact@test.fr"
        }

        with(mapper) {
            val etablissement = etablissementEntity.toDomain()

            assertEquals(adresseLongue, etablissement.adresse)
        }
    }

    @Test
    fun `toDomain devrait gérer des noms d'établissement longs`() {
        val nomLong = "Pharmacie Centrale de l'Université Grenoble Alpes - Site Santé et Médecine"

        val etablissementEntity = mockk<EtablissementEntity> {
            every { siret } returns 12345678901234L
            every { nomEtablissement } returns nomLong
            every { type } returns TypeEtablissement.PHARMACIE
            every { adresse } returns "Adresse"
            every { codePostal } returns 38000
            every { email } returns "contact@test.fr"
        }

        with(mapper) {
            val etablissement = etablissementEntity.toDomain()

            assertEquals(nomLong, etablissement.nom)
        }
    }

    @Test
    fun `toDomain devrait gérer différents formats d'email`() {
        val emails = listOf(
            "simple@test.fr",
            "prenom.nom@entreprise.com",
            "contact+info@pharmacie.org",
            "admin@sub.domain.co.uk"
        )

        emails.forEachIndexed { index, email ->
            val etablissementEntity = mockk<EtablissementEntity> {
                every { siret } returns 12345678901234L + index
                every { nomEtablissement } returns "Établissement $index"
                every { type } returns TypeEtablissement.PHARMACIE
                every { adresse } returns "Adresse $index"
                every { codePostal } returns 38000
                every { this@mockk.email } returns email
            }

            with(mapper) {
                val etablissement = etablissementEntity.toDomain()
                assertEquals(email, etablissement.email)
            }
        }
    }

    @Test
    fun `toDomain devrait convertir plusieurs entités différentes`() {
        val entites = listOf(
            mockk<EtablissementEntity> {
                every { siret } returns 11111111111111L
                every { nomEtablissement } returns "Pharmacie A"
                every { type } returns TypeEtablissement.PHARMACIE
                every { adresse } returns "Adresse A"
                every { codePostal } returns 38000
                every { email } returns "a@test.fr"
            },
            mockk<EtablissementEntity> {
                every { siret } returns 22222222222222L
                every { nomEtablissement } returns "Hôpital B"
                every { type } returns TypeEtablissement.HOPITAL
                every { adresse } returns "Adresse B"
                every { codePostal } returns 38100
                every { email } returns "b@test.fr"
            },
            mockk<EtablissementEntity> {
                every { siret } returns 33333333333333L
                every { nomEtablissement } returns "Clinique C"
                every { type } returns TypeEtablissement.CLINIQUE
                every { adresse } returns "Adresse C"
                every { codePostal } returns 38700
                every { email } returns "c@test.fr"
            }
        )

        with(mapper) {
            val etablissements = entites.map { it.toDomain() }

            assertEquals(3, etablissements.size)
            assertEquals("Pharmacie A", etablissements[0].nom)
            assertEquals("Hôpital B", etablissements[1].nom)
            assertEquals("Clinique C", etablissements[2].nom)
            assertEquals(TypeEtablissement.PHARMACIE, etablissements[0].type)
            assertEquals(TypeEtablissement.HOPITAL, etablissements[1].type)
            assertEquals(TypeEtablissement.CLINIQUE, etablissements[2].type)
        }
    }

    @Test
    fun `toDomain devrait créer des instances indépendantes`() {
        val etablissementEntity = mockk<EtablissementEntity> {
            every { siret } returns 12345678901234L
            every { nomEtablissement } returns "Pharmacie Test"
            every { type } returns TypeEtablissement.PHARMACIE
            every { adresse } returns "123 Rue Test"
            every { codePostal } returns 38000
            every { email } returns "test@test.fr"
        }

        with(mapper) {
            val etablissement1 = etablissementEntity.toDomain()
            val etablissement2 = etablissementEntity.toDomain()

            // Les deux instances doivent être égales mais pas la même référence
            assertEquals(etablissement1, etablissement2)
            assertNotSame(etablissement1, etablissement2)
        }
    }

    @Test
    fun `toDomain devrait préserver les caractères spéciaux dans le nom`() {
        val nomAvecCaracteresSpeciaux = "Pharmacie de l'Hôpital - Site N°1 & Annexe"

        val etablissementEntity = mockk<EtablissementEntity> {
            every { siret } returns 12345678901234L
            every { nomEtablissement } returns nomAvecCaracteresSpeciaux
            every { type } returns TypeEtablissement.PHARMACIE
            every { adresse } returns "Adresse"
            every { codePostal } returns 38000
            every { email } returns "test@test.fr"
        }

        with(mapper) {
            val etablissement = etablissementEntity.toDomain()

            assertEquals(nomAvecCaracteresSpeciaux, etablissement.nom)
        }
    }

    @Test
    fun `toDomain devrait préserver les caractères spéciaux dans l'adresse`() {
        val adresseAvecCaracteresSpeciaux = "123, Rue de l'Église - Bât. A/B (2ème étage)"

        val etablissementEntity = mockk<EtablissementEntity> {
            every { siret } returns 12345678901234L
            every { nomEtablissement } returns "Pharmacie Test"
            every { type } returns TypeEtablissement.PHARMACIE
            every { adresse } returns adresseAvecCaracteresSpeciaux
            every { codePostal } returns 38000
            every { email } returns "test@test.fr"
        }

        with(mapper) {
            val etablissement = etablissementEntity.toDomain()

            assertEquals(adresseAvecCaracteresSpeciaux, etablissement.adresse)
        }
    }





}
