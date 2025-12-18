package fr.uga.miage.m1.endpoints

import fr.uga.miage.m1.responses.CommandeWithEmployeResponse
import fr.uga.miage.m1.responses.PageResponse
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.*
import reactor.core.publisher.Mono

@Tag(
    name = "Établissements",
    description = "Endpoints pour la gestion des commandes par établissement."
)
@RestController
@RequestMapping("/api/etablissements")
interface EtablissementEndpoints {

    @Operation(
        summary = "Récupérer les commandes d'un établissement",
        description = "Récupère toutes les commandes de tous les employés d'un établissement spécifique (par SIRET).",
        security = [SecurityRequirement(name = "bearerAuth")]
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Liste des commandes récupérée avec succès."),
            ApiResponse(responseCode = "404", description = "Établissement non trouvé."),
            ApiResponse(responseCode = "401", description = "Non authentifié.")
        ]
    )
    @GetMapping("/{siret}/commandes")
    fun getEtablissementCommandes(
        @AuthenticationPrincipal userDetails: UserDetails,
        @Parameter(description = "SIRET de l'établissement")
        @PathVariable siret: Long,
        @Parameter(description = "Numéro de page (commence à 0)")
        @RequestParam(defaultValue = "0") page: Int,
        @Parameter(description = "Taille de la page")
        @RequestParam(defaultValue = "15") size: Int
    ): Mono<ResponseEntity<PageResponse<CommandeWithEmployeResponse>>>
}
