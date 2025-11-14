package fr.uga.miage.m1.domain.ports.`in`

import fr.uga.miage.m1.domain.models.Reference
import org.springframework.data.domain.Page

interface ReferenceUseCases {
    fun getAllReferences(page: Int, size: Int): Page<Reference>
}
