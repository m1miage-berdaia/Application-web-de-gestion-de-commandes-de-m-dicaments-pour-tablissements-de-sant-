package fr.uga.miage.m1.models

import fr.uga.miage.m1.models.enums.TypeEtablissement
import jakarta.persistence.*

@Entity
data class EtablissementEntity(
    @Id
    val nSiret: Long,
    @Column( length = 50, nullable = false)
    val nomEtablissement: String,
    @Enumerated(EnumType.ORDINAL)
    @Column(name = "TYPE_ETABLISSEMENT", nullable = false)
    val type: TypeEtablissement,
    @Column(length = 1000)
    val adresse: String? = null,
    val codePostal: Int? = null,
    val email: String? = null,

    @OneToMany(mappedBy = "etablissement")
    val employes: Set<EmployeEntity>
)
