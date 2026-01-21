package fr.uga.miage.m1.adapters.`in`.web

import fr.uga.miage.m1.domain.ports.`in`.ReferenceUseCases
import fr.uga.miage.m1.endpoints.ReferenceEndpoints
import fr.uga.miage.m1.mappers.ReferenceMapper
import fr.uga.miage.m1.responses.PageResponse
import fr.uga.miage.m1.responses.PrescriptionResponse
import fr.uga.miage.m1.responses.ReferenceDetailResponse
import fr.uga.miage.m1.responses.ReferenceResponse
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono
import fr.uga.miage.m1.responses.ReferenceSearchResponse

@RestController
class ReferenceController(
    private val referenceUseCases: ReferenceUseCases,
    private val referenceMapper: ReferenceMapper
) : ReferenceEndpoints {

    override fun getAllReferences(page: Int, size: Int): Mono<ResponseEntity<PageResponse<ReferenceResponse>>> {
        return referenceUseCases.getAllReferences(page, size)
            .map { referencePage -> with(referenceMapper) { referencePage.toPageResponse() } }
            .map { pageResponse -> ResponseEntity.ok(pageResponse) }
    }

    override fun getReferenceById(cip: Long): Mono<ResponseEntity<ReferenceDetailResponse>> {
        return referenceUseCases.getReferenceDetail(cip)
            .map { detail -> with(referenceMapper) { detail.toDetailResponse() } }
            .map { response -> ResponseEntity.ok(response) }
    }

    override fun getPrescriptionsByCip(cip: Long): Mono<ResponseEntity<List<PrescriptionResponse>>> {
        return referenceUseCases.getPrescriptionsByCip(cip)
            .map { prescriptions -> prescriptions.map { with(referenceMapper) { it.toResponse() } } }
            .map { responses -> ResponseEntity.ok(responses) }
    }
        override fun search(
            q: String?,
            generique: Boolean,
            horsStock: Boolean,
            disponible: Boolean,
            page: Int,
            size: Int
        ): Mono<ResponseEntity<List<ReferenceSearchResponse>>> {

            return referenceUseCases
                .searchReferences(
                    q = q ?: "",
                    page = page,
                    size = size,
                    generique = generique,
                    horsStock = horsStock,
                    disponible = disponible
                )
                .map { pageResult ->
                    pageResult.content.map {
                        referenceMapper.run { it.toSearchResponse() }
                    }
                }
                .map { ResponseEntity.ok(it) }
        }
    }



