package fr.uga.miage.m1.domain.models

import java.time.LocalDate

data class ValidatePanierResult(
    val nCommande: Long,
    val etat: String,
    val dateLivraison: LocalDate,
    val lignesValidees: List<LigneValideeDetail>,
    val warnings: List<String>
)

data class LigneValideeDetail(
    val idLigneCommande: Long,
    val cip: Long,
    val libelle: String,
    val quantiteCommandee: Int,
    val quantiteLivrable: Int,
    val statut: LigneValidationStatus
)

enum class LigneValidationStatus {
    COMPLETE,
    PARTIAL,
    OUT_OF_STOCK
}
