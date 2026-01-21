package fr.uga.miage.m1.domain.services

import fr.uga.miage.m1.domain.ports.`in`.LigneCommandeUseCases
import fr.uga.miage.m1.domain.ports.out.LigneCommandeRepositoryPort
import org.springframework.stereotype.Service
import reactor.core.publisher.Mono

@Service
class LigneCommandeService(
    private val ligneCommandeRepository: LigneCommandeRepositoryPort
) : LigneCommandeUseCases {

    override fun updateLigneQuantite(ligneId: Long, employeEmail: String, quantite: Int): Mono<Unit> {
        return ligneCommandeRepository.updateLigneQuantiteByIdAndEmployeEmail(ligneId, employeEmail, quantite)
    }

    override fun deleteLigne(ligneId: Long, employeEmail: String): Mono<Unit> {
        return ligneCommandeRepository.deleteLigneByIdAndEmployeEmail(ligneId, employeEmail)
    }
}
