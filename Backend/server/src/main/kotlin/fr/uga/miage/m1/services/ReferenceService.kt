package fr.uga.miage.m1.services

import fr.uga.miage.m1.mappers.ReferenceMapper
import fr.uga.miage.m1.repositories.ReferenceRepository
import fr.uga.miage.m1.responses.ReferenceResponse
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import org.springframework.transaction.annotation.Transactional

@Service
class ReferenceService(
    private val repo: ReferenceRepository,
    private val mapper: ReferenceMapper
) {

    @Transactional(readOnly = true)
    fun getAll(cis: Long?): Collection<ReferenceResponse> {
        val list = if (cis != null) repo.findBySpecialite_Cis(cis) else repo.findAll()
        if (list.isEmpty() && cis != null) {
            throw ResponseStatusException(HttpStatus.NOT_FOUND, "Aucune référence pour la spécialité CIS=$cis")
        }
        return list.map(mapper::toResponse)
    }
}
