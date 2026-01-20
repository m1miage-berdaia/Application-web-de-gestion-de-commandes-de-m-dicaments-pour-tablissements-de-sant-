package fr.uga.miage.m1.responses

data class LigneCommandeResponse(
    val idLigneCommande: Long,
    val quantite: Int,
    val prixDAchat: Double,
    val livrable: Int,
    val reference: ReferenceInLigneResponse
)