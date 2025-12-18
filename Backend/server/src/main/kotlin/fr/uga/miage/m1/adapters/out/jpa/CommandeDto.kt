package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.models.enums.EtatCommande
import java.time.LocalDate

data class CommandeDto(
    val nCommande: Long,
    val description: String,
    val nomType: String?,
    val dateCommande: LocalDate,
    val etat: EtatCommande
)
