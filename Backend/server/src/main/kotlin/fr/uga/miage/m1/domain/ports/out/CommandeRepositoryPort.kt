package fr.uga.miage.m1.domain.ports.out

import fr.uga.miage.m1.domain.models.Commande
import fr.uga.miage.m1.domain.models.CommandeDetail
import fr.uga.miage.m1.domain.models.CommandeWithEmploye
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import reactor.core.publisher.Mono

interface CommandeRepositoryPort {
    fun findByEmployeEmail(email: String, pageable: Pageable, typeOnly: Boolean): Mono<Page<Commande>>
    fun findDetailByIdAndEmployeEmail(id: Long, email: String): Mono<CommandeDetail?>
    fun findByEtablissementSiret(siret: Long, pageable: Pageable): Mono<Page<CommandeWithEmploye>>
}
