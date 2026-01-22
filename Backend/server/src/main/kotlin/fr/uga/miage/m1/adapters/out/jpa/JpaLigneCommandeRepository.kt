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
    @Modifying
    @Query(value = """
    MERGE INTO BERDAIA.ligne_commande_entity t
    USING (
        SELECT 
            :commandeId as n_commande,
            :cip as cip,
            :quantite as quantite,
            :prixAchat as prixdachat
        FROM dual
    ) s
    ON (t.n_commande = s.n_commande AND t.cip = s.cip)
    WHEN MATCHED THEN
        UPDATE SET t.quantite = t.quantite + s.quantite
    WHEN NOT MATCHED THEN
        INSERT (id_ligne_commande, n_commande, cip, quantite, prixdachat, livrable)
        VALUES (
            (SELECT COALESCE(MAX(id_ligne_commande), 0) + 1 FROM BERDAIA.ligne_commande_entity),
            s.n_commande,
            s.cip,
            s.quantite,
            s.prixdachat,
            0
        )
""", nativeQuery = true)
    fun upsertLigneCommande(
        @Param("commandeId") commandeId: Long,
        @Param("cip") cip: Long,
        @Param("quantite") quantite: Int,
        @Param("prixAchat") prixAchat: Double
    ): Mono<Int>
    @Modifying
    @Query("""
    UPDATE LigneCommandeEntity l
    SET l.livrable = :livrable
    WHERE l.idLigneCommande = :ligneId
""")
    fun updateLivrable(
        @Param("ligneId") ligneId: Long,
        @Param("livrable") livrable: Int
    ): Mono<Int>


}
