package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.models.ReferenceEntity
import org.hibernate.reactive.stage.Stage
import org.springframework.stereotype.Repository
import reactor.core.publisher.Mono

@Repository
class JpaReferenceRepositoryImpl(
    private val sessionFactory: Stage.SessionFactory
) {

    fun findByIdWithDetails(cip: Long): Mono<ReferenceEntity> {
        return Mono.fromCompletionStage(
            sessionFactory.withSession { session ->
                session.createQuery<ReferenceEntity>(
                    """
                    SELECT DISTINCT r FROM ReferenceEntity r
                    LEFT JOIN FETCH r.specialite s
                    LEFT JOIN FETCH s.substances
                    LEFT JOIN FETCH s.groupeGenerique
                    WHERE r.cip = :cip
                    """.trimIndent(),
                    ReferenceEntity::class.java
                )
                    .setParameter("cip", cip)
                    .singleResultOrNull
            }
        )
    }
}
