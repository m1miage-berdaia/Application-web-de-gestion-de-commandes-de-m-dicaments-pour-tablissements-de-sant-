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
}
