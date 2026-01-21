package fr.uga.miage.m1.domain.ports.`in`

import fr.uga.miage.m1.domain.models.EmployeInfo
import reactor.core.publisher.Mono

interface EmployeUseCases {
    fun getEmployeInfoByEmail(email: String): Mono<EmployeInfo>
    fun updateEmployeInfoByEmail(
        email: String,
        nom: String?,
        prenom: String?,
        telephone: Int?
    ): Mono<EmployeInfo>
}
