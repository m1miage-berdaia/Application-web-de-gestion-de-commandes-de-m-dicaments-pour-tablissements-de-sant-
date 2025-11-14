package fr.uga.miage.m1.mappers

import fr.uga.miage.m1.domain.models.Etablissement
import fr.uga.miage.m1.models.EtablissementEntity
import org.springframework.stereotype.Component

@Component
class EtablissementMapper {

    fun toDomain(entity: EtablissementEntity): Etablissement = Etablissement(
        nSiret = entity.siret,
        nom = entity.nomEtablissement,
        type = entity.type,
        adresse = entity.adresse,
        codePostal = entity.codePostal,
        email = entity.email
    )

}
