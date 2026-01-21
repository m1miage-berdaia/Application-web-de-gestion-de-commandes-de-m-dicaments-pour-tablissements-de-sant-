package fr.uga.miage.m1.domain.models

data class LigneCommandeSimple(
    val idLigneCommande: Long,
    val quantite: Int,
    val prixDAchat: Double,
    val livrable: Int
)
