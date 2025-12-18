package fr.uga.miage.m1.responses

data class EmployeInfoResponse(
    val id: Long,
    val nom: String,
    val prenom: String,
    val email: String,
    val telephone: Int,
    val etablissement: EtablissementInfoResponse
)
data class EtablissementInfoResponse(
    val siret: Long,
    val nom: String,
    val adresse: String,
    val codePostal: Int,
    val type: String
)