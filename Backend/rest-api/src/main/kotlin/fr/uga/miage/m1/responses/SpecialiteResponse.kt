package fr.uga.miage.m1.responses

data class SpecialiteResponse(
    val cis: Long,
    val denomination: String?,
    val formePharmaceutique: String,
    val voieAdministration: String,
    val titulaire: String,
    val substances: List<SubstanceResponse>,
    val groupeGenerique: GroupeGeneriqueResponse?,
    val typeGenerique: String
)