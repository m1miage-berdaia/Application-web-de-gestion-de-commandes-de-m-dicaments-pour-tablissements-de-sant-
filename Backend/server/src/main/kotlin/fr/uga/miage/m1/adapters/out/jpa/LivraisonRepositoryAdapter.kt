package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.domain.ports.out.LivraisonRepositoryPort
import fr.uga.miage.m1.models.LigneCommandeEntity
import fr.uga.miage.m1.models.LivraisonEntity
import org.springframework.stereotype.Component
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono
import java.time.LocalDate

@Component
class LivraisonRepositoryAdapter(
    private val jpaLivraisonRepository: JpaLivraisonRepository,
    private val jpaLigneCommandeRepository: JpaLigneCommandeRepository
) : LivraisonRepositoryPort {

    override fun createLivraison(dateLivraison: LocalDate, ligneIds: List<Long>): Mono<Long> {
        return jpaLivraisonRepository.findMaxId()
            .flatMap { maxId ->
                val newId = maxId + 1

                Flux.fromIterable(ligneIds)
                    .flatMap { ligneId ->
                        jpaLigneCommandeRepository.findById<LigneCommandeEntity>(ligneId)
                    }
                    .collectList()
                    .flatMap { lignes ->
                        val livraison = LivraisonEntity(
                            idLivraison = newId,
                            dateLivraison = dateLivraison,
                            lignesCommande = lignes.toSet()
                        )
                        jpaLivraisonRepository.save<LivraisonEntity>(livraison)
                            .map { it.idLivraison }
                    }
            }
    }
}
