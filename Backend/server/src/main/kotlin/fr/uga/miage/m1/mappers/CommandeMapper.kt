package fr.uga.miage.m1.mappers

import fr.uga.miage.m1.common.Constants
import fr.uga.miage.m1.domain.models.*
import fr.uga.miage.m1.models.CommandeEntity
import fr.uga.miage.m1.models.LigneCommandeEntity
import fr.uga.miage.m1.responses.*
import org.springframework.data.domain.Page
import org.springframework.stereotype.Component
import fr.uga.miage.m1.domain.models.LigneValidationStatus
import fr.uga.miage.m1.domain.models.ValidatePanierResult
import fr.uga.miage.m1.responses.LigneValideeInfo
import fr.uga.miage.m1.responses.ValidatePanierResponse


@Component
class CommandeMapper {

    fun CommandeEntity.toDomain(): Commande = Commande(
        nCommande = nCommande,
        description = description,
        nomType = nomType,
        dateCommande = dateCommande,
        etat = etat.name
    )

    fun CommandeEntity.toDetailDomain(): CommandeDetail = CommandeDetail(
        nCommande = nCommande,
        description = description,
        nomType = nomType,
        dateCommande = dateCommande,
        etat = etat.name,
        lignes = lignes.map { it.toDetailDomain() }
    )

    private fun LigneCommandeEntity.toDetailDomain(): LigneCommandeDetail = LigneCommandeDetail(
        idLigneCommande = idLigneCommande,
        quantite = quantite,
        prixDAchat = prixDAchat,
        livrable = livrable,
        referenceCip = reference.cip,
        referenceLibelle = reference.libelleReference,
        referencePrix = reference.prix,
        referenceStockLogique = reference.stockLogique
    )

    fun CommandeEntity.toWithEmployeDomain(): CommandeWithEmploye = CommandeWithEmploye(
        nCommande = nCommande,
        description = description,
        nomType = nomType,
        dateCommande = dateCommande,
        etat = etat.name,
        employeNom = employe.nomEmploye,
        employePrenom = employe.prenomEmploye
    )

    fun Commande.toResponse(): CommandeResponse = CommandeResponse(
        nCommande = nCommande,
        description = description,
        nomType = nomType,
        dateCommande = dateCommande,
        etat = etat
    )

    fun Page<Commande>.toPageResponse(): PageResponse<CommandeResponse> = PageResponse(
        content = content.map { it.toResponse() },
        pageNumber = number,
        pageSize = size,
        totalElements = totalElements,
        totalPages = totalPages,
        last = isLast
    )

    fun CommandeDetail.toDetailResponse(): CommandeDetailResponse = CommandeDetailResponse(
        nCommande = nCommande,
        description = description,
        nomType = nomType,
        dateCommande = dateCommande,
        etat = etat,
        lignes = lignes.map { it.toResponse() }
    )

    private fun LigneCommandeDetail.toResponse(): LigneCommandeResponse = LigneCommandeResponse(
        idLigneCommande = idLigneCommande,
        quantite = quantite,
        prixDAchat = prixDAchat,
        livrable = livrable,
        reference = ReferenceInLigneResponse(
            cip = referenceCip,
            libelleReference = referenceLibelle,
            prix = referencePrix,
            stockLogique = referenceStockLogique
        )
    )

    fun CommandeWithEmploye.toResponse(): CommandeWithEmployeResponse = CommandeWithEmployeResponse(
        nCommande = nCommande,
        description = description,
        nomType = nomType,
        dateCommande = dateCommande,
        etat = etat,
        employe = EmployeSimpleResponse(
            nom = employeNom,
            prenom = employePrenom
        )
    )

    fun Page<CommandeWithEmploye>.toPageWithEmployeResponse(): PageResponse<CommandeWithEmployeResponse> =
        PageResponse(
            content = content.map { it.toResponse() },
            pageNumber = number,
            pageSize = size,
            totalElements = totalElements,
            totalPages = totalPages,
            last = isLast
        )

    fun FillPanierResult.toResponse(): FillPanierFromTypeResponse = FillPanierFromTypeResponse(
        message = Constants.Messages.CART_FILLED_FROM_TYPE.format(commandeTypeNom),
        nPanier = nPanier,
        commandeTypeId = commandeTypeId,
        commandeTypeNom = commandeTypeNom,
        lignesCopiees = lignesCopiees.map { copiedLine ->
            LigneCopiedInfo(
                cip = copiedLine.cip,
                nomReference = copiedLine.nomReference,
                quantite = copiedLine.quantite,
                action = copiedLine.action
            )
        }
    )

    fun ValidatePanierResult.toValidatePanierResponse(): ValidatePanierResponse {
        val complete = lignesValidees.count { it.statut == LigneValidationStatus.COMPLETE }
        val partial = lignesValidees.count { it.statut == LigneValidationStatus.PARTIAL }

        return ValidatePanierResponse(
            message = if (warnings.isEmpty()) "Panier validé avec succès"
            else "Panier validé avec limitations de stock",
            nCommande = nCommande,
            etat = etat,
            dateLivraison = dateLivraison.toString(),
            lignesValidees = lignesValidees.map { ligne ->
                LigneValideeInfo(
                    idLigneCommande = ligne.idLigneCommande,
                    cip = ligne.cip,
                    libelle = ligne.libelle,
                    quantiteCommandee = ligne.quantiteCommandee,
                    quantiteLivrable = ligne.quantiteLivrable,
                    statut = ligne.statut.name
                )
            },
            totalLignes = lignesValidees.size,
            lignesCompletementLivrables = complete,
            lignesPartiellementLivrables = partial,
            warnings = warnings
        )
    }

}