package fr.uga.miage.m1.controllers

import fr.uga.miage.m1.endpoints.CommandeEndpoints
import fr.uga.miage.m1.responses.CommandeResponse
import fr.uga.miage.m1.services.CommandeService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RestController

@RestController
class CommandeController(
    private val service: CommandeService
) : CommandeEndpoints {

    override fun getCommande(employeId: Long): ResponseEntity<CommandeResponse> =
        ResponseEntity.ok(service.getCommande(employeId))
}
