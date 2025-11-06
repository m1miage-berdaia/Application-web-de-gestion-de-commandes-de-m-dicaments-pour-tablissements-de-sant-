package fr.uga.miage.m1.models
import fr.uga.miage.m1.models.enums.NatureSubstance
import jakarta.persistence.*

@Entity
data class SubstanceEntity(
    @Id
    val codeSubstance: Long,
    val nomSubstance: String,
    val dosage: String,
    val reference :String,

    @Enumerated(EnumType.STRING)
    @Column(name = "NATURE")
    val nature: NatureSubstance,
    @ManyToMany
    val specialites: Set<SpecialiteEntity>
)
