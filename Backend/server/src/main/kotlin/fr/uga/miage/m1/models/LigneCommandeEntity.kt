package fr.uga.miage.m1.models

import jakarta.persistence.*

@Entity
data class LigneCommandeEntity(
    @Id
    val idLigneCommande: Long,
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
) {
    override fun hashCode(): Int = idLigneCommande.hashCode()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is LigneCommandeEntity) return false
        return idLigneCommande == other.idLigneCommande
    }
}
