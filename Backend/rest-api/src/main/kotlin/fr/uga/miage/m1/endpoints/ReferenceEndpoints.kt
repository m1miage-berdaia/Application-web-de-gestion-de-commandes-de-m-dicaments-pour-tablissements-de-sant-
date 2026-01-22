package fr.uga.miage.m1.endpoints

import fr.uga.miage.m1.responses.PageResponse
import fr.uga.miage.m1.responses.PrescriptionResponse
import fr.uga.miage.m1.responses.ReferenceDetailResponse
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

    @Operation(
        summary = "Récupérer une référence par CIP",
        description = "Récupère les détails complets d'une référence avec sa spécialité, ses substances et son groupe générique."
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Référence récupérée avec succès."),
            ApiResponse(responseCode = "404", description = "Référence introuvable.")
        ]
    )
    @GetMapping("/{cip}")
    fun getReferenceById(
        @Parameter(description = "Code CIP de la référence")
        @PathVariable cip: Long
    ): Mono<ResponseEntity<ReferenceDetailResponse>>

    @Operation(
        summary = "Récupérer les prescriptions d'une référence",
        description = "Récupère toutes les conditions de prescription associées à une référence via sa spécialité."
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Prescriptions récupérées avec succès."),
            ApiResponse(responseCode = "404", description = "Référence introuvable.")
        ]
    )
    @GetMapping("/{cip}/prescriptions")
    fun getPrescriptionsByCip(
        @Parameter(description = "Code CIP de la référence")
        @PathVariable cip: Long
    ): Mono<ResponseEntity<List<PrescriptionResponse>>>

    @Operation(summary = "Recherche avec filtres")
    @GetMapping("/search")
    fun search(
        @RequestParam(name = "q", required = false) query: String?,
        @RequestParam(defaultValue = "false") isGeneric: Boolean,
        @RequestParam(defaultValue = "false") outOfStock: Boolean,
        @RequestParam(defaultValue = "false") available: Boolean,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "15") size: Int
    ): Mono<ResponseEntity<PageResponse<ReferenceResponse>>>
}