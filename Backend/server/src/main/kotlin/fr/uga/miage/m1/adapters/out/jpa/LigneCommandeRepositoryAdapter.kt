package fr.uga.miage.m1.adapters.out.jpa

import fr.uga.miage.m1.common.Constants
import fr.uga.miage.m1.common.extensions.component1
import fr.uga.miage.m1.common.extensions.component2
import fr.uga.miage.m1.domain.models.LigneCommandeSimple
import fr.uga.miage.m1.domain.ports.out.LigneCommandeRepositoryPort
import fr.uga.miage.m1.models.CommandeEntity
import fr.uga.miage.m1.models.LigneCommandeEntity
import fr.uga.miage.m1.models.ReferenceEntity
import org.springframework.stereotype.Component
import reactor.core.publisher.Mono

@Component
class LigneCommandeRepositoryAdapter(
    private val jpaLigneCommandeRepository: JpaLigneCommandeRepository,
    private val jpaCommandeRepository: JpaCommandeRepository,
    private val jpaReferenceRepository: JpaReferenceRepository
) : LigneCommandeRepositoryPort {

    override fun findByCommandeIdAndCip(commandeId: Long, cip: Long): Mono<LigneCommandeSimple> {
        return jpaLigneCommandeRepository.findByCommandeIdAndCip(commandeId, cip)
            .map { entity ->
                LigneCommandeSimple(
                    idLigneCommande = entity.idLigneCommande,
                    quantite = entity.quantite,
                    prixDAchat = entity.prixDAchat,
                    livrable = entity.livrable
                )
            }
    }

    override fun updateQuantite(idLigneCommande: Long, quantite: Int): Mono<Unit> {
        return jpaLigneCommandeRepository.findById<LigneCommandeEntity>(idLigneCommande)
            .flatMap { ligne ->
                val updated = ligne.copy(quantite = quantite)
                jpaLigneCommandeRepository.save(updated)
            }
            .thenReturn(Unit)
    }

    override fun createLigneCommande(
        commandeId: Long,
        cip: Long,
        quantite: Int,
        prixAchat: Double
    ): Mono<Long> {
        return jpaLigneCommandeRepository.findMaxId()
            .flatMap { maxId ->
                val newId = maxId + 1
                jpaCommandeRepository.findById<CommandeEntity>(commandeId)
                    .zipWith(jpaReferenceRepository.findById<ReferenceEntity>(cip))
                    .flatMap { (commande, reference) ->
                        val newLigne = LigneCommandeEntity(
                            idLigneCommande = newId,
                            prixDAchat = prixAchat,
                            livrable = 0,
                            quantite = quantite,
                            commande = commande,
                            livraisons = emptySet(),
                            reference = reference
                        )
                        jpaLigneCommandeRepository.save(newLigne)
                            .map { it.idLigneCommande }
                    }
            }
    }

    override fun updateLigneQuantiteByIdAndEmployeEmail(
        ligneId: Long,
        employeEmail: String,
        quantite: Int
    ): Mono<Unit> {
        return jpaLigneCommandeRepository
            .updateQuantiteByIdAndEmployeEmail(ligneId, employeEmail, quantite)
            .flatMap { rowsAffected ->
                if (rowsAffected > 0) Mono.just(Unit) else Mono.empty()
            }
    }

    override fun deleteLigneByIdAndEmployeEmail(ligneId: Long, employeEmail: String): Mono<Unit> {
        return jpaLigneCommandeRepository
            .deleteByIdAndEmployeEmail(ligneId, employeEmail)
            .flatMap { rowsAffected ->
                if (rowsAffected > 0) Mono.just(Unit) else Mono.empty()
            }
    }

    override fun upsertLigneCommande(
        commandeId: Long,
        cip: Long,
        quantite: Int,
        prixAchat: Double
    ): Mono<String> {
        return jpaLigneCommandeRepository.upsertLigneCommande(commandeId, cip, quantite, prixAchat)
            .flatMap {
                jpaLigneCommandeRepository.findByCommandeIdAndCip(commandeId, cip)
                    .map { ligne ->
                        if (ligne.quantite > quantite) Constants.LineAction.UPDATED
                        else Constants.LineAction.ADDED
                    }
            }
    }
    override fun updateLivrableByLigneId(ligneId: Long, livrable: Int): Mono<Unit> {
        return jpaLigneCommandeRepository.updateLivrable(ligneId, livrable)
            .flatMap { rowsAffected ->
                if (rowsAffected > 0) Mono.just(Unit)
                else Mono.empty()
            }
    }

}
