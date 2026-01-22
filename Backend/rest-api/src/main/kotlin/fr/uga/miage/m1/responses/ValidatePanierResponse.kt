package fr.uga.miage.m1.responses

data class ValidatePanierResponse(
    val message: String,
    val nCommande: Long,
    val etat: String,
    val dateLivraison: String,
    val lignesValidees: List<LigneValideeInfo>,
    val totalLignes: Int,
    val lignesCompletementLivrables: Int,
    val lignesPartiellementLivrables: Int,
    val warnings: List<String>
)

data class LigneValideeInfo(
    val idLigneCommande: Long,
    val cip: Long,
    val libelle: String,
    val quantiteCommandee: Int,
    val quantiteLivrable: Int,
    val statut: String
)
