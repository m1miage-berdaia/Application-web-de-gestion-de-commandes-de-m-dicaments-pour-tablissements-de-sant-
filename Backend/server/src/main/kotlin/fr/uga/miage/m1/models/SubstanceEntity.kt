package fr.uga.miage.m1.models

import fr.uga.miage.m1.models.enums.NatureSubstance
import jakarta.persistence.*

@Entity
data class SubstanceEntity(
    @Id
    val codeSubstance: Long,
    @Column(length = 1000)
    val nomSubstance: String,
    @Column(nullable = true, length = 1000)
    val dosage: String?,
    @Column(nullable = true, length = 1000)
    val reference: String?,

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "NATURE")
    val nature: NatureSubstance,

    @ManyToMany
    val specialites: Set<SpecialiteEntity> = emptySet()
) {
    override fun hashCode(): Int = codeSubstance.hashCode()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is SubstanceEntity) return false
        return codeSubstance == other.codeSubstance
    }
}
