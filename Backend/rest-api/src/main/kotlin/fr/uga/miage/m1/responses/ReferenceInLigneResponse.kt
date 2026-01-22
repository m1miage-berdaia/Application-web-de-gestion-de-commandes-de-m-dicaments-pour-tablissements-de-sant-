package fr.uga.miage.m1.responses

data class ReferenceInLigneResponse(
    val cip: Long,
    val libelleReference: String,
    val prix: Double,
    val stockLogique: Int
)