package fr.uga.miage.m1.adapters.`in`.web

import fr.uga.miage.m1.domain.ports.`in`.AuthUseCases
import fr.uga.miage.m1.endpoints.AuthEndpoints
import fr.uga.miage.m1.mappers.EmployeMapper
import fr.uga.miage.m1.request.LoginRequest
import fr.uga.miage.m1.request.RegisterRequest
import fr.uga.miage.m1.responses.AuthResponse
import fr.uga.miage.m1.responses.MessageResponse
import fr.uga.miage.m1.responses.RegisterResponse
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono

@RestController
class AuthController(
    private val authUseCases: AuthUseCases,
    private val employeMapper: EmployeMapper
) : AuthEndpoints {

    override fun register(req: RegisterRequest): Mono<ResponseEntity<RegisterResponse>> {
        return with(employeMapper) { req.toDomain() }
            .let { authUseCases.register(it) }
            .map { employe -> RegisterResponse(employe.id!!, employe.email) }
            .map { response -> ResponseEntity.status(201).body(response) }
    }

    override fun login(req: LoginRequest): Mono<ResponseEntity<AuthResponse>> {
        return authUseCases.login(req.email, req.password)
            .map { token -> AuthResponse(token) }
            .map { response -> ResponseEntity.ok(response) }
    }

}
