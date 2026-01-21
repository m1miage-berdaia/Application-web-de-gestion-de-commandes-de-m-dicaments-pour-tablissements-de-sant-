package fr.uga.miage.m1.adapters.`in`.web

import fr.uga.miage.m1.domain.ports.`in`.CommandeUseCases
import fr.uga.miage.m1.responses.FillPanierFromTypeResponse
import fr.uga.miage.m1.endpoints.CommandeEndpoints
import fr.uga.miage.m1.mappers.CommandeMapper
import fr.uga.miage.m1.request.AddToCartRequest
import fr.uga.miage.m1.request.SetCommandeTypeRequest
import fr.uga.miage.m1.responses.AddToCartResponse
import fr.uga.miage.m1.responses.CommandeDetailResponse
import fr.uga.miage.m1.responses.CommandeResponse
import fr.uga.miage.m1.responses.PageResponse
import fr.uga.miage.m1.responses.SetCommandeTypeResponse
import org.springframework.http.ResponseEntity
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono

@RestController
class CommandeController(
    private val commandeUseCases: CommandeUseCases,
    private val commandeMapper: CommandeMapper
) : CommandeEndpoints {

    override fun getMyCommandes(
        userDetails: UserDetails,
        page: Int,
        size: Int,
        typeOnly: Boolean
    ): Mono<ResponseEntity<PageResponse<CommandeResponse>>> {
        return commandeUseCases.getCommandesByEmployeEmail(userDetails.username, page, size, typeOnly)
            .map { commandePage -> with(commandeMapper) { commandePage.toPageResponse() } }
            .map { pageResponse -> ResponseEntity.ok(pageResponse) }
    }

    override fun getCommandeById(
        userDetails: UserDetails,
        id: Long
    ): Mono<ResponseEntity<CommandeDetailResponse>> {
        return commandeUseCases.getCommandeDetailById(id, userDetails.username)
            .map { detail -> with(commandeMapper) { detail.toDetailResponse() } }
            .map { response -> ResponseEntity.ok(response) }
            .defaultIfEmpty(ResponseEntity.notFound().build())
    }

    override fun addToCart(
        userDetails: UserDetails,
        request: AddToCartRequest
    ): Mono<ResponseEntity<AddToCartResponse>> {
        return commandeUseCases.addToCart(userDetails.username, request.cip, request.quantite)
            .map { result ->
                AddToCartResponse(
                    message = "Produit ajouté au panier",
                    nCommande = result.first,
                    idLigneCommande = result.second
                )
            }
            .map { response -> ResponseEntity.ok(response) }
    }

    override fun setCommandeType(
        userDetails: UserDetails,
        id: Long,
        request: SetCommandeTypeRequest
    ): Mono<ResponseEntity<SetCommandeTypeResponse>> {
        return commandeUseCases.setCommandeType(id, userDetails.username, request.nomType)
            .map {
                SetCommandeTypeResponse(
                    message = "Commande convertie en type avec succès",
                    nCommande = id,
                    nomType = request.nomType
                )
            }
            .map { response -> ResponseEntity.ok(response) }
    }
    override fun getMyPanier(userDetails: UserDetails): Mono<ResponseEntity<CommandeDetailResponse>> {
        return commandeUseCases.getPanierByEmployeEmail(userDetails.username)
            .map { detail -> with(commandeMapper) { detail.toDetailResponse() } }
            .map { response -> ResponseEntity.ok(response) }
            .defaultIfEmpty(ResponseEntity.notFound().build())
    }
    override fun fillPanierFromType(
        userDetails: UserDetails,
        commandeTypeId: Long
    ): Mono<ResponseEntity<FillPanierFromTypeResponse>> {
        return commandeUseCases.fillPanierFromCommandeType(userDetails.username, commandeTypeId)
            .map { result -> with(commandeMapper) { result.toResponse() } }
            .map { response -> ResponseEntity.ok(response) }
    }


}
