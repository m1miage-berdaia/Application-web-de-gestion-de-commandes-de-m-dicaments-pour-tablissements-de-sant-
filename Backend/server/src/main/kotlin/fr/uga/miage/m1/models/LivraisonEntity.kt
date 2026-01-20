package fr.uga.miage.m1.models

import jakarta.persistence.*
import java.time.LocalDate

@Entity
data class LivraisonEntity(
    @Id
    val idLivraison: Long,
    val dateLivraison: LocalDate,

    @ManyToMany(mappedBy = "livraisons")
    val lignesCommande: Set<LigneCommandeEntity>
)
