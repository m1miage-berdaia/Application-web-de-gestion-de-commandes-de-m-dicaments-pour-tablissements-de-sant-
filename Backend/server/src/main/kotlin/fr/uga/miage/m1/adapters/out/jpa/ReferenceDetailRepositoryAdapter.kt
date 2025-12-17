package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.domain.models.ReferenceDetail
import fr.uga.miage.m1.domain.port.output.ReferenceDetailRepositoryPort
import fr.uga.miage.m1.mappers.ReferenceMapper
import fr.uga.miage.m1.models.ReferenceEntity
import org.springframework.stereotype.Component
import reactor.core.publisher.Mono

@Component
class ReferenceDetailRepositoryAdapter(
    private val jpaReferenceRepository: JpaReferenceRepository,
    private val jpaReferenceRepositoryImpl: JpaReferenceRepositoryImpl,
    private val mapper: ReferenceMapper
) : ReferenceDetailRepositoryPort {

    override fun findDetailByCip(cip: Long): Mono<ReferenceDetail> {
        return jpaReferenceRepositoryImpl.findByIdWithDetails(cip)
            .map { entity: ReferenceEntity -> mapper.toDetailDomain(entity) }
    }
}
