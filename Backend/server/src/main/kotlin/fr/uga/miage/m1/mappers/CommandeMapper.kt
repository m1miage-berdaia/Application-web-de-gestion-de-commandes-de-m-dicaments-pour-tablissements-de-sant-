package fr.uga.miage.m1.mappers

import fr.uga.miage.m1.models.CommandeEntity
import fr.uga.miage.m1.responses.LigneCommandeResponse
import fr.uga.miage.m1.responses.CommandeResponse
import org.springframework.stereotype.Component

@Component
class CommandeMapper {
    fun toResponse(c: CommandeEntity) = CommandeResponse(
        nCommande = c.nCommande,
        dateCommande = c.dateCommande,
        etat = c.etat.name,
        description = c.description,
        nomType = c.nomType,
        lignes = c.lignes.map { l ->
            LigneCommandeResponse(
                idLigne = l.idLigneCommande,
                cip = l.reference.cip,
                libelle = l.reference.libelleReference,
                quantite = l.quantite,
                prixAchat = l.prixDAchat,
                livrable = l.livrable
            )
        }
    )
}
