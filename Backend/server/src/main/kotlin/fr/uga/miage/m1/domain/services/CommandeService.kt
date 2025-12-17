package fr.uga.miage.m1.usecases

import fr.uga.miage.m1.domain.models.Commande
import fr.uga.miage.m1.domain.models.CommandeDetail
import fr.uga.miage.m1.domain.models.CommandeWithEmploye
import fr.uga.miage.m1.domain.ports.`in`.CommandeUseCases
import fr.uga.miage.m1.domain.ports.out.CommandeRepositoryPort
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Service
import reactor.core.publisher.Mono

@Service
class CommandeService(
    private val commandeRepository: CommandeRepositoryPort
) : CommandeUseCases {

    override fun getCommandesByEmployeEmail(email: String, page: Int, size: Int, typeOnly: Boolean): Mono<Page<Commande>> {
        val pageable = PageRequest.of(page, size)
        return commandeRepository.findByEmployeEmail(email, pageable, typeOnly)
    }

    override fun getCommandeDetailById(id: Long, employeEmail: String): Mono<CommandeDetail> {
        return commandeRepository.findDetailByIdAndEmployeEmail(id, employeEmail)
            .flatMap { detail ->
                if (detail == null) {
                    Mono.empty()
                } else {
                    Mono.just(detail)
                }
            }
    }

    override fun getCommandesByEtablissementSiret(siret: Long, page: Int, size: Int): Mono<Page<CommandeWithEmploye>> {
        val pageable = PageRequest.of(page, size)
        return commandeRepository.findByEtablissementSiret(siret, pageable)
    }
}
