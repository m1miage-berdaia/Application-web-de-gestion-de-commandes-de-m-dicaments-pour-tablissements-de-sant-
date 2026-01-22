package fr.uga.miage.m1.adapters.`in`.web

import fr.uga.miage.m1.common.extensions.mapToOkResponse
import fr.uga.miage.m1.common.extensions.toOkResponse
import fr.uga.miage.m1.domain.ports.`in`.ReferenceUseCases
import fr.uga.miage.m1.endpoints.ReferenceEndpoints
import fr.uga.miage.m1.mappers.ReferenceMapper
import fr.uga.miage.m1.responses.PageResponse
import fr.uga.miage.m1.responses.PrescriptionResponse
import fr.uga.miage.m1.responses.ReferenceDetailResponse
import fr.uga.miage.m1.responses.ReferenceResponse
import fr.uga.miage.m1.responses.ReferenceSearchResponse
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono

@RestController
class ReferenceController(
    private val referenceUseCases: ReferenceUseCases,
    private val referenceMapper: ReferenceMapper
) : ReferenceEndpoints {

    override fun getAllReferences(
        page: Int,
        size: Int
    ): Mono<ResponseEntity<PageResponse<ReferenceResponse>>> {
        return referenceUseCases.getAllReferences(page, size)
            .mapToOkResponse { referencePage ->
                with(referenceMapper) { referencePage.toPageResponse() }
            }
    }

    override fun getReferenceById(cip: Long): Mono<ResponseEntity<ReferenceDetailResponse>> {
        return referenceUseCases.getReferenceDetail(cip)
            .mapToOkResponse { detail ->
                with(referenceMapper) { detail.toDetailResponse() }
            }
    }

    override fun getPrescriptionsByCip(cip: Long): Mono<ResponseEntity<List<PrescriptionResponse>>> {
        return referenceUseCases.getPrescriptionsByCip(cip)
            .mapToOkResponse { prescriptions ->
                prescriptions.map { with(referenceMapper) { it.toResponse() } }
            }
    }

    override fun search(
        query: String?,
        isGeneric: Boolean,
        outOfStock: Boolean,
        available: Boolean,
        page: Int,
        size: Int
    ): Mono<ResponseEntity<List<ReferenceSearchResponse>>> {
        return referenceUseCases.searchReferences(
            query = query.orEmpty(),
            page = page,
            size = size,
            isGeneric = isGeneric,
            outOfStock = outOfStock,
            available = available
        ).mapToOkResponse { pageResult ->
            pageResult.content.map {
                with(referenceMapper) { it.toSearchResponse() }
            }
        }
    }
}
