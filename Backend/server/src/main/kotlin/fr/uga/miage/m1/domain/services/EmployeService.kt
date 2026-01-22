package fr.uga.miage.m1.domain.services

import fr.uga.miage.m1.domain.models.EmployeInfo
import fr.uga.miage.m1.domain.ports.`in`.EmployeUseCases
import fr.uga.miage.m1.domain.ports.out.EmployeRepositoryPort
import fr.uga.miage.m1.exeptions.rest.EmployeNotFoundException
import org.springframework.stereotype.Service
import reactor.core.publisher.Mono

@Service
class EmployeService(
    private val employeRepository: EmployeRepositoryPort
) : EmployeUseCases {

    override fun getEmployeInfoByEmail(email: String): Mono<EmployeInfo> =
        employeRepository.findInfoByEmail(email)
            .switchIfEmpty(Mono.error(EmployeNotFoundException(email)))

    override fun updateEmployeInfoByEmail(
        email: String,
        nom: String?,
        prenom: String?,
        telephone: Int?
    ): Mono<EmployeInfo> =
        employeRepository.updateInfoByEmail(email, nom, prenom, telephone)
}
