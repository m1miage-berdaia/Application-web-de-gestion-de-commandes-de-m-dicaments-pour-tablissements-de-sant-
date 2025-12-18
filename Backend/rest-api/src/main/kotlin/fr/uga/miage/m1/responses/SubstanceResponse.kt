package fr.uga.miage.m1.responses

data class SubstanceResponse(
    val codeSubstance: Long,
    val denominationSubstance: String,
    val dosageSubstance: String?,
    val referenceSubstance: String?
)
