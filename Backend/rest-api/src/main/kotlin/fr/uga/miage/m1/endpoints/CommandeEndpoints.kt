package fr.uga.miage.m1.endpoints

import fr.uga.miage.m1.request.AddToCartRequest
import fr.uga.miage.m1.request.SetCommandeTypeRequest
import fr.uga.miage.m1.responses.AddToCartResponse
import fr.uga.miage.m1.responses.CommandeDetailResponse
import fr.uga.miage.m1.responses.CommandeResponse
import fr.uga.miage.m1.responses.FillPanierFromTypeResponse
import fr.uga.miage.m1.responses.PageResponse
import fr.uga.miage.m1.responses.SetCommandeTypeResponse
import fr.uga.miage.m1.responses.ValidatePanierResponse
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
    @Operation(
        summary = "Récupérer mon panier",
        description = """
        Récupère le panier actif (PANIER) de l'employé connecté avec toutes ses lignes.
        
        - Si aucun panier n'existe, retourne 404
        - Retourne uniquement la commande avec etat = PANIER
    """,
        security = [SecurityRequirement(name = "bearerAuth")]
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Panier récupéré avec succès."),
            ApiResponse(responseCode = "404", description = "Aucun panier actif."),
            ApiResponse(responseCode = "401", description = "Non authentifié.")
        ]
    )
    @GetMapping("/panier")
    fun getMyPanier(
        @AuthenticationPrincipal userDetails: UserDetails
    ): Mono<ResponseEntity<CommandeDetailResponse>>
    @Operation(
        summary = "Remplir le panier à partir d'un type de commande",
        description = """
        Copie toutes les lignes d'un type de commande (template) dans le panier actif de l'employé.
        
        - Le type de commande doit appartenir à l'employé connecté
        - Le type de commande doit avoir un nomType (être un template)
        - Si le panier n'existe pas, il sera créé automatiquement
        - Si un produit existe déjà dans le panier, les quantités seront additionnées
        - Sinon, une nouvelle ligne sera créée
    """,
        security = [SecurityRequirement(name = "bearerAuth")]
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Panier rempli avec succès."),
            ApiResponse(responseCode = "404", description = "Type de commande introuvable."),
            ApiResponse(responseCode = "403", description = "Type de commande appartient à un autre employé."),
            ApiResponse(responseCode = "400", description = "La commande n'est pas un type (nomType null)."),
            ApiResponse(responseCode = "401", description = "Non authentifié.")
        ]
    )
    @PostMapping("/panier/fill-from-type/{commandeTypeId}")
    fun fillPanierFromType(
        @AuthenticationPrincipal userDetails: UserDetails,
        @Parameter(description = "ID du type de commande (template)")
        @PathVariable commandeTypeId: Long
    ): Mono<ResponseEntity<FillPanierFromTypeResponse>>
    @Operation(
        summary = "Valider mon panier",
        description = """
        Valide le panier actif de l'employé et le transforme en commande EN_COURS.
        
        Actions effectuées :
        - Change l'état du panier : PANIER → EN_COURS
        - Réserve le stock logique pour chaque produit (atomic)
        - Calcule la quantité livrable en fonction du stock physique
        - Crée une livraison prévue pour dans 7 jours
        - Tout en une seule transaction (rollback si erreur)
    """,
        security = [SecurityRequirement(name = "bearerAuth")]
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Panier validé avec succès."),
            ApiResponse(responseCode = "404", description = "Aucun panier actif trouvé."),
            ApiResponse(responseCode = "400", description = "Le panier est vide."),
            ApiResponse(responseCode = "401", description = "Non authentifié.")
        ]
    )
    @PostMapping("/panier/validate")
    fun validatePanier(
        @AuthenticationPrincipal userDetails: UserDetails
    ): Mono<ResponseEntity<ValidatePanierResponse>>


}
