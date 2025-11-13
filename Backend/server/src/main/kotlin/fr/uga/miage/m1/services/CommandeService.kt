package fr.uga.miage.m1.services

import fr.uga.miage.m1.mappers.CommandeMapper
import fr.uga.miage.m1.models.enums.EtatCommande
import fr.uga.miage.m1.repositories.CommandeRepository
import fr.uga.miage.m1.responses.CommandeResponse
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException

@Service
class CommandeService(
    private val repo: CommandeRepository,
    private val mapper: CommandeMapper
) {
    @Transactional(readOnly = true)
    fun getCommande(employeId: Long): CommandeResponse {
        val cmd = repo.findTopByEmploye_IdEmployeAndEtatOrderByDateCommandeDesc(
            employeId, EtatCommande.PANIER
        ) ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "Aucun panier pour l'employé $employeId")
        return mapper.toResponse(cmd)
    }
}
