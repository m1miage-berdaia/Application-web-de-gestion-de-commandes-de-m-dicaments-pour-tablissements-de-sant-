package fr.uga.miage.m1.adapters.`in`.web

import fr.uga.miage.m1.domain.ports.`in`.CommandeUseCases
import fr.uga.miage.m1.endpoints.EtablissementEndpoints
import fr.uga.miage.m1.mappers.CommandeMapper
import fr.uga.miage.m1.responses.CommandeWithEmployeResponse
import fr.uga.miage.m1.responses.PageResponse
import org.springframework.http.ResponseEntity
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono

@RestController
class EtablissementController(
    private val commandeUseCases: CommandeUseCases,
    private val commandeMapper: CommandeMapper
) : EtablissementEndpoints {

    override fun getEtablissementCommandes(
        userDetails: UserDetails,
        siret: Long,
        page: Int,
        size: Int
    ): Mono<ResponseEntity<PageResponse<CommandeWithEmployeResponse>>> {
        return commandeUseCases.getCommandesByEtablissementSiret(siret, page, size)
            .map { commandePage -> with(commandeMapper) { commandePage.toPageWithEmployeResponse() } }
            .map { pageResponse -> ResponseEntity.ok(pageResponse) }
    }
}
