package fr.uga.miage.m1.mappers

import fr.uga.miage.m1.domain.models.*
import fr.uga.miage.m1.models.*
import fr.uga.miage.m1.models.enums.TypeGenerique
import io.mockk.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.PageRequest

@DisplayName("Tests pour ReferenceMapper")
class ReferenceMapperTest {

    private lateinit var mapper: ReferenceMapper

    @BeforeEach
    fun setup() {
        mapper = ReferenceMapper()
    }



    @Test
    fun `toDomain devrait convertir ReferenceEntity en Reference`() {
        val specialiteMock = mockk<SpecialiteEntity> {
            every { description } returns "Doliprane"
            every { cis } returns 67890123L
        }

        val referenceEntity = mockk<ReferenceEntity> {
            every { cip } returns 3400123456789L
            every { libelleReference } returns "Doliprane 1000mg comprimés"
            every { prix } returns 12.99
            every { stockPhysique } returns 100
            every { stockLogique } returns 90
            every { specialite } returns specialiteMock
        }

        with(mapper) {
            val reference = referenceEntity.toDomain()

            assertEquals(3400123456789L, reference.cip)
            assertEquals("Doliprane 1000mg comprimés", reference.libelleReference)
            assertEquals(12.99, reference.prix, 0.001)
            assertEquals("Doliprane", reference.denomination)
            assertEquals(100, reference.stockPhysique)
            assertEquals(90, reference.stockLogique)
            assertEquals(67890123L, reference.specialiteCis)
        }
    }

    @Test
    fun `toDomain devrait utiliser une chaîne vide si description de spécialité est null`() {
        val specialiteMock = mockk<SpecialiteEntity> {
            every { description } returns null
            every { cis } returns 67890123L
        }

        val referenceEntity = mockk<ReferenceEntity> {
            every { cip } returns 3400123456789L
            every { libelleReference } returns "Doliprane 1000mg"
            every { prix } returns 12.99
            every { stockPhysique } returns 100
            every { stockLogique } returns 90
            every { specialite } returns specialiteMock
        }

        with(mapper) {
            val reference = referenceEntity.toDomain()

            assertEquals("", reference.denomination)
        }
    }



    @Test
    fun `toDetailDomain devrait convertir ReferenceEntity en ReferenceDetail avec toutes les relations`() {
        val substanceMock = mockk<SubstanceEntity> {
            every { codeSubstance } returns 12345L
            every { nomSubstance } returns "Paracétamol"
            every { dosage } returns "500 mg"
            every { reference } returns "REF-12345"
        }

        val groupeMock = mockk<GroupeGeneriqueEntity> {
            every { idGroupe } returns 1L
            every { libelleGroupe } returns "Groupe Paracétamol"
        }

        val specialiteMock = mockk<SpecialiteEntity> {
            every { cis } returns 67890123L
            every { description } returns "Doliprane"
            every { formePharmaceutique } returns "Comprimé"
            every { voieAdministration } returns "Orale"
            every { titulaire } returns "Sanofi"
            every { substances } returns setOf(substanceMock)
            every { groupeGenerique } returns groupeMock
            every { typegenerique } returns TypeGenerique.PRINCEPS
        }

        val referenceEntity = mockk<ReferenceEntity> {
            every { cip } returns 3400123456789L
            every { libelleReference } returns "Doliprane 1000mg"
            every { prix } returns 12.99
            every { stockPhysique } returns 100
            every { stockLogique } returns 90
            every { specialite } returns specialiteMock
        }

        with(mapper) {
            val referenceDetail = referenceEntity.toDetailDomain()

            assertEquals(3400123456789L, referenceDetail.cip)
            assertEquals("Doliprane 1000mg", referenceDetail.libelleReference)
            assertEquals(12.99, referenceDetail.prix, 0.001)
            assertEquals(100, referenceDetail.stockPhysique)
            assertEquals(90, referenceDetail.stockLogique)

            assertNotNull(referenceDetail.specialite)
            assertEquals(67890123L, referenceDetail.specialite?.cis)
            assertEquals("Doliprane", referenceDetail.specialite?.denomination)
            assertEquals("Comprimé", referenceDetail.specialite?.formePharmaceutique)
            assertEquals("Orale", referenceDetail.specialite?.voieAdministration)
            assertEquals("Sanofi", referenceDetail.specialite?.titulaire)
            assertEquals("PRINCEPS", referenceDetail.specialite?.typeGenerique)

            assertEquals(1, referenceDetail.specialite?.substances?.size)
            val substance = referenceDetail.specialite?.substances?.first()
            assertEquals(12345L, substance?.codeSubstance)
            assertEquals("Paracétamol", substance?.denominationSubstance)
            assertEquals("500 mg", substance?.dosageSubstance)
            assertEquals("REF-12345", substance?.referenceSubstance)

            assertNotNull(referenceDetail.specialite?.groupeGenerique)
            assertEquals(1L, referenceDetail.specialite?.groupeGenerique?.idGroupe)
            assertEquals("Groupe Paracétamol", referenceDetail.specialite?.groupeGenerique?.libelleGroupe)
        }
    }

