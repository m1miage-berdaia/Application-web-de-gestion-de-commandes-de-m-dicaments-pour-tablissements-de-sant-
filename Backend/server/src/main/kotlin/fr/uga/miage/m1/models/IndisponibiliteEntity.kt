package fr.uga.miage.m1.models
import fr.uga.miage.m1.models.enums.StatutIndisponibilite
import jakarta.persistence.*
import java.time.LocalDate

@Entity
data class IndisponibiliteEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val idIndisponibilite: Long ,
    val dateDebut: LocalDate,
    val dateFin: LocalDate,
    @Enumerated(EnumType.ORDINAL)
    @Column(name = "STATUT", nullable = false)
    var statut: StatutIndisponibilite,
    @ManyToOne
    @JoinColumn(name = "CIS", nullable = false)
    val specialite: SpecialiteEntity,

)

