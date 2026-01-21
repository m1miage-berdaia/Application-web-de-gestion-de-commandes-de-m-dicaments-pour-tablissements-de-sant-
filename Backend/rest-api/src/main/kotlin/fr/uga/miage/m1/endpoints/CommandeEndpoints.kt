package fr.uga.miage.m1.endpoints

import fr.uga.miage.m1.request.AddToCartRequest
import fr.uga.miage.m1.request.SetCommandeTypeRequest
import fr.uga.miage.m1.responses.AddToCartResponse
import fr.uga.miage.m1.responses.CommandeDetailResponse
import fr.uga.miage.m1.responses.CommandeResponse
import fr.uga.miage.m1.responses.PageResponse
import fr.uga.miage.m1.responses.SetCommandeTypeResponse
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
    name = "Commandes",
    description = "Endpoints pour la gestion des commandes de l'employé connecté."
)
@RestController
@RequestMapping("/api/commandes")
interface CommandeEndpoints {

    @Operation(
        summary = "Récupérer mes commandes",
        description = """
            Récupère la liste paginée des commandes de l'employé connecté.
            
            - Si 'nomType' est présent : il s'agit d'un type de commande avec son nom
            - Si 'nomType' est null : il s'agit d'une commande régulière
            
            Filtrage :
            - typeOnly=true : renvoie uniquement les types de commandes (nomType != null)
            - typeOnly=false ou absent : renvoie toutes les commandes
        """,
        security = [SecurityRequirement(name = "bearerAuth")]
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Liste des commandes récupérée avec succès."),
            ApiResponse(responseCode = "401", description = "Non authentifié.")
        ]
    )
    @GetMapping
    fun getMyCommandes(
        @AuthenticationPrincipal userDetails: UserDetails,
        @Parameter(description = "Numéro de page (commence à 0)")
        @RequestParam(defaultValue = "0") page: Int,
        @Parameter(description = "Taille de la page")
        @RequestParam(defaultValue = "15") size: Int,
        @Parameter(description = "Filtrer uniquement les types de commandes (nomType != null)")
        @RequestParam(defaultValue = "false") typeOnly: Boolean
    ): Mono<ResponseEntity<PageResponse<CommandeResponse>>>

    @Operation(
        summary = "Récupérer une commande par ID",
        description = "Récupère les détails complets d'une commande (avec lignes de commande) de l'employé connecté.",
        security = [SecurityRequirement(name = "bearerAuth")]
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Détails de la commande récupérés avec succès."),
            ApiResponse(responseCode = "404", description = "Commande non trouvée."),
            ApiResponse(responseCode = "403", description = "Accès interdit (commande d'un autre employé)."),
            ApiResponse(responseCode = "401", description = "Non authentifié.")
        ]
    )
    @GetMapping("/{id}")
    fun getCommandeById(
        @AuthenticationPrincipal userDetails: UserDetails,
        @Parameter(description = "ID de la commande")
        @PathVariable id: Long
    ): Mono<ResponseEntity<CommandeDetailResponse>>

    @Operation(
        summary = "Ajouter un produit au panier",
        description = """
            Ajoute un produit (référence) au panier de l'employé connecté.
            
            - Si l'employé n'a pas de panier actif (PANIER), il sera créé automatiquement
            - Si le produit existe déjà dans le panier, la quantité sera ajoutée à la ligne existante
            - Sinon, une nouvelle ligne de commande sera créée
            
            La validation du stock n'est pas effectuée lors de l'ajout au panier.
        """,
        security = [SecurityRequirement(name = "bearerAuth")]
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Produit ajouté au panier avec succès."),
            ApiResponse(responseCode = "404", description = "Référence introuvable."),
            ApiResponse(responseCode = "401", description = "Non authentifié.")
        ]
    )
    @PostMapping("/panier/lignes")
    fun addToCart(
        @AuthenticationPrincipal userDetails: UserDetails,
        @Valid @RequestBody request: AddToCartRequest
    ): Mono<ResponseEntity<AddToCartResponse>>

    @Operation(
        summary = "Convertir une commande en type de commande",
        description = """
            Définit le champ 'nomType' d'une commande pour la transformer en type de commande (modèle/template).
            
            Une commande avec 'nomType' non null est considérée comme un type de commande réutilisable.
            Seul l'employé propriétaire de la commande peut effectuer cette opération.
        """,
        security = [SecurityRequirement(name = "bearerAuth")]
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Commande convertie en type avec succès."),
            ApiResponse(responseCode = "404", description = "Commande non trouvée."),
            ApiResponse(responseCode = "403", description = "Accès interdit (commande d'un autre employé)."),
            ApiResponse(responseCode = "401", description = "Non authentifié.")
        ]
    )
    @PutMapping("/{id}/type")
    fun setCommandeType(
        @AuthenticationPrincipal userDetails: UserDetails,
        @Parameter(description = "ID de la commande")
        @PathVariable id: Long,
        @Valid @RequestBody request: SetCommandeTypeRequest
    ): Mono<ResponseEntity<SetCommandeTypeResponse>>
}
