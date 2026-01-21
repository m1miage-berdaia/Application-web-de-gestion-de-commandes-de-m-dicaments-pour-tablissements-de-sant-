package fr.uga.miage.m1.domain.services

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

    override fun getReferenceDetail(cip: Long): Mono<ReferenceDetail> =
        referenceRepository.findById(cip)
            .switchIfEmpty(Mono.error(ReferenceNotFoundException(cip)))

    override fun getPrescriptionsByCip(cip: Long): Mono<List<Prescription>> =
        referenceRepository.findPrescriptionsByCip(cip)
            .switchIfEmpty(Mono.error(ReferenceNotFoundException(cip)))

    override fun searchReferences(
        q: String,
        page: Int,
        size: Int,
        generique: Boolean,
        horsStock: Boolean,
        disponible: Boolean
    ): Mono<Page<Reference>> {

        val pageable = PageRequest.of(page, size)

        return referenceRepository.search(
            q = q,
            generique = generique,
            horsStock = horsStock,
            disponible = disponible,
            pageable = pageable
        )
    }

}
