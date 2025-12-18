package fr.uga.miage.m1.domain.models

data class EmployeInfo(
    val id: Long,
    val nom: String,
    val prenom: String,
    val email: String,
    val telephone: Int,
    val etablissementSiret: Long,
    val etablissementNom: String,
    val etablissementAdresse: String,
    val etablissementCodePostal: Int,
    val etablissementType: String
)
