package fr.uga.miage.m1.responses

import java.time.LocalDate

data class CommandeDetailResponse(
    val nCommande: Long,
    val description: String,
    val nomType: String?,
    val dateCommande: LocalDate,
    val etat: String,
    val lignes: List<LigneCommandeResponse>
)