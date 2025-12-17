package fr.uga.miage.m1.domain.ports.out

import fr.uga.miage.m1.domain.models.Employe
import reactor.core.publisher.Mono

interface EmployeRepositoryPort {
    fun save(employe: Employe): Mono<Employe>
    fun findByEmail(email: String): Mono<Employe>
    fun existsByEmail(email: String): Mono<Boolean>
}
