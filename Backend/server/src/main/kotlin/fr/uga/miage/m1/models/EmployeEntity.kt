package fr.uga.miage.m1.models

import jakarta.persistence.*

@Entity
@Table(name = "employe_entity")
data class EmployeEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "employe_seq_gen")
    @SequenceGenerator(
        name = "employe_seq_gen",
        sequenceName = "EMPLOYE_SEQ",
        allocationSize = 1
    )
    var idEmploye: Long? = null,

    val nomEmploye: String,
    val prenomEmploye: String,

    @Column(unique = true, nullable = false)
    val email: String,

    val telephone: Int,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "N_SIRET", nullable = false)
    val etablissement: EtablissementEntity,

    @OneToMany(mappedBy = "employe", fetch = FetchType.LAZY)
    val commandes: Set<CommandeEntity> = emptySet(),

    @Column(nullable = false)
    val encryptedPassword: String
) {
    override fun hashCode(): Int = idEmploye?.hashCode() ?: 0

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is EmployeEntity) return false
        return idEmploye == other.idEmploye
    }
}
