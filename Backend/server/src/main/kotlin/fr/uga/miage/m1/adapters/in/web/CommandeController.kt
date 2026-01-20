package fr.uga.miage.m1.adapters.`in`.web

import fr.uga.miage.m1.domain.ports.`in`.CommandeUseCases
import fr.uga.miage.m1.endpoints.CommandeEndpoints
import fr.uga.miage.m1.mappers.CommandeMapper
import fr.uga.miage.m1.responses.CommandeDetailResponse
import fr.uga.miage.m1.responses.CommandeResponse
import fr.uga.miage.m1.responses.PageResponse
import org.springframework.http.ResponseEntity
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono

@RestController
class CommandeController(
    private val commandeUseCases: CommandeUseCases,
    private val commandeMapper: CommandeMapper
) : CommandeEndpoints {

    override fun getMyCommandes(
        userDetails: UserDetails,
        page: Int,
        size: Int,
        typeOnly: Boolean
    ): Mono<ResponseEntity<PageResponse<CommandeResponse>>> {
        return commandeUseCases.getCommandesByEmployeEmail(userDetails.username, page, size, typeOnly)
            .map { commandePage -> with(commandeMapper) { commandePage.toPageResponse() } }
            .map { pageResponse -> ResponseEntity.ok(pageResponse) }
    }

    override fun getCommandeById(
        userDetails: UserDetails,
        id: Long
    ): Mono<ResponseEntity<CommandeDetailResponse>> {
        return commandeUseCases.getCommandeDetailById(id, userDetails.username)
            .map { detail -> with(commandeMapper) { detail.toDetailResponse() } }
            .map { response -> ResponseEntity.ok(response) }
            .defaultIfEmpty(ResponseEntity.notFound().build())
    }
}
