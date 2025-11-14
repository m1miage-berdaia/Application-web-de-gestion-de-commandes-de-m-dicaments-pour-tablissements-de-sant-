package fr.uga.miage.m1.usecases

import fr.uga.miage.m1.domain.models.Employe
import fr.uga.miage.m1.domain.ports.`in`.AuthUseCases
import fr.uga.miage.m1.domain.ports.out.EmployeRepositoryPort
import fr.uga.miage.m1.config.JwtUtil
import fr.uga.miage.m1.exeptions.rest.EmailAlreadyUsedException
import fr.uga.miage.m1.exeptions.rest.InvalidCredentialsException
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class AuthService(
    private val employeRepository: EmployeRepositoryPort,
    private val passwordEncoder: PasswordEncoder,
    private val jwtUtil: JwtUtil
) : AuthUseCases {

    override fun register(employe: Employe): Employe {
        if (employeRepository.existsByEmail(employe.email)) {
            throw EmailAlreadyUsedException("Email déjà utilisé")
        }

        val encoded = employe.copy(encryptedPassword = passwordEncoder.encode(employe.encryptedPassword))
        return employeRepository.save(encoded)
    }

    override fun login(email: String, password: String): String {
        val employe = employeRepository.findByEmail(email)
            ?: throw InvalidCredentialsException("Identifiants invalides")

        if (!passwordEncoder.matches(password, employe.encryptedPassword)) {
            throw InvalidCredentialsException("Identifiants invalides")
        }

        return jwtUtil.generateToken(email)
    }
}
