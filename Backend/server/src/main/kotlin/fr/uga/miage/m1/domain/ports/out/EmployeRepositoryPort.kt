package fr.uga.miage.m1.domain.ports.out

import fr.uga.miage.m1.domain.models.Employe
import fr.uga.miage.m1.domain.models.EmployeInfo
import reactor.core.publisher.Mono

interface EmployeRepositoryPort {
    fun save(employe: Employe): Mono<Employe>
    fun findByEmail(email: String): Mono<Employe>
    fun existsByEmail(email: String): Mono<Boolean>
    fun findInfoByEmail(email: String): Mono<EmployeInfo>
    fun updateInfoByEmail(
        email: String,
        nom: String?,
        prenom: String?,
        telephone: Int?
    ): Mono<EmployeInfo>
}
