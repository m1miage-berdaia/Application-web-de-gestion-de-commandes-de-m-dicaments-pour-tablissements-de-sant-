package fr.uga.miage.m1.adapters.`in`.web

import fr.uga.miage.m1.domain.ports.`in`.ReferenceUseCases
import fr.uga.miage.m1.endpoints.ReferenceEndpoints
import fr.uga.miage.m1.mappers.ReferenceMapper
import fr.uga.miage.m1.responses.PageResponse
import fr.uga.miage.m1.responses.ReferenceDetailResponse
import fr.uga.miage.m1.responses.ReferenceResponse
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono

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
}
