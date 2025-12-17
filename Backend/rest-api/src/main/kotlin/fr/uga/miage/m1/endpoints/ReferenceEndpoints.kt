package fr.uga.miage.m1.endpoints

import fr.uga.miage.m1.responses.PageResponse
import fr.uga.miage.m1.responses.ReferenceResponse
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import reactor.core.publisher.Mono

@Tag(
    name = "Références",
    description = "Endpoints pour la gestion des références médicamenteuses."
)
@RestController
@RequestMapping("/api/references")
interface ReferenceEndpoints {

    @Operation(
        summary = "Récupérer toutes les références",
        description = "Récupère une liste paginée de toutes les références (15 par défaut)."
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Liste des références récupérée avec succès.")
        ]
    )
    @GetMapping
    fun getAllReferences(
        @Parameter(description = "Numéro de page (commence à 0)")
        @RequestParam(defaultValue = "0") page: Int,
        @Parameter(description = "Taille de la page")
        @RequestParam(defaultValue = "15") size: Int
    ): Mono<ResponseEntity<PageResponse<ReferenceResponse>>>
}
