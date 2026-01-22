package fr.uga.miage.m1.adapters.`in`.web

import fr.uga.miage.m1.common.extensions.mapToOkResponse
import fr.uga.miage.m1.domain.ports.`in`.EmployeUseCases
import fr.uga.miage.m1.endpoints.EmployeEndpoints
import fr.uga.miage.m1.mappers.EmployeMapper
import fr.uga.miage.m1.request.UpdateEmployeRequest
import fr.uga.miage.m1.responses.EmployeInfoResponse
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono

@RestController
class EmployeController(
    private val employeUseCases: EmployeUseCases,
    private val employeMapper: EmployeMapper
) : EmployeEndpoints {

    override fun getMyInfo(userDetails: UserDetails): Mono<ResponseEntity<EmployeInfoResponse>> {
        return employeUseCases.getEmployeInfoByEmail(userDetails.username)
            .mapToOkResponse { with(employeMapper) { it.toInfoResponse() } }
    }

    override fun updateMyInfo(
        @AuthenticationPrincipal userDetails: UserDetails,
        request: UpdateEmployeRequest
    ): Mono<ResponseEntity<EmployeInfoResponse>> {
        return employeUseCases.updateEmployeInfoByEmail(
            email = userDetails.username,
            nom = request.nom,
            prenom = request.prenom,
            telephone = request.telephone
        ).mapToOkResponse { with(employeMapper) { it.toInfoResponse() } }
    }
}
