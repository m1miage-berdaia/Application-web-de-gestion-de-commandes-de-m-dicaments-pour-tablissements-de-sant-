package fr.uga.miage.m1.models
import jakarta.persistence.*
@Entity
data class GroupeGeneriqueEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val idGroupe: Long ,
    val libelleGroupe: String,
    @OneToMany(mappedBy = "groupeGenerique")
    val specialites: Set<SpecialiteEntity>
)
