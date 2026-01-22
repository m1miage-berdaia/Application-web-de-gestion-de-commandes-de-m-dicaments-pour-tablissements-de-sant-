package fr.uga.miage.m1.domain.ports.`in`

import fr.uga.miage.m1.domain.models.Prescription
import fr.uga.miage.m1.domain.models.Reference
import fr.uga.miage.m1.domain.models.ReferenceDetail
import org.springframework.data.domain.Page
import reactor.core.publisher.Mono

interface ReferenceUseCases {
    fun getAllReferences(page: Int, size: Int): Mono<Page<Reference>>

    fun getReferenceDetail(cip: Long): Mono<ReferenceDetail>

    fun getPrescriptionsByCip(cip: Long): Mono<List<Prescription>>

    fun searchReferences(
        query: String,
        page: Int,
        size: Int,
        isGeneric: Boolean,
        outOfStock: Boolean,
        available: Boolean
    ): Mono<Page<Reference>>
}
