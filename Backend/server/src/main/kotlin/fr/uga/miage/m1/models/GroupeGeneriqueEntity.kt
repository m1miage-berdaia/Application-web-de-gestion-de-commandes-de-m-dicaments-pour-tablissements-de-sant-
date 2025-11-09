package fr.uga.miage.m1.models
import jakarta.persistence.*
@Entity
data class GroupeGeneriqueEntity(
    @Id
    val idGroupe: Long,
    @Column(length = 1000)
    val libelleGroupe: String,
    @OneToMany(mappedBy = "groupeGenerique")
    val specialites: Set<SpecialiteEntity>
)
