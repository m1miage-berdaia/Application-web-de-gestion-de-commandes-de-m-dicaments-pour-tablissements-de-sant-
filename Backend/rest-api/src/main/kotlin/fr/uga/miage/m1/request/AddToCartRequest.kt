package fr.uga.miage.m1.request

import jakarta.validation.constraints.Min

data class AddToCartRequest(
    val cip: Long,
    @field:Min(value = 1, message = "Quantity must be at least 1")
    val quantite: Int
)
