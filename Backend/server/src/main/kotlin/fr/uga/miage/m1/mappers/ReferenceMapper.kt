package fr.uga.miage.m1.mappers

import fr.uga.miage.m1.domain.models.*
import fr.uga.miage.m1.models.ReferenceEntity
import fr.uga.miage.m1.models.SpecialiteEntity
import fr.uga.miage.m1.models.SubstanceEntity
import fr.uga.miage.m1.models.GroupeGeneriqueEntity
import fr.uga.miage.m1.responses.*
import org.springframework.data.domain.Page
import org.springframework.stereotype.Component
import fr.uga.miage.m1.domain.models.Prescription
import fr.uga.miage.m1.models.PrescriptionEntity



@Component
class ReferenceMapper {

    fun ReferenceEntity.toDomain(): Reference = Reference(
        cip = cip,
        libelleReference = libelleReference,
        prix = prix,
        denomination = specialite.description ?: "",
        stockPhysique = stockPhysique,
        stockLogique = stockLogique,
        specialiteCis = specialite.cis
    )

    fun ReferenceEntity.toDetailDomain(): ReferenceDetail = ReferenceDetail(
        cip = cip,
        libelleReference = libelleReference,
        prix = prix,
        stockPhysique = stockPhysique,
        stockLogique = stockLogique,
        specialite = specialite.toDetailDomain()
    )

    private fun SpecialiteEntity.toDetailDomain(): SpecialiteDetail = SpecialiteDetail(
        cis = cis,
        denomination = description,
        formePharmaceutique = formePharmaceutique,
        voieAdministration = voieAdministration,
        titulaire = titulaire,
        substances = substances.map { it.toDetailDomain() },
        groupeGenerique = groupeGenerique?.toDetailDomain()
    )

    private fun SubstanceEntity.toDetailDomain(): SubstanceDetail = SubstanceDetail(
        codeSubstance = codeSubstance,
        denominationSubstance = nomSubstance,
        dosageSubstance = dosage,
        referenceSubstance = reference
    )

    private fun GroupeGeneriqueEntity.toDetailDomain(): GroupeGeneriqueDetail = GroupeGeneriqueDetail(
        idGroupe = idGroupe,
        libelleGroupe = libelleGroupe
    )

    fun Reference.toResponse(): ReferenceResponse = ReferenceResponse(
        cip = cip,
        libelleReference = libelleReference,
        prix = prix,
        stockPhysique = stockPhysique,
        stockLogique = stockLogique,
        specialiteCis = specialiteCis,
        denomination = denomination
    )

    fun Page<Reference>.toPageResponse(): PageResponse<ReferenceResponse> = PageResponse(
        content = content.map { it.toResponse() },
        pageNumber = number,
        pageSize = size,
        totalElements = totalElements,
        totalPages = totalPages,
        last = isLast
    )

    fun ReferenceDetail.toDetailResponse(): ReferenceDetailResponse = ReferenceDetailResponse(
        cip = cip,
        libelleReference = libelleReference,
        prix = prix,
        stockPhysique = stockPhysique,
        stockLogique = stockLogique,
        specialite = specialite?.toResponse()
    )

    private fun SpecialiteDetail.toResponse(): SpecialiteResponse = SpecialiteResponse(
        cis = cis,
        denomination = denomination,
        formePharmaceutique = formePharmaceutique,
        voieAdministration = voieAdministration,
        titulaire = titulaire,
        substances = substances.map { it.toResponse() },
        groupeGenerique = groupeGenerique?.toResponse()
    )

    private fun SubstanceDetail.toResponse(): SubstanceResponse = SubstanceResponse(
        codeSubstance = codeSubstance,
        denominationSubstance = denominationSubstance,
        dosageSubstance = dosageSubstance,
        referenceSubstance = referenceSubstance
    )

    private fun GroupeGeneriqueDetail.toResponse(): GroupeGeneriqueResponse = GroupeGeneriqueResponse(
        idGroupe = idGroupe,
        libelleGroupe = libelleGroupe
    )
    fun PrescriptionEntity.toDomain(): Prescription = Prescription(
        condition = condition
    )

    fun Prescription.toResponse(): PrescriptionResponse = PrescriptionResponse(
        condition = condition
    )
    fun Reference.toSearchResponse(): ReferenceSearchResponse =
        ReferenceSearchResponse(
            cip = cip,
            libelleReference = libelleReference,
            denomination = denomination,
            prix = prix
        )
}
