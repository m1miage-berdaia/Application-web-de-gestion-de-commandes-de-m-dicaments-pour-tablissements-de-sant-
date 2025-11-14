package fr.uga.miage.m1.models


import fr.uga.miage.m1.models.enums.EtatCommande
import jakarta.persistence.*
import java.time.LocalDate

@Entity
data class CommandeEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val nCommande: Long,
    val description: String,
    val nomType: String? = null,
    val dateCommande: LocalDate,

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "ETAT", nullable = false)
    var etat: EtatCommande,

    @ManyToOne
    @JoinColumn(name = "ID_EMPLOYE", nullable = false)
    val employe: EmployeEntity,

    @OneToMany(mappedBy = "commande")
    val lignes: Set<LigneCommandeEntity>
)
