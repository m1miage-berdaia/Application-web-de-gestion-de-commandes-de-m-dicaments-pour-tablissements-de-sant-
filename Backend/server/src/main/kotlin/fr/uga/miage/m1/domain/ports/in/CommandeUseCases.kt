package fr.uga.miage.m1.domain.ports.`in`

import fr.uga.miage.m1.domain.models.Commande
import fr.uga.miage.m1.domain.models.CommandeDetail
import fr.uga.miage.m1.domain.models.CommandeWithEmploye
import fr.uga.miage.m1.domain.models.FillPanierResult
import fr.uga.miage.m1.domain.models.ValidatePanierResult
import org.springframework.data.domain.Page
import reactor.core.publisher.Mono

interface CommandeUseCases {
    fun getCommandesByEmployeEmail(email: String, page: Int, size: Int, typeOnly: Boolean): Mono<Page<Commande>>
    fun getCommandeDetailById(id: Long, employeEmail: String): Mono<CommandeDetail>
    fun getCommandesByEtablissementSiret(siret: Long, page: Int, size: Int): Mono<Page<CommandeWithEmploye>>
    fun addToCart(employeEmail: String, cip: Long, quantite: Int): Mono<Pair<Long, Long>>
    fun setCommandeType(commandeId: Long, employeEmail: String, nomType: String): Mono<Unit>
    fun getPanierByEmployeEmail(email: String): Mono<CommandeDetail>
    fun fillPanierFromCommandeType(employeEmail: String, commandeTypeId: Long): Mono<FillPanierResult>
    fun validatePanier(employeEmail: String): Mono<ValidatePanierResult>


}
