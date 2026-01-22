package fr.uga.miage.m1.adapters.out.jpa

import com.htech.data.jpa.reactive.repository.ReactiveJpaRepository
import fr.uga.miage.m1.models.LivraisonEntity
import org.springframework.data.jpa.repository.Query
import reactor.core.publisher.Mono

interface JpaLivraisonRepository : ReactiveJpaRepository<LivraisonEntity, Long> {

    @Query("SELECT COALESCE(MAX(l.idLivraison), 0) FROM LivraisonEntity l")
    fun findMaxId(): Mono<Long>
}
