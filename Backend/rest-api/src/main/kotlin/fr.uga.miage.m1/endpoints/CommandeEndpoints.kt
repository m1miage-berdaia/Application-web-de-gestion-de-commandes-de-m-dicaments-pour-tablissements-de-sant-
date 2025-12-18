package fr.uga.miage.m1.endpoints

import fr.uga.miage.m1.responses.CommandeResponse
import io.swagger.v3.oas.annotations.Operation
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/commandes")
interface CommandeEndpoints {

    @Operation(summary = "Récupérer le panier d'un employé")
    @GetMapping("/panier")
    fun getCommande(
        @RequestParam("employeId") employeId: Long
    ): ResponseEntity<CommandeResponse>
}
