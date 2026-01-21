package fr.uga.miage.m1.endpoints

import fr.uga.miage.m1.request.UpdateLigneQuantiteRequest
import fr.uga.miage.m1.responses.DeleteLigneResponse
import fr.uga.miage.m1.responses.UpdateLigneQuantiteResponse
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.*
import reactor.core.publisher.Mono

@Tag(
    name = "Lignes de Commande",
    description = "Endpoints pour la gestion des lignes de commande du panier."
)
@RestController
@RequestMapping("/api/lignes")
interface LigneCommandeEndpoints {

    @Operation(
        summary = "Modifier la quantité d'une ligne de commande",
        description = """
            Met à jour la quantité d'une ligne de commande dans le panier de l'employé connecté.
            
            Seul l'employé propriétaire de la commande peut modifier ses lignes.
        """,
        security = [SecurityRequirement(name = "bearerAuth")]
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Quantité mise à jour avec succès."),
            ApiResponse(responseCode = "404", description = "Ligne de commande non trouvée."),
            ApiResponse(responseCode = "403", description = "Accès interdit (ligne d'un autre employé)."),
            ApiResponse(responseCode = "401", description = "Non authentifié.")
        ]
    )
    @PutMapping("/{id}/quantite")
    fun updateLigneQuantite(
        @AuthenticationPrincipal userDetails: UserDetails,
        @Parameter(description = "ID de la ligne de commande")
        @PathVariable id: Long,
        @Valid @RequestBody request: UpdateLigneQuantiteRequest
    ): Mono<ResponseEntity<UpdateLigneQuantiteResponse>>

    @Operation(
        summary = "Supprimer une ligne de commande",
        description = """
            Supprime une ligne de commande du panier de l'employé connecté.
            
            Seul l'employé propriétaire de la commande peut supprimer ses lignes.
        """,
        security = [SecurityRequirement(name = "bearerAuth")]
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Ligne supprimée avec succès."),
            ApiResponse(responseCode = "404", description = "Ligne de commande non trouvée."),
            ApiResponse(responseCode = "403", description = "Accès interdit (ligne d'un autre employé)."),
            ApiResponse(responseCode = "401", description = "Non authentifié.")
        ]
    )
    @DeleteMapping("/{id}")
    fun deleteLigne(
        @AuthenticationPrincipal userDetails: UserDetails,
        @Parameter(description = "ID de la ligne de commande")
        @PathVariable id: Long
    ): Mono<ResponseEntity<DeleteLigneResponse>>
}
