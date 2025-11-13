package fr.uga.miage.m1.repositories

import fr.uga.miage.m1.models.ReferenceEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ReferenceRepository : JpaRepository<ReferenceEntity, Long> {
    fun findBySpecialite_Cis(cis: Long): List<ReferenceEntity>
}