    @Test
    fun `toDetailDomain devrait gérer une spécialité sans groupe générique`() {
        val specialiteMock = mockk<SpecialiteEntity> {
            every { cis } returns 67890123L
            every { description } returns "Doliprane"
            every { formePharmaceutique } returns "Comprimé"
            every { voieAdministration } returns "Orale"
            every { titulaire } returns "Sanofi"
            every { substances } returns emptySet()
            every { groupeGenerique } returns null
            every { typegenerique } returns TypeGenerique.PRINCEPS
        }

        val referenceEntity = mockk<ReferenceEntity> {
            every { cip } returns 3400123456789L
            every { libelleReference } returns "Doliprane 1000mg"
            every { prix } returns 12.99
            every { stockPhysique } returns 100
            every { stockLogique } returns 90
            every { specialite } returns specialiteMock
        }

        with(mapper) {
            val referenceDetail = referenceEntity.toDetailDomain()

            assertNull(referenceDetail.specialite?.groupeGenerique)
        }
    }

    @Test
    fun `toDetailDomain devrait gérer une spécialité avec plusieurs substances`() {
        val substance1 = mockk<SubstanceEntity> {
            every { codeSubstance } returns 1L
            every { nomSubstance } returns "Paracétamol"
            every { dosage } returns "500 mg"
            every { reference } returns "REF-1"
        }

        val substance2 = mockk<SubstanceEntity> {
            every { codeSubstance } returns 2L
            every { nomSubstance } returns "Caféine"
            every { dosage } returns "100 mg"
            every { reference } returns "REF-2"
        }

        val specialiteMock = mockk<SpecialiteEntity> {
            every { cis } returns 67890123L
            every { description } returns "Médicament composé"
            every { formePharmaceutique } returns "Comprimé"
            every { voieAdministration } returns "Orale"
            every { titulaire } returns "Sanofi"
            every { substances } returns setOf(substance1, substance2)
            every { groupeGenerique } returns null
            every { typegenerique } returns TypeGenerique.PRINCEPS
        }

        val referenceEntity = mockk<ReferenceEntity> {
            every { cip } returns 3400123456789L
            every { libelleReference } returns "Médicament composé"
            every { prix } returns 12.99
            every { stockPhysique } returns 100
            every { stockLogique } returns 90
            every { specialite } returns specialiteMock
        }

        with(mapper) {
            val referenceDetail = referenceEntity.toDetailDomain()

            assertEquals(2, referenceDetail.specialite?.substances?.size)
        }
    }


    @Test
    fun `Reference toResponse devrait convertir correctement`() {
        val reference = Reference(
            cip = 3400123456789L,
            libelleReference = "Doliprane 1000mg",
            prix = 12.99,
            denomination = "Doliprane",
            stockPhysique = 100,
            stockLogique = 90,
            specialiteCis = 67890123L
        )

        with(mapper) {
            val response = reference.toResponse()

            assertEquals(3400123456789L, response.cip)
            assertEquals("Doliprane 1000mg", response.libelleReference)
            assertEquals(12.99, response.prix, 0.001)
            assertEquals(100, response.stockPhysique)
            assertEquals(90, response.stockLogique)
            assertEquals(67890123L, response.specialiteCis)
            assertEquals("Doliprane", response.denomination)
        }
    }



    @Test
    fun `Page toPageResponse devrait convertir correctement`() {
        val reference1 = Reference(
            3400123456789L, "Doliprane 1000mg", 12.99, "Doliprane", 100, 90, 67890123L
        )
        val reference2 = Reference(
            3400987654321L, "Efferalgan 500mg", 8.99, "Efferalgan", 50, 40, 12345678L
        )

        val pageable = PageRequest.of(0, 10)
        val page: Page<Reference> = PageImpl(listOf(reference1, reference2), pageable, 2)

        with(mapper) {
            val pageResponse = page.toPageResponse()

            assertEquals(2, pageResponse.content.size)
            assertEquals(0, pageResponse.pageNumber)
            assertEquals(10, pageResponse.pageSize)
            assertEquals(2, pageResponse.totalElements)
            assertEquals(1, pageResponse.totalPages)
            assertTrue(pageResponse.last)

            assertEquals(3400123456789L, pageResponse.content[0].cip)
            assertEquals(3400987654321L, pageResponse.content[1].cip)
        }
    }

