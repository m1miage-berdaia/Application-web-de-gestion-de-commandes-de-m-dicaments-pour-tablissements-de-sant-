package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.domain.models.Reference
import fr.uga.miage.m1.domain.models.ReferenceDetail
import fr.uga.miage.m1.domain.ports.out.ReferenceRepositoryPort
import fr.uga.miage.m1.mappers.ReferenceMapper
import fr.uga.miage.m1.models.ReferenceEntity
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Component
import reactor.core.publisher.Mono
import reactor.util.function.Tuple2

@Component
class ReferenceRepositoryAdapter(
    private val jpaReferenceRepository: JpaReferenceRepository,
    private val mapper: ReferenceMapper
) : ReferenceRepositoryPort {

    override fun findAll(pageable: Pageable): Mono<Page<Reference>> {
        return jpaReferenceRepository.findAll<ReferenceEntity>()
            .skip(pageable.offset)
            .take(pageable.pageSize.toLong())
            .map { entity: ReferenceEntity -> mapper.toDomain(entity) }
            .collectList()
            .zipWith(jpaReferenceRepository.count())
            .map { tuple: Tuple2<List<Reference>, Long> ->
                val content: List<Reference> = tuple.t1
                val total: Long = tuple.t2
                PageImpl(content, pageable, total) as Page<Reference>
            }
    }

}
