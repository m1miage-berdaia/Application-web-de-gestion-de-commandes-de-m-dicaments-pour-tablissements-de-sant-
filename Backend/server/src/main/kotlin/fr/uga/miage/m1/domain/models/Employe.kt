package fr.uga.miage.m1.domain.models


data class Employe(
    val id: Long? = null,
    val nom: String,
    val prenom: String,
    val email: String,
    val telephone: Int,
    val etablissementSiret: Long,
    val encryptedPassword: String
)
