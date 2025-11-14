package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.models.EmployeEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface JpaEmployeRepository : JpaRepository<EmployeEntity, Long> {
    fun findByEmail(email: String): EmployeEntity?
    fun existsByEmail(email: String): Boolean
}
