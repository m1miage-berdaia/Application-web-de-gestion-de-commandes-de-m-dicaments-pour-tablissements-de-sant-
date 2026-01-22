package fr.uga.miage.m1.common.utils

import fr.uga.miage.m1.common.extensions.component1
import fr.uga.miage.m1.common.extensions.component2
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono

/**
 * Utility functions for reactive pagination.
 */
object PageUtils {

    /**
     * Creates a reactive Page from a Flux of content and a count Mono.
     * Automatically applies pagination (skip/take) to the content flux.
     *
     * @param contentFlux The flux of all items
     * @param countMono The total count of items
     * @param pageable The pagination information
     * @param mapper Optional transformation function for each item
     * @return A Mono of Page containing the paginated and mapped results
     */
    fun <T, R> createPage(
        contentFlux: Flux<T>,
        countMono: Mono<Long>,
        pageable: Pageable,
        mapper: (T) -> R
    ): Mono<Page<R>> {
        val paginatedContent = contentFlux
            .skip(pageable.offset)
            .take(pageable.pageSize.toLong())
            .map(mapper)
            .collectList()

        return paginatedContent.zipWith(countMono)
            .map { (content, totalElements) ->
                PageImpl(content, pageable, totalElements)
            }
    }

    /**
     * Creates a reactive Page without transformation.
     */
    fun <T> createPage(
        contentFlux: Flux<T>,
        countMono: Mono<Long>,
        pageable: Pageable
    ): Mono<Page<T>> {
        return createPage(contentFlux, countMono, pageable) { it }
    }
}
