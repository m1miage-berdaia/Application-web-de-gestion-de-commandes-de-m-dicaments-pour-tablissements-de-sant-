package fr.uga.miage.m1.mappers

import fr.uga.miage.m1.domain.models.Reference
import fr.uga.miage.m1.models.ReferenceEntity
import fr.uga.miage.m1.responses.PageResponse
import fr.uga.miage.m1.responses.ReferenceResponse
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
}
