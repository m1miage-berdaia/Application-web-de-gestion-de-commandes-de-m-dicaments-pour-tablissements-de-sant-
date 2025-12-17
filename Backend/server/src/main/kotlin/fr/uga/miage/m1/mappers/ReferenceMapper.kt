package fr.uga.miage.m1.mappers

import fr.uga.miage.m1.domain.models.Reference
import fr.uga.miage.m1.domain.models.ReferenceDetail
import fr.uga.miage.m1.domain.models.SpecialiteDetail
import fr.uga.miage.m1.domain.models.SubstanceDetail
import fr.uga.miage.m1.domain.models.TypeGeneriqueDetail
import fr.uga.miage.m1.models.ReferenceEntity
import fr.uga.miage.m1.responses.PageResponse
import fr.uga.miage.m1.responses.ReferenceDetailResponse
import fr.uga.miage.m1.responses.ReferenceResponse
import fr.uga.miage.m1.responses.SpecialiteResponse
import fr.uga.miage.m1.responses.SubstanceResponse
import fr.uga.miage.m1.responses.TypeGeneriqueResponse
import org.springframework.data.domain.Page
import org.springframework.stereotype.Component

@Component
class ReferenceMapper {

    fun toDomain(entity: ReferenceEntity): Reference = Reference(
        cip = entity.cip,
        libelleReference = entity.libelleReference,
        prix = entity.prix,
        stockPhysique = entity.stockPhysique,
        stockLogique = entity.stockLogique,
        specialiteCis = entity.specialite.cis
    )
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
            substances = specialite.substances.map { toSubstanceResponse(it) },
            typeGenerique = specialite.typeGenerique?.let { toTypeGeneriqueResponse(it) }
        )
    }

    private fun toSubstanceResponse(substance: SubstanceDetail): SubstanceResponse {
        return SubstanceResponse(
            codeSubstance = substance.codeSubstance,
            denominationSubstance = substance.denominationSubstance,
            dosageSubstance = substance.dosageSubstance
        )
    }

    private fun toTypeGeneriqueResponse(type: TypeGeneriqueDetail): TypeGeneriqueResponse {
        return TypeGeneriqueResponse(
            idTypeGenerique = type.idTypeGenerique,
            libelleGroupe = type.libelleGroupe,
            numeroGroupe = type.numeroGroupe
        )
    }
}
