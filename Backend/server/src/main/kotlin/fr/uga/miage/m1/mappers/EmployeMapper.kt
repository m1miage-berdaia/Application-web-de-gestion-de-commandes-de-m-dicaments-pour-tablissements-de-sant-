package fr.uga.miage.m1.mappers

import fr.uga.miage.m1.domain.models.Employe
import fr.uga.miage.m1.domain.models.EmployeInfo
import fr.uga.miage.m1.models.EmployeEntity
import fr.uga.miage.m1.models.EtablissementEntity
import fr.uga.miage.m1.request.RegisterRequest
import fr.uga.miage.m1.responses.EmployeInfoResponse
import fr.uga.miage.m1.responses.EtablissementInfoResponse
import org.springframework.stereotype.Component

@Component
class EmployeMapper {

    fun EmployeEntity.toDomain(): Employe = Employe(
        id = idEmploye,
        nom = nomEmploye,
        prenom = prenomEmploye,
        email = email,
        telephone = telephone,
        etablissementSiret = etablissement.siret,
        encryptedPassword = encryptedPassword
    )

    fun EmployeEntity.toEmployeInfo(): EmployeInfo = EmployeInfo(
        id = idEmploye!!,
        nom = nomEmploye,
        prenom = prenomEmploye,
        email = email,
        telephone = telephone,
        etablissementSiret = etablissement.siret,
        etablissementNom = etablissement.nomEtablissement,
        etablissementAdresse = etablissement.adresse.orEmpty(),
        etablissementCodePostal = etablissement.codePostal ?: 0,
        etablissementType = etablissement.type.name
    )

    fun Employe.toEntity(etablissement: EtablissementEntity): EmployeEntity =
        EmployeEntity(
            idEmploye = id,
            nomEmploye = nom,
            prenomEmploye = prenom,
            email = email,
            telephone = telephone,
            etablissement = etablissement,
            commandes = emptySet(),
            encryptedPassword = encryptedPassword
        )

    fun RegisterRequest.toDomain(): Employe = Employe(
        id = null,
        nom = nom.trim(),
        prenom = prenom.trim(),
        email = email.trim().lowercase(),
        telephone = telephone,
        etablissementSiret = etablissementSiret,
        encryptedPassword = password
    )

    fun EmployeInfo.toInfoResponse(): EmployeInfoResponse = EmployeInfoResponse(
        id = id,
        nom = nom,
        prenom = prenom,
        email = email,
        telephone = telephone,
        etablissement = EtablissementInfoResponse(
            siret = etablissementSiret,
            nom = etablissementNom,
            adresse = etablissementAdresse,
            codePostal = etablissementCodePostal,
            type = etablissementType
        )
    )
}
