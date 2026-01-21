package fr.uga.miage.m1.adapters.`in`.web

import fr.uga.miage.m1.domain.ports.`in`.EmployeUseCases
import fr.uga.miage.m1.endpoints.EmployeEndpoints
import fr.uga.miage.m1.mappers.EmployeMapper
import fr.uga.miage.m1.responses.EmployeInfoResponse
import org.springframework.http.ResponseEntity
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono
import org.springframework.security.core.annotation.AuthenticationPrincipal
import fr.uga.miage.m1.request.UpdateEmployeRequest
@RestController
class EmployeController(
    private val employeUseCases: EmployeUseCases,
    private val employeMapper: EmployeMapper
) : EmployeEndpoints {

    override fun getMyInfo(userDetails: UserDetails): Mono<ResponseEntity<EmployeInfoResponse>> {
        return employeUseCases.getEmployeInfoByEmail(userDetails.username)
            .map { info -> with(employeMapper) { info.toInfoResponse() } }
            .map { response -> ResponseEntity.ok(response) }
    }


    override fun updateMyInfo(
        @AuthenticationPrincipal userDetails: UserDetails,
        req: UpdateEmployeRequest
    ): Mono<ResponseEntity<EmployeInfoResponse>> =
        employeUseCases.updateEmployeInfoByEmail(
            email = userDetails.username,
            nom = req.nom,
            prenom = req.prenom,
            telephone = req.telephone
        )
            .map { employeMapper.run { it.toInfoResponse() } }
            .map { ResponseEntity.ok(it) }
}
