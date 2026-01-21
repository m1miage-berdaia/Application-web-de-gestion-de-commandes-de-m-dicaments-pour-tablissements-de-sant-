package fr.uga.miage.m1.adapters.`in`.web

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
            .map {
                UpdateLigneQuantiteResponse(
                    message = "Quantité mise à jour avec succès",
                    idLigneCommande = id,
                    nouvelleQuantite = request.quantite
                )
            }
            .map { response -> ResponseEntity.ok(response) }
            .defaultIfEmpty(ResponseEntity.notFound().build())
    }

    override fun deleteLigne(
        userDetails: UserDetails,
        id: Long
    ): Mono<ResponseEntity<DeleteLigneResponse>> {
        return ligneCommandeUseCases.deleteLigne(id, userDetails.username)
            .map {
                DeleteLigneResponse(
                    message = "Ligne de commande supprimée avec succès",
                    idLigneCommande = id
                )
            }
            .map { response -> ResponseEntity.ok(response) }
            .defaultIfEmpty(ResponseEntity.notFound().build())
    }
}
