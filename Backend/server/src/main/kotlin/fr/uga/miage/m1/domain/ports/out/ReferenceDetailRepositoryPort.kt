package fr.uga.miage.m1.domain.port.output

import fr.uga.miage.m1.domain.models.ReferenceDetail
import reactor.core.publisher.Mono

interface ReferenceDetailRepositoryPort {
    fun findDetailByCip(cip: Long): Mono<ReferenceDetail>
}
