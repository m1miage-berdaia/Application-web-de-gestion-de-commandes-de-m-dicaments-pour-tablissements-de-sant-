package fr.uga.miage.m1.models

import fr.uga.miage.m1.models.enums.TypeGenerique
import jakarta.persistence.*

@Entity
data class SpecialiteEntity(
    @Id
    @Column(name = "CIS")
    val cis: Long,
    val description: String? = null,

    @Column(name = "FORME_PHARMACEUTIQUE", nullable = false)
    val formePharmaceutique: String,

    @Column(name = "VOIE_D_ADMINISTRATION", nullable = false)
    val voieAdministration: String,

    val titulaire: String,

    @ManyToOne
    @JoinColumn(name = "ID_GROUPE")
    val groupeGenerique: GroupeGeneriqueEntity?,

    @OneToMany(mappedBy = "specialite")
    val references: Set<ReferenceEntity> = emptySet(),

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "TYPE_GENERIQUE", nullable = false)
    val typegenerique: TypeGenerique,

    @ManyToMany(mappedBy = "specialites")
    val substances: Set<SubstanceEntity> = emptySet(),

    @ManyToMany(mappedBy = "specialites")
    val prescriptions: Set<PrescriptionEntity> = emptySet(),

    @OneToMany(mappedBy = "specialite")
    val indisponibilites: Set<IndisponibiliteEntity> = emptySet()
) {
    override fun hashCode(): Int = cis.hashCode()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is SpecialiteEntity) return false
        return cis == other.cis
    }
}
