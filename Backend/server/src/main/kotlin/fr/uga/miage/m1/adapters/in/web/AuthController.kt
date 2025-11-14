package fr.uga.miage.m1.adapters.`in`.web

import fr.uga.miage.m1.domain.ports.`in`.AuthUseCases
import fr.uga.miage.m1.endpoints.AuthEndpoints
import fr.uga.miage.m1.mappers.EmployeMapper
import fr.uga.miage.m1.request.LoginRequest
import fr.uga.miage.m1.request.RegisterRequest
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RestController

@RestController
class AuthController(
    private val authUseCases: AuthUseCases,
    private val employeMapper: EmployeMapper
) : AuthEndpoints {

    override fun register(req: RegisterRequest): ResponseEntity<Any> {
        val employe = employeMapper.toDomain(req)
        val saved = authUseCases.register(employe)
        return ResponseEntity.status(201).body(mapOf("id" to saved.id, "email" to saved.email))
    }

    override fun login(req: LoginRequest): ResponseEntity<Any> {
        val token = authUseCases.login(req.email, req.password)
        return ResponseEntity.ok(mapOf("token" to token))
    }
}
