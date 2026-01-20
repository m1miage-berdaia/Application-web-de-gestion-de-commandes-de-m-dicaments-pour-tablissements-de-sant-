package fr.uga.miage.m1.mappers

import fr.uga.miage.m1.domain.models.Etablissement
import fr.uga.miage.m1.models.EtablissementEntity
import org.springframework.stereotype.Component

@Component
class EtablissementMapper {

    fun EtablissementEntity.toDomain(): Etablissement = Etablissement(
        nSiret = siret,
        nom = nomEtablissement,
        type = type,
        adresse = adresse,
        codePostal = codePostal,
        email = email
    )
}
