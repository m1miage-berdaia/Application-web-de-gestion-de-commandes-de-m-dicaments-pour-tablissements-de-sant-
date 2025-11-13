package fr.uga.miage.m1.responses

data class ReferenceResponse(
    val cip: Long,
    val libelle: String,
    val prix: Double,
    val stockPhysique: Int,
    val stockLogique: Int,
    val cis: Long
)
