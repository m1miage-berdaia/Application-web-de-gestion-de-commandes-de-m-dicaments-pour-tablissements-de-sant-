package fr.uga.miage.m1.domain.ports.`in`

import reactor.core.publisher.Mono

interface LigneCommandeUseCases {
    fun updateLigneQuantite(ligneId: Long, employeEmail: String, quantite: Int): Mono<Unit>
    fun deleteLigne(ligneId: Long, employeEmail: String): Mono<Unit>
}
