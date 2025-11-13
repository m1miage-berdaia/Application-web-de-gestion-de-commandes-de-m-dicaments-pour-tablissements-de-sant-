package fr.uga.miage.m1.repositories

import fr.uga.miage.m1.models.CommandeEntity
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface CommandeRepository : JpaRepository<CommandeEntity, Long> {

    // charge aussi les lignes et leur référence pour éviter N+1
    @EntityGraph(attributePaths = ["lignes", "lignes.reference"])
    fun findTopByEmploye_IdEmployeAndEtatOrderByDateCommandeDesc(
        idEmploye: Long,
        etat: fr.uga.miage.m1.models.enums.EtatCommande
    ): CommandeEntity?
}
