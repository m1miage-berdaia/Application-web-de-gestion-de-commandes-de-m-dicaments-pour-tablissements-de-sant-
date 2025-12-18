package fr.uga.miage.m1.request

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank

data class RegisterRequest(
    val nom: String,
    val prenom: String,
    @field:NotBlank(message = "Email is required")
    @field:Email(message = "Email must be valid")
    val email: String,
    val telephone: Int,
    val etablissementSiret: Long,
    val password: String
)