package fr.uga.miage.m1.mappers

import fr.uga.miage.m1.domain.models.Commande
import fr.uga.miage.m1.domain.models.CommandeDetail
import fr.uga.miage.m1.domain.models.CommandeWithEmploye
import fr.uga.miage.m1.domain.models.LigneCommandeDetail
import fr.uga.miage.m1.responses.*
import org.springframework.data.domain.Page
import org.springframework.stereotype.Component

@Component
class CommandeMapper {

    fun toResponse(domain: Commande): CommandeResponse = CommandeResponse(
        nCommande = domain.nCommande,
        description = domain.description,
        nomType = domain.nomType,
        dateCommande = domain.dateCommande,
        etat = domain.etat
    )

    fun toPageResponse(page: Page<Commande>): PageResponse<CommandeResponse> = PageResponse(
        content = page.content.map { toResponse(it) },
        pageNumber = page.number,
        pageSize = page.size,
        totalElements = page.totalElements,
        totalPages = page.totalPages,
        last = page.isLast
    )

    fun toDetailResponse(domain: CommandeDetail): CommandeDetailResponse = CommandeDetailResponse(
        nCommande = domain.nCommande,
        description = domain.description,
        nomType = domain.nomType,
        dateCommande = domain.dateCommande,
        etat = domain.etat,
        lignes = domain.lignes.map { toLigneResponse(it) }
    )

    private fun toLigneResponse(domain: LigneCommandeDetail): LigneCommandeResponse = LigneCommandeResponse(
        idLigneCommande = domain.idLigneCommande,
        quantite = domain.quantite,
        prixDAchat = domain.prixDAchat,
        livrable = domain.livrable,
        reference = ReferenceInLigneResponse(
            cip = domain.referenceCip,
            libelleReference = domain.referenceLibelle,
            prix = domain.referencePrix
        )
    )

    fun toWithEmployeResponse(domain: CommandeWithEmploye): CommandeWithEmployeResponse = CommandeWithEmployeResponse(
        nCommande = domain.nCommande,
        description = domain.description,
        nomType = domain.nomType,
        dateCommande = domain.dateCommande,
        etat = domain.etat,
        employe = EmployeSimpleResponse(
            nom = domain.employeNom,
            prenom = domain.employePrenom
        )
    )

    fun toPageWithEmployeResponse(page: Page<CommandeWithEmploye>): PageResponse<CommandeWithEmployeResponse> = PageResponse(
        content = page.content.map { toWithEmployeResponse(it) },
        pageNumber = page.number,
        pageSize = page.size,
        totalElements = page.totalElements,
        totalPages = page.totalPages,
        last = page.isLast
    )
}
