package fr.uga.miage.m1.adapters.`in`.web

import fr.uga.miage.m1.common.Constants
import fr.uga.miage.m1.domain.ports.`in`.AuthUseCases
import fr.uga.miage.m1.endpoints.AuthEndpoints
import fr.uga.miage.m1.mappers.EmployeMapper
import fr.uga.miage.m1.request.LoginRequest
import fr.uga.miage.m1.request.RegisterRequest
import fr.uga.miage.m1.responses.AuthResponse
import fr.uga.miage.m1.responses.RegisterResponse
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono
import org.springframework.http.HttpHeaders
import org.springframework.http.ResponseCookie
import java.time.Duration
import org.springframework.http.HttpStatus

@RestController
class AuthController(
    private val authUseCases: AuthUseCases,
    private val employeMapper: EmployeMapper
) : AuthEndpoints {

    override fun register(request: RegisterRequest): Mono<ResponseEntity<RegisterResponse>> {
        return with(employeMapper) { request.toDomain() }
            .let { authUseCases.register(it) }
            .map { employe -> RegisterResponse(employe.id!!, employe.email) }
            .map { ResponseEntity.status(HttpStatus.CREATED).body(it) }
    }

    override fun login(request: LoginRequest): Mono<ResponseEntity<AuthResponse>> {
        return authUseCases.login(request.email, request.password)
            .map { token ->
                val cookie = createAuthCookie(token, Constants.Auth.VALIDITY_DAYS)
                val response = AuthResponse(token)

                ResponseEntity.ok()
                    .header(HttpHeaders.SET_COOKIE, cookie.toString())
                    .body(response)
            }
    }

    override fun logout(): Mono<ResponseEntity<AuthResponse>> {
        val expiredCookie = createAuthCookie("", maxAgeDays = 0)
        val response = AuthResponse(Constants.Messages.LOGOUT_SUCCESS)

        return Mono.just(
            ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, expiredCookie.toString())
                .body(response)
        )
    }

    private fun createAuthCookie(value: String, maxAgeDays: Long): ResponseCookie {
        return ResponseCookie.from(Constants.Auth.COOKIE_NAME, value)
            .maxAge(Duration.ofDays(maxAgeDays))
            .httpOnly(true)
            .secure(false)
            .path(Constants.Auth.COOKIE_PATH)
            .sameSite(Constants.Auth.COOKIE_SAME_SITE)
            .build()
    }
}
