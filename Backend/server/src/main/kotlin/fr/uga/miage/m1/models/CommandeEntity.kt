package fr.uga.miage.m1.models

import fr.uga.miage.m1.models.enums.EtatCommande
import jakarta.persistence.*
import java.time.LocalDate

@Entity
@Table(name = "commande_entity")
data class CommandeEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val nCommande: Long = 0,

    val description: String,
    val nomType: String? = null,
    val dateCommande: LocalDate,

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "ETAT", nullable = false)
    var etat: EtatCommande,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_EMPLOYE", nullable = false)
    val employe: EmployeEntity,

    @OneToMany(mappedBy = "commande", fetch = FetchType.LAZY)
    val lignes: Set<LigneCommandeEntity> = emptySet()
) {
    override fun hashCode(): Int = nCommande.hashCode()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is CommandeEntity) return false
        return nCommande == other.nCommande
    }
}
