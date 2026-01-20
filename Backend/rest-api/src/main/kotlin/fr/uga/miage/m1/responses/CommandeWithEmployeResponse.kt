package fr.uga.miage.m1.responses

import java.time.LocalDate

data class CommandeWithEmployeResponse(
    val nCommande: Long,
    val description: String,
    val nomType: String?,
    val dateCommande: LocalDate,
    val etat: String,
    val employe: EmployeSimpleResponse
)

data class EmployeSimpleResponse(
    val nom: String,
    val prenom: String
)
