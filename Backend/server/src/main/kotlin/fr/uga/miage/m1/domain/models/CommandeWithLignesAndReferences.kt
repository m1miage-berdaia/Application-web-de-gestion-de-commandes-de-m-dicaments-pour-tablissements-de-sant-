package fr.uga.miage.m1.domain.models

data class CommandeWithLignesAndReferences(
    val nCommande: Long,
    val lignes: List<LigneWithReference>
)

data class LigneWithReference(
    val idLigneCommande: Long,
    val quantite: Int,
    val prixDAchat: Double,
    val referenceCip: Long,
    val referenceLibelle: String,
    val referenceStockPhysique: Int
)
