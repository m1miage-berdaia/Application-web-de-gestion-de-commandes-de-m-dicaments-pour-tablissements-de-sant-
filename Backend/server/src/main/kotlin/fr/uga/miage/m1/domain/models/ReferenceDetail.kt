package fr.uga.miage.m1.domain.models

data class ReferenceDetail(
    val cip: Long,
    val libelleReference: String,
    val prix: Double,
    val stockPhysique: Int,
    val stockLogique: Int,
    val specialite: SpecialiteDetail?
)