    @Test
    fun `Page toPageResponse devrait gérer une page vide`() {
        val pageable = PageRequest.of(0, 10)
        val page: Page<Reference> = PageImpl(emptyList(), pageable, 0)

        with(mapper) {
            val pageResponse = page.toPageResponse()

            assertTrue(pageResponse.content.isEmpty())
            assertEquals(0, pageResponse.totalElements)
            assertEquals(0, pageResponse.totalPages)
            assertTrue(pageResponse.last)
        }
    }

    @Test
    fun `Page toPageResponse devrait gérer plusieurs pages`() {
        val references = (1..15).map {
            Reference(
                cip = 3400000000000L + it,
                libelleReference = "Produit $it",
                prix = 10.0 + it,
                denomination = "Dénomination $it",
                stockPhysique = 100 + it,
                stockLogique = 90 + it,
                specialiteCis = 67890000L + it
            )
        }

        val pageable = PageRequest.of(1, 10)
        val page: Page<Reference> = PageImpl(references.subList(10, 15), pageable, 15)

        with(mapper) {
            val pageResponse = page.toPageResponse()

            assertEquals(5, pageResponse.content.size)
            assertEquals(1, pageResponse.pageNumber)
            assertEquals(10, pageResponse.pageSize)
            assertEquals(15, pageResponse.totalElements)
            assertEquals(2, pageResponse.totalPages)
            assertTrue(pageResponse.last)
        }
    }



    @Test
    fun `ReferenceDetail toDetailResponse devrait convertir avec toutes les relations`() {
        val substanceDetail = SubstanceDetail(
            codeSubstance = 12345L,
            denominationSubstance = "Paracétamol",
            dosageSubstance = "500 mg",
            referenceSubstance = "REF-12345"
        )

        val groupeDetail = GroupeGeneriqueDetail(
            idGroupe = 1L,
            libelleGroupe = "Groupe Paracétamol"
        )

        val specialiteDetail = SpecialiteDetail(
            cis = 67890123L,
            denomination = "Doliprane",
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            substances = listOf(substanceDetail),
            groupeGenerique = groupeDetail,
            typeGenerique = "PRINCEPS"
        )

        val referenceDetail = ReferenceDetail(
            cip = 3400123456789L,
            libelleReference = "Doliprane 1000mg",
            prix = 12.99,
            stockPhysique = 100,
            stockLogique = 90,
            specialite = specialiteDetail
        )

        with(mapper) {
            val response = referenceDetail.toDetailResponse()

            assertEquals(3400123456789L, response.cip)
            assertEquals("Doliprane 1000mg", response.libelleReference)
            assertEquals(12.99, response.prix, 0.001)
            assertEquals(100, response.stockPhysique)
            assertEquals(90, response.stockLogique)

            assertNotNull(response.specialite)
            assertEquals(67890123L, response.specialite?.cis)
            assertEquals("Doliprane", response.specialite?.denomination)
            assertEquals("Comprimé", response.specialite?.formePharmaceutique)
            assertEquals("Orale", response.specialite?.voieAdministration)
            assertEquals("Sanofi", response.specialite?.titulaire)
            assertEquals("PRINCEPS", response.specialite?.typeGenerique)

            assertEquals(1, response.specialite?.substances?.size)
            assertEquals(12345L, response.specialite?.substances?.get(0)?.codeSubstance)

            assertNotNull(response.specialite?.groupeGenerique)
            assertEquals(1L, response.specialite?.groupeGenerique?.idGroupe)
        }
    }

    @Test
    fun `ReferenceDetail toDetailResponse devrait gérer une spécialité null`() {
        val referenceDetail = ReferenceDetail(
            cip = 3400123456789L,
            libelleReference = "Doliprane 1000mg",
            prix = 12.99,
            stockPhysique = 100,
            stockLogique = 90,
            specialite = null
        )

        with(mapper) {
            val response = referenceDetail.toDetailResponse()

            assertNull(response.specialite)
        }
    }

