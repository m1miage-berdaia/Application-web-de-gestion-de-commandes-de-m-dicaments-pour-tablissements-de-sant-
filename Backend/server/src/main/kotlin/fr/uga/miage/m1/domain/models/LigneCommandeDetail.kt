package fr.uga.miage.m1.domain.models

data class LigneCommandeDetail(
    val idLigneCommande: Long,
    val quantite: Int,
    val prixDAchat: Double,
    val livrable: Int,
    val referenceCip: Long,
    val referenceLibelle: String,
    val referencePrix: Double,
    val referenceStockLogique: Int
)