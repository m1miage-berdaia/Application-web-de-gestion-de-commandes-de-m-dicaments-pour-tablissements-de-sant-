package fr.uga.miage.m1.responses

data class FillPanierFromTypeResponse(
    val message: String,
    val nPanier: Long,
    val commandeTypeId: Long,
    val commandeTypeNom: String,
    val lignesCopiees: List<LigneCopiedInfo>
)

data class LigneCopiedInfo(
    val cip: Long,
    val nomReference: String,
    val quantite: Int,
    val action: String // "ADDED" or "UPDATED"
)
