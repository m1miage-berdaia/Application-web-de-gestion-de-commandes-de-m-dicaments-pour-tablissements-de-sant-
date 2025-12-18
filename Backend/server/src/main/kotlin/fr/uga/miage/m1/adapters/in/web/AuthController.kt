package fr.uga.miage.m1.adapters.`in`.web

import fr.uga.miage.m1.domain.models.Employe
import fr.uga.miage.m1.domain.ports.`in`.AuthUseCases
import fr.uga.miage.m1.endpoints.AuthEndpoints
import fr.uga.miage.m1.mappers.EmployeMapper
import fr.uga.miage.m1.request.LoginRequest
import fr.uga.miage.m1.request.RegisterRequest
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono

@RestController
class AuthController(
    private val authUseCases: AuthUseCases,
    private val employeMapper: EmployeMapper
) : AuthEndpoints {

    override fun register(req: RegisterRequest): Mono<ResponseEntity<Any>> {
        val employe: Employe = employeMapper.toDomain(req)
        return authUseCases.register(employe)
            .map { saved: Employe ->
                ResponseEntity.status(201).body(mapOf("id" to saved.id, "email" to saved.email))
            }
    }

    override fun login(req: LoginRequest): Mono<ResponseEntity<Any>> {
        return authUseCases.login(req.email, req.password)
            .map { token: String ->
                ResponseEntity.ok(mapOf("token" to token))
            }
    }
}
