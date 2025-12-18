package fr.uga.miage.m1.domain.models

import java.time.LocalDate

data class CommandeWithEmploye(
    val nCommande: Long,
    val description: String,
    val nomType: String?,
    val dateCommande: LocalDate,
    val etat: String,
    val employeNom: String,
    val employePrenom: String
)
