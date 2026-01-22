package fr.uga.miage.m1.domain.ports.out

import fr.uga.miage.m1.domain.models.Prescription
import fr.uga.miage.m1.domain.models.Reference
import fr.uga.miage.m1.domain.models.ReferenceDetail
import fr.uga.miage.m1.domain.models.ReferenceSimple
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import reactor.core.publisher.Mono

interface ReferenceRepositoryPort {
    fun findAll(pageable: Pageable): Mono<Page<Reference>>

    fun findById(cip: Long): Mono<ReferenceDetail>

    fun findPrescriptionsByCip(cip: Long): Mono<List<Prescription>>

    fun findReferenceByCip(cip: Long): Mono<ReferenceSimple>

    fun search(
        query: String?,
        isGeneric: Boolean,
        outOfStock: Boolean,
        available: Boolean,
        pageable: Pageable
    ): Mono<Page<Reference>>
    fun decreaseStockLogique(cip: Long, quantite: Int): Mono<Int>

}
