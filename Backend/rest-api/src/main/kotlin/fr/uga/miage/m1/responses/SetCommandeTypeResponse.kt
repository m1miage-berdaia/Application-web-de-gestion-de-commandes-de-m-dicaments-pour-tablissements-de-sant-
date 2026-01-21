package fr.uga.miage.m1.responses

data class SetCommandeTypeResponse(
    val message: String,
    val nCommande: Long,
    val nomType: String
)
