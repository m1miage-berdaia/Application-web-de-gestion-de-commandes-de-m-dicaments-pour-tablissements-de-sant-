package fr.uga.miage.m1.domain.models

import fr.uga.miage.m1.models.enums.TypeEtablissement

data class Etablissement(
    val nSiret: Long,
    val nom: String,
    val type: TypeEtablissement,
    val adresse: String? = null,
    val codePostal: Int? = null,
    val email: String? = null
)
