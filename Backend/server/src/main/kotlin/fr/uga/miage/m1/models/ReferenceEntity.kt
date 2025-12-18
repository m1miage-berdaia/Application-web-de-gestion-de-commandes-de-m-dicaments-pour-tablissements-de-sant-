package fr.uga.miage.m1.models
import jakarta.persistence.*
@Entity
data class ReferenceEntity(
    @Id
    @Column(name = "CIP")
    val cip: Long,
    @Column(length = 1000)
    val libelleReference: String,
    val prix: Double,
    var stockPhysique: Int,
    var stockLogique: Int,
    @ManyToOne
    @JoinColumn(name = "CIS", nullable = false)
    val specialite: SpecialiteEntity,
    @OneToMany(mappedBy = "reference")
    val lignesCommande: Set<LigneCommandeEntity>
)
