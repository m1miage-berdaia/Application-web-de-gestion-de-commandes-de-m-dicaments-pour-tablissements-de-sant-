package fr.uga.miage.m1.domain.ports.out

import fr.uga.miage.m1.domain.models.Employe

interface EmployeRepositoryPort {
    fun save(employe: Employe): Employe
    fun findByEmail(email: String): Employe?
    fun existsByEmail(email: String): Boolean
}
