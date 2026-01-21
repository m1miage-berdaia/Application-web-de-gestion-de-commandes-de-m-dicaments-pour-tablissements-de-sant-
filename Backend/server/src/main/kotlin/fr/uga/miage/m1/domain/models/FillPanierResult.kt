package fr.uga.miage.m1.domain.models

data class FillPanierResult(
    val nPanier: Long,
    val commandeTypeId: Long,
    val commandeTypeNom: String,
    val lignesCopiees: List<LigneCopied>
)

data class LigneCopied(
    val cip: Long,
    val nomReference: String,
    val quantite: Int,
    val action: String
)
