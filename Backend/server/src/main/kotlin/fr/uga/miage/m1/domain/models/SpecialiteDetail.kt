package fr.uga.miage.m1.domain.models

data class SpecialiteDetail(
    val cis: Long,
    val denomination: String?,
    val formePharmaceutique: String,
    val voieAdministration: String,
    val titulaire: String,
    val substances: Collection<SubstanceDetail>,
    val groupeGenerique: GroupeGeneriqueDetail?,
    val typeGenerique: String
)