package fr.uga.miage.m1.domain.models

data class SubstanceDetail(
    val codeSubstance: Long,
    val denominationSubstance: String,
    val dosageSubstance: String?,
    val referenceSubstance: String?
)
