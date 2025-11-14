package fr.uga.miage.m1.domain.ports.`in`

import fr.uga.miage.m1.domain.models.Employe

interface AuthUseCases {
    fun register(employe: Employe): Employe
    fun login(email: String, password: String): String
}
