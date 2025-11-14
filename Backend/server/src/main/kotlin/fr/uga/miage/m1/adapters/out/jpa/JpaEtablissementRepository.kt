package fr.uga.miage.m1.adapters.out.jpa


import fr.uga.miage.m1.models.EtablissementEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface JpaEtablissementRepository : JpaRepository<EtablissementEntity, Long>{
    fun findBySiret(siret: Long): EtablissementEntity?
}
