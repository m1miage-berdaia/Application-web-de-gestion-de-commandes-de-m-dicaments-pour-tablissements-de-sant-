package fr.uga.miage.m1.domain.ports.out

import fr.uga.miage.m1.domain.models.Reference
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import reactor.core.publisher.Mono

interface ReferenceRepositoryPort {
    fun findAll(pageable: Pageable): Mono<Page<Reference>>
}
