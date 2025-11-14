package fr.uga.miage.m1.domain.ports.out

import fr.uga.miage.m1.domain.models.Etablissement

interface EtablissementRepositoryPort {
    fun findById(nSiret: Long): Etablissement?
    fun existsById(nSiret: Long): Boolean
    fun findAll(): Collection<Etablissement>
    fun deleteById(nSiret: Long)
}
