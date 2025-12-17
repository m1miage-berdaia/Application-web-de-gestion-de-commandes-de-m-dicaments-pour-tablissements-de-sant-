package fr.uga.miage.m1.adapters.out.jpa

import com.htech.data.jpa.reactive.repository.ReactiveJpaRepository
import fr.uga.miage.m1.models.ReferenceEntity


interface JpaReferenceRepository : ReactiveJpaRepository<ReferenceEntity, Long> {
}
