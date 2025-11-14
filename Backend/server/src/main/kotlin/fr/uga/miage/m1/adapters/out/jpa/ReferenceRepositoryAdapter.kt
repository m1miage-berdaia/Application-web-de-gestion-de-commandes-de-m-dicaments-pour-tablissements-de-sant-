package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.domain.models.Reference
import fr.uga.miage.m1.domain.ports.out.ReferenceRepositoryPort
import fr.uga.miage.m1.mappers.ReferenceMapper
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Component

@Component
class ReferenceRepositoryAdapter(
    private val jpaReferenceRepository: JpaReferenceRepository,
    private val mapper: ReferenceMapper
) : ReferenceRepositoryPort {

    override fun findAll(pageable: Pageable): Page<Reference> {
        return jpaReferenceRepository.findAll(pageable)
            .map { entity -> mapper.toDomain(entity) }
    }
}
