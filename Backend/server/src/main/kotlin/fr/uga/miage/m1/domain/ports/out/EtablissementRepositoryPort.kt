package fr.uga.miage.m1.domain.ports.out

import fr.uga.miage.m1.domain.models.Etablissement
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono

interface EtablissementRepositoryPort {
    fun findById(nSiret: Long): Mono<Etablissement>
    fun existsById(nSiret: Long): Mono<Boolean>
    fun findAll(): Flux<Etablissement>
    fun deleteById(nSiret: Long): Mono<Unit>
}
