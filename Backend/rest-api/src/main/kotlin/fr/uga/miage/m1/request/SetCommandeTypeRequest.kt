package fr.uga.miage.m1.request

import jakarta.validation.constraints.NotBlank

data class SetCommandeTypeRequest(
    @field:NotBlank(message = "Command type name is required")
    val nomType: String
)
