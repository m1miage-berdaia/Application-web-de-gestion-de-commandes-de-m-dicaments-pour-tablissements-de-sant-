package fr.uga.miage.m1.adapters.out.jpa

import com.htech.data.jpa.reactive.repository.ReactiveJpaRepository
import fr.uga.miage.m1.models.CommandeEntity
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono

interface JpaCommandeRepository : ReactiveJpaRepository<CommandeEntity, Long> {

    @Query("""
        SELECT c FROM CommandeEntity c
        JOIN FETCH c.employe e
        WHERE e.email = :email 
        AND (:typeOnly = false OR c.nomType IS NOT NULL)
        ORDER BY c.dateCommande DESC
    """)
    fun findByEmployeEmailFiltered(
        @Param("email") email: String,
        @Param("typeOnly") typeOnly: Boolean
    ): Flux<CommandeEntity>

    @Query("""
        SELECT COUNT(c) FROM CommandeEntity c
        JOIN c.employe e
        WHERE e.email = :email 
        AND (:typeOnly = false OR c.nomType IS NOT NULL)
    """)
    fun countByEmployeEmailFiltered(
        @Param("email") email: String,
        @Param("typeOnly") typeOnly: Boolean
    ): Mono<Long>

    @Query("""
        SELECT DISTINCT c FROM CommandeEntity c
        LEFT JOIN FETCH c.lignes l
        LEFT JOIN FETCH l.reference r
        LEFT JOIN FETCH l.livraisons liv
        JOIN c.employe e
        WHERE c.nCommande = :id AND e.email = :email
    """)
    fun findDetailByIdAndEmployeEmail(
        @Param("id") id: Long,
        @Param("email") email: String
    ): Mono<CommandeEntity>

    @Query("""
        SELECT c FROM CommandeEntity c
        JOIN FETCH c.employe e
        JOIN e.etablissement et
        WHERE et.siret = :siret
        ORDER BY c.dateCommande DESC
    """)
    fun findByEtablissementSiret(
        @Param("siret") siret: Long
    ): Flux<CommandeEntity>

    @Query("""
        SELECT COUNT(c) FROM CommandeEntity c
        JOIN c.employe e
        JOIN e.etablissement et
        WHERE et.siret = :siret
    """)
    fun countByEtablissementSiret(@Param("siret") siret: Long): Mono<Long>
}
