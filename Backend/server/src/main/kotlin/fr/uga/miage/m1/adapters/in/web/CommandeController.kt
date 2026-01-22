package fr.uga.miage.m1.adapters.`in`.web

import fr.uga.miage.m1.common.Constants
import fr.uga.miage.m1.domain.ports.`in`.CommandeUseCases
import fr.uga.miage.m1.endpoints.CommandeEndpoints
import fr.uga.miage.m1.mappers.CommandeMapper
import fr.uga.miage.m1.request.AddToCartRequest
import fr.uga.miage.m1.request.SetCommandeTypeRequest
import fr.uga.miage.m1.responses.*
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
            .map { ResponseEntity.ok(it) }
    }

    override fun getCommandeById(
        userDetails: UserDetails,
        id: Long
    ): Mono<ResponseEntity<CommandeDetailResponse>> {
        return commandeUseCases.getCommandeDetailById(id, userDetails.username)
            .map { with(commandeMapper) { it.toDetailResponse() } }
            .map { ResponseEntity.ok(it) }
            .defaultIfEmpty(ResponseEntity.notFound().build())
    }

    override fun addToCart(
        userDetails: UserDetails,
        request: AddToCartRequest
    ): Mono<ResponseEntity<AddToCartResponse>> {
        return commandeUseCases.addToCart(userDetails.username, request.cip, request.quantite)
            .map { (commandeId, lineId) ->
                AddToCartResponse(
                    message = Constants.Messages.PRODUCT_ADDED_TO_CART,
                    nCommande = commandeId,
                    idLigneCommande = lineId
                )
            }
            .map { ResponseEntity.ok(it) }
    }

    override fun setCommandeType(
        userDetails: UserDetails,
        id: Long,
        request: SetCommandeTypeRequest
    ): Mono<ResponseEntity<SetCommandeTypeResponse>> {
        return commandeUseCases.setCommandeType(id, userDetails.username, request.nomType)
            .map {
                SetCommandeTypeResponse(
                    message = Constants.Messages.COMMAND_CONVERTED_TO_TYPE,
                    nCommande = id,
                    nomType = request.nomType
                )
            }
            .map { ResponseEntity.ok(it) }
    }

    override fun getMyPanier(userDetails: UserDetails): Mono<ResponseEntity<CommandeDetailResponse>> {
        return commandeUseCases.getPanierByEmployeEmail(userDetails.username)
            .map { with(commandeMapper) { it.toDetailResponse() } }
            .map { ResponseEntity.ok(it) }
            .defaultIfEmpty(ResponseEntity.notFound().build())
    }

    override fun fillPanierFromType(
        userDetails: UserDetails,
        commandeTypeId: Long
    ): Mono<ResponseEntity<FillPanierFromTypeResponse>> {
        return commandeUseCases.fillPanierFromCommandeType(userDetails.username, commandeTypeId)
            .map { with(commandeMapper) { it.toResponse() } }
            .map { ResponseEntity.ok(it) }
    }
    override fun validatePanier(userDetails: UserDetails): Mono<ResponseEntity<ValidatePanierResponse>> {
        return commandeUseCases.validatePanier(userDetails.username)
            .map { result ->
                with(commandeMapper) {
                    result.toValidatePanierResponse()
                }
            }
            .map { response -> ResponseEntity.ok(response) }
    }

}
