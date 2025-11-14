package fr.uga.miage.m1.usecases

import fr.uga.miage.m1.domain.models.Reference
import fr.uga.miage.m1.domain.ports.`in`.ReferenceUseCases
import fr.uga.miage.m1.domain.ports.out.ReferenceRepositoryPort
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Service

@Service
class ReferenceService(
    private val referenceRepository: ReferenceRepositoryPort
) : ReferenceUseCases {

    override fun getAllReferences(page: Int, size: Int): Page<Reference> {
        val pageable = PageRequest.of(page, size)
        return referenceRepository.findAll(pageable)
    }
}
