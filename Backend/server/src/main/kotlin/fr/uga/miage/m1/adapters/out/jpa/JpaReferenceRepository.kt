package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.models.ReferenceEntity
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface JpaReferenceRepository : JpaRepository<ReferenceEntity, Long> {
    override fun findAll(pageable: Pageable): Page<ReferenceEntity>
}
