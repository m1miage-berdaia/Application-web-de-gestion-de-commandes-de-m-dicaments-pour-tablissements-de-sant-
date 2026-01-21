package fr.uga.miage.m1.adapters.out.jpa

import com.htech.data.jpa.reactive.repository.ReactiveJpaRepository
import fr.uga.miage.m1.models.PrescriptionEntity
import fr.uga.miage.m1.models.ReferenceEntity
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono

interface JpaReferenceRepository : ReactiveJpaRepository<ReferenceEntity, Long> {

    @Query(value = """
        SELECT * FROM (
            SELECT r.*, 
                   ROW_NUMBER() OVER (ORDER BY r.CIP) as row_num
            FROM BERDAIA.REFERENCE_ENTITY r
        )
        WHERE row_num > :offset AND row_num <= :limit
    """, nativeQuery = true)
    fun findAllPaginated(
        @Param("offset") offset: Long,
        @Param("limit") limit: Long
    ): Flux<ReferenceEntity>

    @Query("SELECT COUNT(r) FROM ReferenceEntity r")
    fun countAll(): Mono<Long>

    @Query("""
        SELECT DISTINCT r FROM ReferenceEntity r
        LEFT JOIN FETCH r.specialite s
        LEFT JOIN FETCH s.substances
        LEFT JOIN FETCH s.groupeGenerique
        WHERE r.cip = :cip
    """)
    fun findByIdWithDetails(@Param("cip") cip: Long): Mono<ReferenceEntity>

    @Query("""
        SELECT p FROM ReferenceEntity r
        JOIN r.specialite s
        JOIN s.prescriptions p
        WHERE r.cip = :cip
    """)
    fun findPrescriptionsByCip(@Param("cip") cip: Long): Flux<PrescriptionEntity>

    @Query(value = """
        SELECT *
        FROM (
            SELECT r.*, ROW_NUMBER() OVER (ORDER BY r.CIP) rn
            FROM REFERENCE_ENTITY r
            JOIN SPECIALITE_ENTITY s ON s.CIS = r.CIS
            WHERE
                (
                    :q IS NULL OR :q = ''
                    OR CONTAINS(r.LIBELLE_REFERENCE, :q) > 0
                    OR CONTAINS(s.DESCRIPTION, :q) > 0
                    OR CONTAINS(s.FORME_PHARMACEUTIQUE, :q) > 0
                    OR CONTAINS(s.VOIE_D_ADMINISTRATION, :q) > 0
                )
                AND (
                    :generique = 0 OR s.TYPE_GENERIQUE <> 0
                )
                AND (
                    :horsStock = 0 OR r.STOCK_PHYSIQUE = 0
                )
                AND (
                    :disponible = 0 OR NOT EXISTS (
                        SELECT 1
                        FROM INDISPONIBILITE_ENTITY i
                        WHERE i.CIS = s.CIS
                          AND i.DATE_DEBUT <= SYSDATE
                          AND (i.DATE_FIN IS NULL OR i.DATE_FIN >= SYSDATE)
                    )
                )
        )
        WHERE rn > :offset AND rn <= :limit
    """, nativeQuery = true)
    fun searchPaginated(
        @Param("q") q: String?,
        @Param("generique") generique: Int,
        @Param("horsStock") horsStock: Int,
        @Param("disponible") disponible: Int,
        @Param("offset") offset: Long,
        @Param("limit") limit: Long
    ): Flux<ReferenceEntity>

    @Query(value = """
        SELECT COUNT(*)
        FROM REFERENCE_ENTITY r
        JOIN SPECIALITE_ENTITY s ON s.CIS = r.CIS
        WHERE
            (
                :q IS NULL OR :q = ''
                OR CONTAINS(r.LIBELLE_REFERENCE, :q) > 0
                OR CONTAINS(s.DESCRIPTION, :q) > 0
                OR CONTAINS(s.FORME_PHARMACEUTIQUE, :q) > 0
                OR CONTAINS(s.VOIE_D_ADMINISTRATION, :q) > 0
            )
            AND (:generique = 0 OR s.TYPE_GENERIQUE <> 0)
            AND (:horsStock = 0 OR r.STOCK_PHYSIQUE = 0)
            AND (
                :disponible = 0 OR NOT EXISTS (
                    SELECT 1 FROM INDISPONIBILITE_ENTITY i
                    WHERE i.CIS = s.CIS
                )
            )
    """, nativeQuery = true)
    fun countSearch(
        @Param("q") q: String?,
        @Param("generique") generique: Int,
        @Param("horsStock") horsStock: Int,
        @Param("disponible") disponible: Int
    ): Mono<Long>
}


