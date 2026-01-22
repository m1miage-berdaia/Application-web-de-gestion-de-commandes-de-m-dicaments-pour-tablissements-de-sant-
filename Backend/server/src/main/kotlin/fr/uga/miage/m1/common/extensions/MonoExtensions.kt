package fr.uga.miage.m1.common.extensions

import reactor.core.publisher.Mono

/**
 * Extension functions for Reactor Mono to reduce boilerplate.
 */

/**
 * Returns this Mono if it emits a value, otherwise throws the provided exception.
 *
 * @param exceptionSupplier Function that creates the exception to throw
 * @return The original Mono or an error
 */
inline fun <T> Mono<T>.orElseThrow(crossinline exceptionSupplier: () -> Throwable): Mono<T> {
    return this.switchIfEmpty(Mono.defer { Mono.error(exceptionSupplier()) })
}

/**
 * Maps the emitted value and wraps it in an OK ResponseEntity.
 *
 * @param mapper Transformation function
 * @return Mono of ResponseEntity with OK status
 */
inline fun <T, R> Mono<T>.mapToOkResponse(crossinline mapper: (T) -> R): Mono<org.springframework.http.ResponseEntity<R>> {
    return this.map { mapper(it) }
        .map { org.springframework.http.ResponseEntity.ok(it) }
}

/**
 * Wraps the emitted value in an OK ResponseEntity without transformation.
 */
fun <T> Mono<T>.toOkResponse(): Mono<org.springframework.http.ResponseEntity<T>> {
    return this.map { org.springframework.http.ResponseEntity.ok(it) }
}
