package fr.uga.miage.m1.domain.ports.out

import fr.uga.miage.m1.domain.models.LigneCommandeSimple
import reactor.core.publisher.Mono

interface LigneCommandeRepositoryPort {
    fun findByCommandeIdAndCip(commandeId: Long, cip: Long): Mono<LigneCommandeSimple>
    fun updateQuantite(idLigneCommande: Long, quantite: Int): Mono<Unit>
    fun createLigneCommande(commandeId: Long, cip: Long, quantite: Int, prixAchat: Double): Mono<Long>
    fun updateLigneQuantiteByIdAndEmployeEmail(ligneId: Long, employeEmail: String, quantite: Int): Mono<Unit>
    fun deleteLigneByIdAndEmployeEmail(ligneId: Long, employeEmail: String): Mono<Unit>
    fun upsertLigneCommande(commandeId: Long, cip: Long, quantite: Int, prixAchat: Double): Mono<String>
    fun updateLivrableByLigneId(ligneId: Long, livrable: Int): Mono<Unit>

}
