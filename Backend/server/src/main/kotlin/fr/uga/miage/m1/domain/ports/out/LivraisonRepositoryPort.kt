package fr.uga.miage.m1.domain.ports.out

import reactor.core.publisher.Mono
import java.time.LocalDate

interface LivraisonRepositoryPort {
    fun createLivraison(dateLivraison: LocalDate, ligneIds: List<Long>): Mono<Long>
}
