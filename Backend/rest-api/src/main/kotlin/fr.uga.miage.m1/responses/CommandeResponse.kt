package fr.uga.miage.m1.responses

import java.time.LocalDate

data class CommandeResponse(
    val nCommande: Long,
    val dateCommande: LocalDate?,
    val etat: String,
    val description: String?,
    val nomType: String?,
    val lignes: List<LigneCommandeResponse>
)