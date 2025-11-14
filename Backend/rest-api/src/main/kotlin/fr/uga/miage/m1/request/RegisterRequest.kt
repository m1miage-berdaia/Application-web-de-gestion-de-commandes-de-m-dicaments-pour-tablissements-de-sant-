package fr.uga.miage.m1.request

data class RegisterRequest(
    val nom: String,
    val prenom: String,
    val email: String,
    val telephone: Int,
    val etablissementSiret: Long,
    val password: String
)