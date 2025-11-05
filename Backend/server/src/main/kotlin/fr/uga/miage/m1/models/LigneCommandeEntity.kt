package fr.uga.miage.m1.models

import jakarta.persistence.*

@Entity

data class LigneCommandeEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val idLigneCommande: Long ,
    val prixDAchat: Double,
    var livrable: Int,
    val quantite: Int,
    @ManyToOne
    @JoinColumn(name = "N_COMMANDE")
    val commande: CommandeEntity,
    @ManyToMany
    var livraisons: Set<LivraisonEntity>,

    @ManyToOne
    @JoinColumn(name = "CIP", nullable = false)
    val reference: ReferenceEntity
)
