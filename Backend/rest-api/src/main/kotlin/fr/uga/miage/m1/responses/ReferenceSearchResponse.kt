package fr.uga.miage.m1.responses

data class ReferenceSearchResponse(
    val cip: Long,
    val libelleReference: String,
    val denomination: String,
    val prix: Double
)
