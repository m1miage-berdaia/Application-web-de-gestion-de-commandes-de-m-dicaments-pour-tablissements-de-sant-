package fr.uga.miage.m1.domain.ports.`in`;

import fr.uga.miage.m1.responses.ReferenceDetailResponse
import reactor.core.publisher.Mono

interface GetReferenceDetailUseCase {
    fun getReferenceById(cip: Long): Mono<ReferenceDetailResponse>
}
