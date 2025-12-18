package fr.uga.miage.m1.models

import jakarta.persistence.*

@Entity
data class GroupeGeneriqueEntity(
    @Id
    val idGroupe: Long,
    @Column(length = 1000)
    val libelleGroupe: String?,

    @OneToMany(mappedBy = "groupeGenerique")
    val specialites: Set<SpecialiteEntity> = emptySet()
) {
    override fun hashCode(): Int = idGroupe.hashCode()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is GroupeGeneriqueEntity) return false
        return idGroupe == other.idGroupe
    }
}
