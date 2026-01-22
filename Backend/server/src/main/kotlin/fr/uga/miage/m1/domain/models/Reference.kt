package fr.uga.miage.m1.domain.models

data class Reference(
    val cip: Long,
    val libelleReference: String,
    val prix: Double,
    val denomination: String,
    val stockPhysique: Int,
    val stockLogique: Int,
    val specialiteCis: Long
)
