package fr.uga.miage.m1.adapters.`in`.web

import fr.uga.miage.m1.domain.ports.`in`.ReferenceUseCases
import fr.uga.miage.m1.endpoints.ReferenceEndpoints
import fr.uga.miage.m1.mappers.ReferenceMapper
import fr.uga.miage.m1.responses.PageResponse
import fr.uga.miage.m1.responses.ReferenceResponse
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RestController

@RestController
class ReferenceController(
    private val referenceUseCases: ReferenceUseCases,
    private val referenceMapper: ReferenceMapper
) : ReferenceEndpoints {

    override fun getAllReferences(page: Int, size: Int): ResponseEntity<PageResponse<ReferenceResponse>> {
        val referencesPage = referenceUseCases.getAllReferences(page, size)
        val response = referenceMapper.toPageResponse(referencesPage)
        return ResponseEntity.ok(response)
    }
}
