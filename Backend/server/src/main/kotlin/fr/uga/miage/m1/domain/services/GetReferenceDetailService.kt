package fr.uga.miage.m1.usecases

import fr.uga.miage.m1.domain.ports.`in`.GetReferenceDetailUseCase
import fr.uga.miage.m1.domain.port.output.ReferenceDetailRepositoryPort
import fr.uga.miage.m1.exeptions.rest.ReferenceNotFoundException
import fr.uga.miage.m1.mappers.ReferenceMapper
import fr.uga.miage.m1.responses.ReferenceDetailResponse
import org.springframework.stereotype.Service
import reactor.core.publisher.Mono

@Service
class GetReferenceDetailService(
    private val referenceDetailRepository: ReferenceDetailRepositoryPort,
    private val referenceMapper: ReferenceMapper
) : GetReferenceDetailUseCase {

    override fun getReferenceById(cip: Long): Mono<ReferenceDetailResponse> {
        return referenceDetailRepository.findDetailByCip(cip)
            .switchIfEmpty(Mono.error(ReferenceNotFoundException("Référence avec CIP $cip introuvable")))
            .map { detail -> referenceMapper.toDetailResponse(detail) }
    }
}
