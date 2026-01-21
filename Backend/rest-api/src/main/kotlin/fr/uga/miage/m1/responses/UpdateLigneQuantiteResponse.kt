package fr.uga.miage.m1.responses

data class UpdateLigneQuantiteResponse(
    val message: String,
    val idLigneCommande: Long,
    val nouvelleQuantite: Int
)
