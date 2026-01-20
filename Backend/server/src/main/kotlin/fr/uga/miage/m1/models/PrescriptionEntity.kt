package fr.uga.miage.m1.models
import jakarta.persistence.*
@Entity
data class PrescriptionEntity (
    @Id
    val condition: String,
    @ManyToMany
    val specialites: Set<SpecialiteEntity>

)