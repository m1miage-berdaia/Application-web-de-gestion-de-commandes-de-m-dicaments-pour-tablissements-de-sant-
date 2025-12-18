package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.domain.models.CommandeDetail
import fr.uga.miage.m1.domain.models.CommandeWithEmploye
import fr.uga.miage.m1.domain.models.LigneCommandeDetail
import fr.uga.miage.m1.models.enums.EtatCommande
import jakarta.persistence.Tuple
import org.hibernate.reactive.stage.Stage
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Repository
import reactor.core.publisher.Mono
import java.time.LocalDate

@Repository
class JpaCommandeRepositoryImpl(
    private val sessionFactory: Stage.SessionFactory
) {

    fun findByEmployeEmail(email: String, pageable: Pageable, typeOnly: Boolean): Mono<Page<CommandeDto>> {
        val whereClause = if (typeOnly) {
            "WHERE e.email = :email AND c.nomType IS NOT NULL"
        } else {
            "WHERE e.email = :email"
        }

        return Mono.fromCompletionStage(
            sessionFactory.withSession { session ->
                session.createQuery<Long>(
                    """
                    SELECT COUNT(c) FROM CommandeEntity c
                    JOIN c.employe e
                    $whereClause
                    """.trimIndent(),
                    Long::class.java
                )
                    .setParameter("email", email)
                    .singleResult
            }
        )
            .flatMap { totalCount ->
                Mono.fromCompletionStage(
                    sessionFactory.withSession { session ->
                        session.createQuery(
                            """
                        SELECT c.nCommande, c.description, c.nomType, c.dateCommande, c.etat
                        FROM CommandeEntity c
                        JOIN c.employe e
                        $whereClause
                        ORDER BY c.dateCommande DESC
                        """.trimIndent(),
                            Tuple::class.java
                        )
                            .setParameter("email", email)
                            .setFirstResult(pageable.offset.toInt())
                            .setMaxResults(pageable.pageSize)
                            .resultList
                            .thenApply { tuples ->
                                tuples.map { tuple ->
                                    CommandeDto(
                                        nCommande = tuple.get(0, Long::class.java),
                                        description = tuple.get(1, String::class.java),
                                        nomType = tuple.get(2, String::class.java),
                                        dateCommande = tuple.get(3, LocalDate::class.java),
                                        etat = tuple.get(4, EtatCommande::class.java)
                                    )
                                }
                            }
                    }
                )
                    .map { content ->
                        PageImpl(content, pageable, totalCount) as Page<CommandeDto>
                    }
            }
    }

    fun findDetailByIdAndEmployeEmail(id: Long, email: String): Mono<CommandeDetail?> {
        return Mono.fromCompletionStage(
            sessionFactory.withSession { session ->
                session.createQuery(
                    """
                    SELECT c.nCommande, c.description, c.nomType, c.dateCommande, c.etat
                    FROM CommandeEntity c
                    JOIN c.employe e
                    WHERE c.nCommande = :id AND e.email = :email
                    """.trimIndent(),
                    Tuple::class.java
                )
                    .setParameter("id", id)
                    .setParameter("email", email)
                    .singleResultOrNull
                    .thenCompose { commandeTuple ->
                        if (commandeTuple == null) {
                            return@thenCompose null
                        }

                        session.createQuery(
                            """
                        SELECT l.idLigneCommande, l.quantite, l.prixDAchat, l.livrable,
                               r.cip, r.libelleReference, r.prix
                        FROM LigneCommandeEntity l
                        JOIN l.reference r
                        WHERE l.commande.nCommande = :id
                        """.trimIndent(),
                            Tuple::class.java
                        )
                            .setParameter("id", id)
                            .resultList
                            .thenApply { ligneTuples ->
                                CommandeDetail(
                                    nCommande = commandeTuple.get(0, Long::class.java),
                                    description = commandeTuple.get(1, String::class.java),
                                    nomType = commandeTuple.get(2, String::class.java),
                                    dateCommande = commandeTuple.get(3, LocalDate::class.java),
                                    etat = commandeTuple.get(4, EtatCommande::class.java).name,
                                    lignes = ligneTuples.map { ligneTuple ->
                                        LigneCommandeDetail(
                                            idLigneCommande = ligneTuple.get(0, Long::class.java),
                                            quantite = ligneTuple.get(1, Int::class.java),
                                            prixDAchat = ligneTuple.get(2, Double::class.java),
                                            livrable = ligneTuple.get(3, Int::class.java),
                                            referenceCip = ligneTuple.get(4, Long::class.java),
                                            referenceLibelle = ligneTuple.get(5, String::class.java),
                                            referencePrix = ligneTuple.get(6, Double::class.java)
                                        )
                                    }
                                )
                            }
                    }
            }
        )
    }
    fun findByEtablissementSiret(siret: Long, pageable: Pageable): Mono<Page<CommandeWithEmploye>> {
        // Count first
        return Mono.fromCompletionStage(
            sessionFactory.withSession { session ->
                session.createQuery<Long>(
                    """
                    SELECT COUNT(c) FROM CommandeEntity c
                    JOIN c.employe e
                    JOIN e.etablissement et
                    WHERE et.siret = :siret
                    """.trimIndent(),
                    Long::class.java
                )
                    .setParameter("siret", siret)
                    .singleResult
            }
        )
            .flatMap { totalCount ->
                // Then get content
                Mono.fromCompletionStage(
                    sessionFactory.withSession { session ->
                        session.createQuery(
                            """
                        SELECT c.nCommande, c.description, c.nomType, c.dateCommande, c.etat,
                               e.nomEmploye, e.prenomEmploye
                        FROM CommandeEntity c
                        JOIN c.employe e
                        JOIN e.etablissement et
                        WHERE et.siret = :siret
                        ORDER BY c.dateCommande DESC
                        """.trimIndent(),
                            Tuple::class.java
                        )
                            .setParameter("siret", siret)
                            .setFirstResult(pageable.offset.toInt())
                            .setMaxResults(pageable.pageSize)
                            .resultList
                            .thenApply { tuples ->
                                tuples.map { tuple ->
                                    CommandeWithEmploye(
                                        nCommande = tuple.get(0, Long::class.java),
                                        description = tuple.get(1, String::class.java),
                                        nomType = tuple.get(2, String::class.java),
                                        dateCommande = tuple.get(3, LocalDate::class.java),
                                        etat = tuple.get(4, EtatCommande::class.java).name,
                                        employeNom = tuple.get(5, String::class.java),
                                        employePrenom = tuple.get(6, String::class.java)
                                    )
                                }
                            }
                    }
                )
                    .map { content ->
                        PageImpl(content, pageable, totalCount) as Page<CommandeWithEmploye>
                    }
            }}
}
