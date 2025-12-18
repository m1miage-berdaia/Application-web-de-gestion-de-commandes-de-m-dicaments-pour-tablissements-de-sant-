package fr.uga.miage.m1.adapters.`in`.web

import fr.uga.miage.m1.domain.ports.`in`.EmployeUseCases
import fr.uga.miage.m1.endpoints.EmployeEndpoints
import fr.uga.miage.m1.mappers.EmployeMapper
import fr.uga.miage.m1.responses.EmployeInfoResponse
import org.springframework.http.ResponseEntity
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono

@RestController
class EmployeController(
    private val employeUseCases: EmployeUseCases,
    private val employeMapper: EmployeMapper
) : EmployeEndpoints {

    override fun getMyInfo(userDetails: UserDetails): Mono<ResponseEntity<EmployeInfoResponse>> {
        val email = userDetails.username

        return employeUseCases.getEmployeInfoByEmail(email)
            .map { info -> employeMapper.toInfoResponse(info) }
            .map { response -> ResponseEntity.ok(response) }
    }
}
