package fr.uga.miage.m1.domain.services

import fr.uga.miage.m1.common.extensions.orElseThrow
import fr.uga.miage.m1.domain.models.Prescription
import fr.uga.miage.m1.domain.models.Reference
import fr.uga.miage.m1.domain.models.ReferenceDetail
import fr.uga.miage.m1.domain.ports.`in`.ReferenceUseCases
import fr.uga.miage.m1.domain.ports.out.ReferenceRepositoryPort
import fr.uga.miage.m1.exeptions.rest.ReferenceNotFoundException
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Service
import reactor.core.publisher.Mono

@Service
class ReferenceService(
    private val referenceRepository: ReferenceRepositoryPort
) : ReferenceUseCases {

    override fun getAllReferences(page: Int, size: Int): Mono<Page<Reference>> {
        val pageable = PageRequest.of(page, size)
        return referenceRepository.findAll(pageable)
    }

    override fun getReferenceDetail(cip: Long): Mono<ReferenceDetail> {
        return referenceRepository.findById(cip)
            .orElseThrow { ReferenceNotFoundException(cip) }
    }

    override fun getPrescriptionsByCip(cip: Long): Mono<List<Prescription>> {
        return referenceRepository.findPrescriptionsByCip(cip)
            .orElseThrow { ReferenceNotFoundException(cip) }
    }

    override fun searchReferences(
        query: String,
        page: Int,
        size: Int,
        isGeneric: Boolean,
        outOfStock: Boolean,
        available: Boolean
    ): Mono<Page<Reference>> {
        val pageable = PageRequest.of(page, size)

        return referenceRepository.search(
            query = query,
            isGeneric = isGeneric,
            outOfStock = outOfStock,
            available = available,
            pageable = pageable
        )
    }
}
