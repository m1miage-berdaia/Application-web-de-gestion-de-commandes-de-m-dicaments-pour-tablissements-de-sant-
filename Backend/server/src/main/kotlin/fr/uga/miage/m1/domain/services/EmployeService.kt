package fr.uga.miage.m1.usecases

import fr.uga.miage.m1.domain.models.EmployeInfo
import fr.uga.miage.m1.domain.ports.`in`.EmployeUseCases
import fr.uga.miage.m1.domain.ports.out.EmployeRepositoryPort
import org.springframework.stereotype.Service
import reactor.core.publisher.Mono

@Service
class EmployeService(
    private val employeRepository: EmployeRepositoryPort
) : EmployeUseCases {

    override fun getEmployeInfoByEmail(email: String): Mono<EmployeInfo> {
        return employeRepository.findInfoByEmail(email)
            .flatMap { info ->
                if (info == null) {
                    Mono.error(RuntimeException("Employee not found"))
                } else {
                    Mono.just(info)
                }
            }
    }
}
