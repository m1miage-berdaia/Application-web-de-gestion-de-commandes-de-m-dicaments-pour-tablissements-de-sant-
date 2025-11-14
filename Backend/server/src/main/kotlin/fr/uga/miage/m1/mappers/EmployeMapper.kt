package fr.uga.miage.m1.mappers

import fr.uga.miage.m1.domain.models.Employe
import fr.uga.miage.m1.models.EmployeEntity
import fr.uga.miage.m1.models.EtablissementEntity
import fr.uga.miage.m1.request.RegisterRequest
import org.springframework.stereotype.Component

@Component
class EmployeMapper {

    fun toDomain(entity: EmployeEntity): Employe = Employe(
        id = entity.idEmploye,
        nom = entity.nomEmploye,
        prenom = entity.prenomEmploye,
        email = entity.email,
        telephone = entity.telephone,
        etablissementSiret = entity.etablissement.siret,
        encryptedPassword = entity.encryptedPassword,
    )

    fun toEntity(domain: Employe, etablissement: EtablissementEntity): EmployeEntity =
        EmployeEntity(
            idEmploye = domain.id,
            nomEmploye = domain.nom,
            prenomEmploye = domain.prenom,
            email = domain.email,
            telephone = domain.telephone,
            etablissement = etablissement,
            commandes = emptySet(),
            encryptedPassword = domain.encryptedPassword,
        )

    fun toDomain(req: RegisterRequest): Employe {
        return Employe(
            id = null,
            nom = req.nom,
            prenom = req.prenom,
            email = req.email,
            telephone = req.telephone,
            etablissementSiret = req.etablissementSiret,
            encryptedPassword = req.password
        )
    }

}
