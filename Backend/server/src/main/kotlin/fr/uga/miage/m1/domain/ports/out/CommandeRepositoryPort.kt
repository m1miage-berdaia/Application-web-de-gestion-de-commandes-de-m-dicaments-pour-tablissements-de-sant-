package fr.uga.miage.m1.domain.ports.out

import fr.uga.miage.m1.domain.models.Commande
import fr.uga.miage.m1.domain.models.CommandeDetail
import fr.uga.miage.m1.domain.models.CommandeWithEmploye
import fr.uga.miage.m1.domain.models.CommandeWithLignesAndReferences
import fr.uga.miage.m1.domain.models.PanierInfo
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import reactor.core.publisher.Mono

interface CommandeRepositoryPort {
    fun findByEmployeEmail(email: String, pageable: Pageable, typeOnly: Boolean): Mono<Page<Commande>>
    fun findDetailByIdAndEmployeEmail(id: Long, email: String): Mono<CommandeDetail>
    fun findByEtablissementSiret(siret: Long, pageable: Pageable): Mono<Page<CommandeWithEmploye>>
    fun findOrCreatePanierByEmployeEmail(email: String): Mono<PanierInfo>
    fun updateCommandeType(commandeId: Long, employeEmail: String, nomType: String): Mono<Unit>
    fun findPanierDetailByEmployeEmail(email: String): Mono<CommandeDetail>
    fun updateCommandeEtat(commandeId: Long, etat: String): Mono<Unit>
    fun findPanierWithLignesAndReferences(employeEmail: String): Mono<CommandeWithLignesAndReferences>

}
