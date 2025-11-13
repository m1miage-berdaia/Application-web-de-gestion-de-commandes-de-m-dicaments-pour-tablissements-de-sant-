package fr.uga.miage.m1.endpoints

import fr.uga.miage.m1.responses.ReferenceResponse
import io.swagger.v3.oas.annotations.Operation
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/references")
interface ReferenceEndpoints {

    @Operation(summary = "Lister toutes les références")
    @GetMapping
    fun getAllReferences(
        @RequestParam(required = false) cis: Long?
    ): ResponseEntity<Collection<ReferenceResponse>>
}
