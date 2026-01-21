package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.domain.models.Prescription
import fr.uga.miage.m1.domain.models.Reference
import fr.uga.miage.m1.domain.models.ReferenceDetail
import fr.uga.miage.m1.domain.models.ReferenceSimple
import fr.uga.miage.m1.domain.ports.out.ReferenceRepositoryPort
import fr.uga.miage.m1.mappers.ReferenceMapper
import fr.uga.miage.m1.models.ReferenceEntity
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Component
import reactor.core.publisher.Mono

@Component
class ReferenceRepositoryAdapter(
    private val jpaReferenceRepository: JpaReferenceRepository,
    private val mapper: ReferenceMapper
) : ReferenceRepositoryPort {

    override fun findAll(pageable: Pageable): Mono<Page<Reference>> {
        val offset = pageable.offset
        val limit = offset + pageable.pageSize

        val contentMono = jpaReferenceRepository
            .findAllPaginated(offset, limit)
            .map { entity -> with(mapper) { entity.toDomain() } }
            .collectList()

        val countMono = jpaReferenceRepository.countAll()

        return contentMono.zipWith(countMono)
            .map { tuple ->
                PageImpl(tuple.t1, pageable, tuple.t2)
            }
    }

    override fun findById(cip: Long): Mono<ReferenceDetail> {
        return jpaReferenceRepository.findByIdWithDetails(cip)
            .map { entity -> with(mapper) { entity.toDetailDomain() } }
    }

    override fun findPrescriptionsByCip(cip: Long): Mono<List<Prescription>> {
        return jpaReferenceRepository.findPrescriptionsByCip(cip)
            .map { entity -> with(mapper) { entity.toDomain() } }
            .collectList()
    }

    override fun findReferenceByCip(cip: Long): Mono<ReferenceSimple> {
        return jpaReferenceRepository.findById<ReferenceEntity>(cip)
            .map { entity -> ReferenceSimple(cip = entity.cip, prix = entity.prix) }
    }


    override fun search(
        q: String?,
        generique: Boolean,
        horsStock: Boolean,
        disponible: Boolean,
        pageable: Pageable
    ): Mono<Page<Reference>> {

        val offset = pageable.offset
        val limit = offset + pageable.pageSize

        val contentMono = jpaReferenceRepository.searchPaginated(
            q = q,
            generique = if (generique) 1 else 0,
            horsStock = if (horsStock) 1 else 0,
            disponible = if (disponible) 1 else 0,
            offset = offset,
            limit = limit
        )
            .map { mapper.run { it.toDomain() } }
            .collectList()

        val countMono = jpaReferenceRepository.countSearch(
            q = q,
            generique = if (generique) 1 else 0,
            horsStock = if (horsStock) 1 else 0,
            disponible = if (disponible) 1 else 0
        )

        return contentMono.zipWith(countMono)
            .map { PageImpl(it.t1, pageable, it.t2) }
    }

}





