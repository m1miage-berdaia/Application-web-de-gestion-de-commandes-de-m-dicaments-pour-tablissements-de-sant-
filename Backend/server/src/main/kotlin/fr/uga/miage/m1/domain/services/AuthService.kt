package fr.uga.miage.m1.domain.services

import fr.uga.miage.m1.config.JwtUtil
import fr.uga.miage.m1.domain.models.Employe
import fr.uga.miage.m1.domain.ports.`in`.AuthUseCases
import fr.uga.miage.m1.domain.ports.out.EmployeRepositoryPort
import fr.uga.miage.m1.exeptions.rest.EmailAlreadyUsedException
import fr.uga.miage.m1.exeptions.rest.InvalidCredentialsException
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import reactor.core.publisher.Mono

@Service
class AuthService(
    private val employeRepository: EmployeRepositoryPort,
    private val passwordEncoder: PasswordEncoder,
    private val jwtUtil: JwtUtil
) : AuthUseCases {

    override fun register(employe: Employe): Mono<Employe> =
        employeRepository.existsByEmail(employe.email)
            .flatMap { exists ->
                when {
                    exists -> Mono.error(EmailAlreadyUsedException(employe.email))
                    else -> {
                        val encoded = employe.copy(
                            encryptedPassword = passwordEncoder.encode(employe.encryptedPassword)
                        )
                        employeRepository.save(encoded)
                    }
                }
            }

    override fun login(email: String, password: String): Mono<String> =
        employeRepository.findByEmail(email)
            .filter { passwordEncoder.matches(password, it.encryptedPassword) }
            .map { jwtUtil.generateToken(email) }
            .switchIfEmpty(Mono.error(InvalidCredentialsException()))
}
