package fr.uga.miage.m1.controllers

import fr.uga.miage.m1.endpoints.ReferenceEndpoints
import fr.uga.miage.m1.responses.ReferenceResponse
import fr.uga.miage.m1.services.ReferenceService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RestController

@RestController
class ReferenceController(
    private val service: ReferenceService
) : ReferenceEndpoints {

    override fun getAllReferences(cis: Long?): ResponseEntity<Collection<ReferenceResponse>> =
        ResponseEntity.ok(service.getAll(cis))
}
