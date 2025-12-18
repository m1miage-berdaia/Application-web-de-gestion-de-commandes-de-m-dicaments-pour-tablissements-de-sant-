package fr.uga.miage.m1.mappers

<<<<<<< HEAD
import fr.uga.miage.m1.models.ReferenceEntity
import fr.uga.miage.m1.responses.ReferenceResponse
=======
import fr.uga.miage.m1.domain.models.*
import fr.uga.miage.m1.models.ReferenceEntity
import fr.uga.miage.m1.models.SpecialiteEntity
import fr.uga.miage.m1.models.SubstanceEntity
import fr.uga.miage.m1.models.GroupeGeneriqueEntity
import fr.uga.miage.m1.responses.*
import org.springframework.data.domain.Page
>>>>>>> origin/Simo
import org.springframework.stereotype.Component

@Component
class ReferenceMapper {
<<<<<<< HEAD
    fun toResponse(e: ReferenceEntity) = ReferenceResponse(
        cip = e.cip,
        libelle = e.libelleReference,
        prix = e.prix,
        stockPhysique = e.stockPhysique,
        stockLogique = e.stockLogique,
        cis = e.specialite.cis
    )
=======

    // Existing methods...
    fun toDomain(entity: ReferenceEntity): Reference = Reference(
        cip = entity.cip,
        libelleReference = entity.libelleReference,
        prix = entity.prix,
        stockPhysique = entity.stockPhysique,
        stockLogique = entity.stockLogique,
        specialiteCis = entity.specialite.cis
    )

    // NEW: Entity → Domain (for detail with nested objects)
    fun toDetailDomain(entity: ReferenceEntity): ReferenceDetail = ReferenceDetail(
        cip = entity.cip,
        libelleReference = entity.libelleReference,
        prix = entity.prix,
        stockPhysique = entity.stockPhysique,
        stockLogique = entity.stockLogique,
        specialite = toSpecialiteDetailDomain(entity.specialite)
    )

    private fun toSpecialiteDetailDomain(entity: SpecialiteEntity): SpecialiteDetail {
        return SpecialiteDetail(
            cis = entity.cis,
            denomination = entity.description,
            formePharmaceutique = entity.formePharmaceutique,
            voieAdministration = entity.voieAdministration,
            titulaire = entity.titulaire,
            substances = entity.substances.map { toSubstanceDetailDomain(it) },
            groupeGenerique = entity.groupeGenerique?.let { toGroupeGeneriqueDetailDomain(it) }
        )
    }

    private fun toSubstanceDetailDomain(entity: SubstanceEntity): SubstanceDetail {
        return SubstanceDetail(
            codeSubstance = entity.codeSubstance,
            denominationSubstance = entity.nomSubstance,
            dosageSubstance = entity.dosage,
            referenceSubstance = entity.reference
        )
    }

    private fun toGroupeGeneriqueDetailDomain(entity: GroupeGeneriqueEntity): GroupeGeneriqueDetail {
        return GroupeGeneriqueDetail(
            idGroupe = entity.idGroupe,
            libelleGroupe = entity.libelleGroupe
        )
    }

    // Existing methods...
    fun toResponse(domain: Reference): ReferenceResponse = ReferenceResponse(
        cip = domain.cip,
        libelleReference = domain.libelleReference,
        prix = domain.prix,
        stockPhysique = domain.stockPhysique,
        stockLogique = domain.stockLogique,
        specialiteCis = domain.specialiteCis
    )

    fun toPageResponse(page: Page<Reference>): PageResponse<ReferenceResponse> = PageResponse(
        content = page.content.map { toResponse(it) },
        pageNumber = page.number,
        pageSize = page.size,
        totalElements = page.totalElements,
        totalPages = page.totalPages,
        last = page.isLast
    )

    fun toDetailResponse(detail: ReferenceDetail): ReferenceDetailResponse {
        return ReferenceDetailResponse(
            cip = detail.cip,
            libelleReference = detail.libelleReference,
            prix = detail.prix,
            stockPhysique = detail.stockPhysique,
            stockLogique = detail.stockLogique,
            specialite = detail.specialite?.let { toSpecialiteResponse(it) }
        )
    }

    private fun toSpecialiteResponse(specialite: SpecialiteDetail): SpecialiteResponse {
        return SpecialiteResponse(
            cis = specialite.cis,
            denomination = specialite.denomination,
            formePharmaceutique = specialite.formePharmaceutique,
            voieAdministration = specialite.voieAdministration,
            titulaire = specialite.titulaire,
            substances = specialite.substances.map { toSubstanceResponse(it) },
            groupeGenerique = specialite.groupeGenerique?.let { toGroupeGeneriqueResponse(it) }
        )
    }

    private fun toSubstanceResponse(substance: SubstanceDetail): SubstanceResponse {
        return SubstanceResponse(
            codeSubstance = substance.codeSubstance,
            denominationSubstance = substance.denominationSubstance,
            dosageSubstance = substance.dosageSubstance,
            referenceSubstance = substance.referenceSubstance
        )
    }

    private fun toGroupeGeneriqueResponse(groupe: GroupeGeneriqueDetail): GroupeGeneriqueResponse {
        return GroupeGeneriqueResponse(
            idGroupe = groupe.idGroupe,
            libelleGroupe = groupe.libelleGroupe
        )
    }
>>>>>>> origin/Simo
}
