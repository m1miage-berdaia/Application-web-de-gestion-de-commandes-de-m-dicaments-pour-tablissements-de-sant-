package fr.uga.miage.m1.mappers

import fr.uga.miage.m1.models.ReferenceEntity
import fr.uga.miage.m1.responses.ReferenceResponse
import org.springframework.stereotype.Component

@Component
class ReferenceMapper {
    fun toResponse(e: ReferenceEntity) = ReferenceResponse(
        cip = e.cip,
        libelle = e.libelleReference,
        prix = e.prix,
        stockPhysique = e.stockPhysique,
        stockLogique = e.stockLogique,
        cis = e.specialite.cis
    )
}
