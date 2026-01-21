package fr.uga.miage.m1.responses

data class AddToCartResponse(
    val message: String,
    val nCommande: Long,
    val idLigneCommande: Long
)
