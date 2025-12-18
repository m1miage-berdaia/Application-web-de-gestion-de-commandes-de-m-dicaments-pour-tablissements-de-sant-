package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.domain.models.EmployeInfo
import fr.uga.miage.m1.models.enums.TypeEtablissement
import jakarta.persistence.Tuple
import org.hibernate.reactive.stage.Stage
import org.springframework.stereotype.Repository
import reactor.core.publisher.Mono

@Repository
class JpaEmployeRepositoryImpl(
    private val sessionFactory: Stage.SessionFactory
) {

    fun findInfoByEmail(email: String): Mono<EmployeInfo?> {
        return Mono.fromCompletionStage(
            sessionFactory.withSession { session ->
                session.createQuery(
                    """
                    SELECT e.idEmploye, e.nomEmploye, e.prenomEmploye, e.email, e.telephone,
                           et.siret, et.nomEtablissement, et.adresse, et.codePostal, et.type
                    FROM EmployeEntity e
                    JOIN e.etablissement et
                    WHERE e.email = :email
                    """.trimIndent(),
                    Tuple::class.java
                )
                    .setParameter("email", email)
                    .singleResultOrNull
                    .thenApply { tuple ->
                        if (tuple == null) {
                            null
                        } else {
                            EmployeInfo(
                                id = tuple.get(0, Long::class.java),
                                nom = tuple.get(1, String::class.java),
                                prenom = tuple.get(2, String::class.java),
                                email = tuple.get(3, String::class.java),
                                telephone = tuple.get(4, Int::class.java),
                                etablissementSiret = tuple.get(5, Long::class.java),
                                etablissementNom = tuple.get(6, String::class.java),
                                etablissementAdresse = tuple.get(7, String::class.java),
                                etablissementCodePostal = tuple.get(8, Int::class.java),
                                etablissementType = tuple.get(9, TypeEtablissement::class.java).name  // ✅ Get enum name
                            )
                        }
                    }
            }
        )
    }
}
