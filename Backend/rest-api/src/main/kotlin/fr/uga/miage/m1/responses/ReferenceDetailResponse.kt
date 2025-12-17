package fr.uga.miage.m1.responses

data class ReferenceDetailResponse(
    val cip: Long,
    val libelleReference: String,
    val prix: Double,
    val stockPhysique: Int,
    val stockLogique: Int,
    val specialite: SpecialiteResponse?
)






