package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.common.extensions.component1
import fr.uga.miage.m1.common.extensions.component2
import fr.uga.miage.m1.common.extensions.orElseThrow
import fr.uga.miage.m1.domain.models.Prescription
import fr.uga.miage.m1.domain.models.Reference
import fr.uga.miage.m1.domain.models.ReferenceDetail
import fr.uga.miage.m1.domain.models.ReferenceSimple
import fr.uga.miage.m1.domain.ports.out.ReferenceRepositoryPort
import fr.uga.miage.m1.exeptions.rest.ReferenceNotFoundException
import fr.uga.miage.m1.mappers.ReferenceMapper
import fr.uga.miage.m1.models.ReferenceEntity
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Component
import reactor.core.publisher.Mono
import java.math.BigDecimal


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
            .map { with(mapper) { it.toDomain() } }
            .collectList()

        val countMono = jpaReferenceRepository.countAll()

        return contentMono.zipWith(countMono)
            .map { (content, total) -> PageImpl(content, pageable, total) }
    }

    override fun findById(cip: Long): Mono<ReferenceDetail> {
        return jpaReferenceRepository.findByIdWithDetails(cip)
            .map { with(mapper) { it.toDetailDomain() } }
    }

    override fun findPrescriptionsByCip(cip: Long): Mono<List<Prescription>> {
        return jpaReferenceRepository.findPrescriptionsByCip(cip)
            .map { with(mapper) { it.toDomain() } }
            .collectList()
    }

    override fun findReferenceByCip(cip: Long): Mono<ReferenceSimple> {
        return jpaReferenceRepository.findById<ReferenceEntity>(cip)
            .map { ReferenceSimple(cip = it.cip, prix = it.prix) }
            .orElseThrow { ReferenceNotFoundException(cip) }
    }

    override fun search(
        query: String?,
        isGeneric: Boolean,
        outOfStock: Boolean,
        available: Boolean,
        pageable: Pageable
    ): Mono<Page<Reference>> {
        val offset = pageable.offset
        val limit = offset + pageable.pageSize

        val contentMono = jpaReferenceRepository.searchPaginated(
            query = query,
            isGeneric = if (isGeneric) 1 else 0,
            outOfStock = if (outOfStock) 1 else 0,
            available = if (available) 1 else 0,
            offset = offset,
            limit = limit
        )
            .map { with(mapper) { it.toDomain() } }
            .collectList()

        val countMono = jpaReferenceRepository.countSearch(
            query = query,
            isGeneric = if (isGeneric) 1 else 0,
            outOfStock = if (outOfStock) 1 else 0,
            available = if (available) 1 else 0
        )

        return contentMono.zipWith(countMono)
            .map { tuple ->
                val content = tuple.t1
                val totalFromDb = tuple.t2

                val count = when (totalFromDb) {
                    is BigDecimal -> totalFromDb.toLong()
                    is Long -> totalFromDb
                    is Int -> totalFromDb.toLong()
                    else -> 0L
                }

                PageImpl(content, pageable, count)
            }
    }
    override fun decreaseStockLogique(cip: Long, quantite: Int): Mono<Int> {
        return jpaReferenceRepository.decreaseStockLogique(cip, quantite)
    }

}
