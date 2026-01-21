package fr.uga.miage.m1.adapters.out.jpa

import com.htech.data.jpa.reactive.repository.ReactiveJpaRepository
import fr.uga.miage.m1.models.LigneCommandeEntity
import org.springframework.data.jpa.repository.Modifying
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import reactor.core.publisher.Mono

interface JpaLigneCommandeRepository : ReactiveJpaRepository<LigneCommandeEntity, Long> {

    @Query("""
        SELECT l FROM LigneCommandeEntity l
        WHERE l.commande.nCommande = :commandeId 
        AND l.reference.cip = :cip
    """)
    fun findByCommandeIdAndCip(
        @Param("commandeId") commandeId: Long,
        @Param("cip") cip: Long
    ): Mono<LigneCommandeEntity>

    @Query("""
        SELECT COALESCE(MAX(l.idLigneCommande), 0) FROM LigneCommandeEntity l
    """)
    fun findMaxId(): Mono<Long>

    @Modifying
    @Query("""
        UPDATE LigneCommandeEntity l 
        SET l.quantite = :quantite 
        WHERE l.idLigneCommande = :ligneId 
        AND l.commande IN (
            SELECT c FROM CommandeEntity c 
            WHERE c.employe.email = :email
        )
    """)
    fun updateQuantiteByIdAndEmployeEmail(
        @Param("ligneId") ligneId: Long,
        @Param("email") email: String,
        @Param("quantite") quantite: Int
    ): Mono<Int>

    @Modifying
    @Query("""
        DELETE FROM LigneCommandeEntity l 
        WHERE l.idLigneCommande = :ligneId 
        AND l.commande IN (
            SELECT c FROM CommandeEntity c 
            WHERE c.employe.email = :email
        )
    """)
    fun deleteByIdAndEmployeEmail(
        @Param("ligneId") ligneId: Long,
        @Param("email") email: String
    ): Mono<Int>
}