    @Test
    fun `ReferenceDetail toDetailResponse devrait gérer une spécialité avec groupe null`() {
        val specialiteDetail = SpecialiteDetail(
            cis = 67890123L,
            denomination = "Doliprane",
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Sanofi",
            substances = emptyList(),
            groupeGenerique = null,
            typeGenerique = "PRINCEPS"
        )

        val referenceDetail = ReferenceDetail(
            cip = 3400123456789L,
            libelleReference = "Doliprane 1000mg",
            prix = 12.99,
            stockPhysique = 100,
            stockLogique = 90,
            specialite = specialiteDetail
        )

        with(mapper) {
            val response = referenceDetail.toDetailResponse()

            assertNotNull(response.specialite)
            assertNull(response.specialite?.groupeGenerique)
        }
    }



    @Test
    fun `PrescriptionEntity toDomain devrait convertir correctement`() {
        val prescriptionEntity = mockk<PrescriptionEntity> {
            every { condition } returns "Sur ordonnance"
        }

        with(mapper) {
            val prescription = prescriptionEntity.toDomain()

            assertEquals("Sur ordonnance", prescription.condition)
        }
    }



    @Test
    fun `Prescription toResponse devrait convertir correctement`() {
        val prescription = Prescription(condition = "Sur ordonnance")

        with(mapper) {
            val response = prescription.toResponse()

            assertEquals("Sur ordonnance", response.condition)
        }
    }



    @Test
    fun `devrait convertir de bout en bout Entity vers Response`() {
        val substanceMock = mockk<SubstanceEntity> {
            every { codeSubstance } returns 12345L
            every { nomSubstance } returns "Paracétamol"
            every { dosage } returns "500 mg"
            every { reference } returns "REF-12345"
        }

        val groupeMock = mockk<GroupeGeneriqueEntity> {
            every { idGroupe } returns 1L
            every { libelleGroupe } returns "Groupe Paracétamol"
        }

        val specialiteMock = mockk<SpecialiteEntity> {
            every { cis } returns 67890123L
            every { description } returns "Doliprane"
            every { formePharmaceutique } returns "Comprimé"
            every { voieAdministration } returns "Orale"
            every { titulaire } returns "Sanofi"
            every { substances } returns setOf(substanceMock)
            every { groupeGenerique } returns groupeMock
            every { typegenerique } returns TypeGenerique.PRINCEPS
        }

        val referenceEntity = mockk<ReferenceEntity> {
            every { cip } returns 3400123456789L
            every { libelleReference } returns "Doliprane 1000mg"
            every { prix } returns 12.99
            every { stockPhysique } returns 100
            every { stockLogique } returns 90
            every { specialite } returns specialiteMock
        }

        with(mapper) {

            val domain = referenceEntity.toDomain()
            val response = domain.toResponse()

            assertEquals(3400123456789L, response.cip)
            assertEquals("Doliprane 1000mg", response.libelleReference)
            assertEquals(12.99, response.prix, 0.001)
            assertEquals("Doliprane", response.denomination)
            assertEquals(100, response.stockPhysique)
            assertEquals(90, response.stockLogique)
            assertEquals(67890123L, response.specialiteCis)
        }
    }

    @Test
    fun `devrait convertir de bout en bout Entity vers DetailResponse`() {
        val substanceMock = mockk<SubstanceEntity> {
            every { codeSubstance } returns 12345L
            every { nomSubstance } returns "Paracétamol"
            every { dosage } returns "500 mg"
            every { reference } returns "REF-12345"
        }

        val specialiteMock = mockk<SpecialiteEntity> {
            every { cis } returns 67890123L
            every { description } returns "Doliprane"
            every { formePharmaceutique } returns "Comprimé"
            every { voieAdministration } returns "Orale"
            every { titulaire } returns "Sanofi"
            every { substances } returns setOf(substanceMock)
            every { groupeGenerique } returns null
            every { typegenerique } returns TypeGenerique.PRINCEPS
        }

        val referenceEntity = mockk<ReferenceEntity> {
            every { cip } returns 3400123456789L
            every { libelleReference } returns "Doliprane 1000mg"
            every { prix } returns 12.99
            every { stockPhysique } returns 100
            every { stockLogique } returns 90
            every { specialite } returns specialiteMock
        }

        with(mapper) {
            // Entity -> DetailDomain -> DetailResponse
            val detailDomain = referenceEntity.toDetailDomain()
            val detailResponse = detailDomain.toDetailResponse()

            assertEquals(3400123456789L, detailResponse.cip)
            assertEquals("Doliprane 1000mg", detailResponse.libelleReference)
            assertEquals(12.99, detailResponse.prix, 0.001)
            assertNotNull(detailResponse.specialite)
            assertEquals("Paracétamol", detailResponse.specialite?.substances?.get(0)?.denominationSubstance)
        }
    }
}
