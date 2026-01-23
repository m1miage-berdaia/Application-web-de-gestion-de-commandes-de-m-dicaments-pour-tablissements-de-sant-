package fr.uga.miage.m1.integration

import fr.uga.miage.m1.models.*
import fr.uga.miage.m1.models.enums.EtatCommande
import fr.uga.miage.m1.models.enums.TypeEtablissement
import fr.uga.miage.m1.models.enums.TypeGenerique
import fr.uga.miage.m1.request.RegisterRequest
import fr.uga.miage.m1.request.LoginRequest
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import java.time.LocalDate
import kotlin.random.Random

object TestDataFactory {

    private val passwordEncoder = BCryptPasswordEncoder()

    fun createTestEtablissement(
        siret: Long = 12345678901234L,
        nom: String = "Hôpital Test"
    ): EtablissementEntity {
        return EtablissementEntity(
            siret = siret,
            nomEtablissement = nom,
            type = TypeEtablissement.HOPITAL,
            adresse = "123 Rue de Test",
            codePostal = 38000,
            email = "hopital@test.fr",
            employes = emptySet()
        )
    }

    fun createTestEmployeEntity(
        email: String = "test@example.com",
        password: String = "password123",
        etablissement: EtablissementEntity
    ): EmployeEntity {
        return EmployeEntity(
            idEmploye = null,
            nomEmploye = "Dupont",
            prenomEmploye = "Jean",
            email = email,
            telephone = 612345678,
            etablissement = etablissement,
            commandes = emptySet(),
            encryptedPassword = passwordEncoder.encode(password)
        )
    }

    /**
     * Creates a test CommandeEntity matching your actual entity structure
     */
    fun createTestCommande(
        employe: EmployeEntity,
        etat: EtatCommande = EtatCommande.EN_COURS,
        nCommande: Long = Random.nextLong(100000, 999999), // Generate random order number
        description: String = "Commande de test",
        nomType: String? = "Type Standard",
        dateCommande: LocalDate = LocalDate.now()
    ): CommandeEntity {
        return CommandeEntity(
            nCommande = nCommande,
            description = description,
            nomType = nomType,
            dateCommande = dateCommande,
            etat = etat,
            employe = employe,
            lignes = emptySet()
        )
    }

    fun createRegisterRequest(
        email: String = "newuser@example.com",
        password: String = "SecurePass123!",
        siret: Long = 12345678901234L
    ): RegisterRequest {
        return RegisterRequest(
            nom = "Martin",
            prenom = "Sophie",
            email = email,
            telephone = 623456789,
            etablissementSiret = siret,
            password = password
        )
    }

    fun createLoginRequest(
        email: String = "test@example.com",
        password: String = "password123"
    ): LoginRequest {
        return LoginRequest(
            email = email,
            password = password
        )
    }
    fun createTestSpecialite(
        cis: Long = 123456L
    ): SpecialiteEntity {
        return SpecialiteEntity(
            cis = cis,
            description = "Spécialité de test",
            formePharmaceutique = "Comprimé",
            voieAdministration = "Orale",
            titulaire = "Laboratoire Test",
            groupeGenerique = null,
            references = emptySet(),
            typegenerique = TypeGenerique.GENERIQUE,
            substances = emptySet(),
            prescriptions = emptySet(),
            indisponibilites = emptySet()
        )
    }

    fun createTestReference(
        cip: Long,
        libelleProduit: String = "Produit Test",
        libelleReference: String = "REF-TEST-$cip",
        prix: Double = 10.50,
        stock: Int = 100,
        stockPhysique: Int = 100,
        stockLogique: Int = 100,
        specialite: SpecialiteEntity = createTestSpecialite()
    ): ReferenceEntity {
        return ReferenceEntity(
            cip = cip,
            libelleReference = libelleReference,
            prix = prix,
            stockPhysique = stockPhysique,
            stockLogique = stockLogique,
            lignesCommande = emptySet(),
            specialite = specialite
        )
    }


}
