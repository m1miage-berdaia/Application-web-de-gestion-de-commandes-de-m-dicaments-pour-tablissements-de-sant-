package fr.uga.miage.m1.domain.ports.`in`

import fr.uga.miage.m1.domain.models.Employe
import reactor.core.publisher.Mono

interface AuthUseCases {
    fun register(employe: Employe): Mono<Employe>
    fun login(email: String, password: String): Mono<String>
}
