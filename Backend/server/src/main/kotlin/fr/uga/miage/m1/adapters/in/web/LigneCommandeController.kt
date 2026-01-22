package fr.uga.miage.m1.adapters.`in`.web

import fr.uga.miage.m1.common.Constants
import fr.uga.miage.m1.common.extensions.mapToOkResponse
import fr.uga.miage.m1.common.extensions.toOkResponse
import fr.uga.miage.m1.domain.ports.`in`.LigneCommandeUseCases
import fr.uga.miage.m1.endpoints.LigneCommandeEndpoints
import fr.uga.miage.m1.request.UpdateLigneQuantiteRequest
import fr.uga.miage.m1.responses.DeleteLigneResponse
import fr.uga.miage.m1.responses.UpdateLigneQuantiteResponse
import org.springframework.http.ResponseEntity
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono

@RestController
class LigneCommandeController(
    private val ligneCommandeUseCases: LigneCommandeUseCases
) : LigneCommandeEndpoints {

    override fun updateLigneQuantite(
        userDetails: UserDetails,
        id: Long,
        request: UpdateLigneQuantiteRequest
    ): Mono<ResponseEntity<UpdateLigneQuantiteResponse>> {
        return ligneCommandeUseCases.updateLigneQuantite(id, userDetails.username, request.quantite)
            .mapToOkResponse {
                UpdateLigneQuantiteResponse(
                    message = Constants.Messages.QUANTITY_UPDATED,
                    idLigneCommande = id,
                    nouvelleQuantite = request.quantite
                )
            }
            .defaultIfEmpty(ResponseEntity.notFound().build())
    }

    override fun deleteLigne(
        userDetails: UserDetails,
        id: Long
    ): Mono<ResponseEntity<DeleteLigneResponse>> {
        return ligneCommandeUseCases.deleteLigne(id, userDetails.username)
            .mapToOkResponse {
                DeleteLigneResponse(
                    message = Constants.Messages.LINE_DELETED,
                    idLigneCommande = id
                )
            }
            .defaultIfEmpty(ResponseEntity.notFound().build())
    }
}
