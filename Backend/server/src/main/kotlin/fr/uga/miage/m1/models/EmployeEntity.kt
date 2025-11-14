package fr.uga.miage.m1.models
import jakarta.persistence.*
@Entity
data class EmployeEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val idEmploye: Long?=null,
    val nomEmploye: String,
    val prenomEmploye: String,
    val email: String,
    val telephone: Int,
    @ManyToOne
    @JoinColumn(name = "N_SIRET", nullable = false)
    val etablissement: EtablissementEntity,
    @OneToMany(mappedBy = "employe")
    val commandes: Set<CommandeEntity> = emptySet(),
    @Column(nullable = false)
    val encryptedPassword: String
)
