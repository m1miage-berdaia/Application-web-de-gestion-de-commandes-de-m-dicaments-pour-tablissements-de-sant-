package fr.uga.miage.m1.usecases

import fr.uga.miage.m1.domain.models.Employe
import fr.uga.miage.m1.domain.ports.`in`.AuthUseCases
import fr.uga.miage.m1.domain.ports.out.EmployeRepositoryPort
import fr.uga.miage.m1.config.JwtUtil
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

    override fun register(employe: Employe): Mono<Employe> {
        return employeRepository.existsByEmail(employe.email)
            .flatMap { exists: Boolean ->
                if (exists) {
                    Mono.error(EmailAlreadyUsedException("Email déjà utilisé"))
                } else {
                    val encoded: Employe = employe.copy(
                        encryptedPassword = passwordEncoder.encode(employe.encryptedPassword)
                    )
                    employeRepository.save(encoded)
                }
            }
    }

    override fun login(email: String, password: String): Mono<String> {
        return employeRepository.findByEmail(email)
            .switchIfEmpty(Mono.error(InvalidCredentialsException("Identifiants invalides")))
            .flatMap { employe: Employe ->
                if (passwordEncoder.matches(password, employe.encryptedPassword)) {
                    Mono.just(jwtUtil.generateToken(email))
                } else {
                    Mono.error(InvalidCredentialsException("Identifiants invalides"))
                }
            }
    }
}
