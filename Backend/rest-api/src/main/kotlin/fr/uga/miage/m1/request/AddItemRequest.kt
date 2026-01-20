package fr.uga.miage.m1.request

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotNull

data class AddItemRequest(
    @field:NotNull(message = "CIP is required")
    val cip: Long,

    @field:Min(value = 1, message = "Quantity must be at least 1")
    val quantite: Int,

    val confirmedAlerts: Set<String> = emptySet()
)
