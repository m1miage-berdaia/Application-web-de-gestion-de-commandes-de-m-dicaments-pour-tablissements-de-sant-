package fr.uga.miage.m1.config

import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.ReactiveSecurityContextHolder
import org.springframework.security.core.userdetails.ReactiveUserDetailsService
import org.springframework.stereotype.Component
import org.springframework.web.server.ServerWebExchange
import org.springframework.web.server.WebFilter
import org.springframework.web.server.WebFilterChain
import reactor.core.publisher.Mono

@Component
class JwtAuthFilter(
    private val jwtUtil: JwtUtil,
    private val userDetailsService: ReactiveUserDetailsService
) : WebFilter {

    private val logger = LoggerFactory.getLogger(JwtAuthFilter::class.java)

    override fun filter(exchange: ServerWebExchange, chain: WebFilterChain): Mono<Void> {
        val path = exchange.request.path.value()

        // Autoriser les endpoints publics
        if (path.startsWith("/api/auth/register") || path.startsWith("/api/auth/login")) {
            return chain.filter(exchange)
        }

        val authHeader = exchange.request.headers.getFirst("Authorization")
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            exchange.response.statusCode = HttpStatus.UNAUTHORIZED
            return exchange.response.setComplete()
        }

        val token = authHeader.substring(7)

        return Mono.just(token)
            .flatMap {
                try {
                    val username = jwtUtil.extractUsername(token)
                    userDetailsService.findByUsername(username)
                        .flatMap { userDetails ->
                            val auth = UsernamePasswordAuthenticationToken(
                                userDetails, null, userDetails.authorities
                            )
                            chain.filter(exchange)
                                .contextWrite(ReactiveSecurityContextHolder.withAuthentication(auth))
                        }
                        .switchIfEmpty(
                            Mono.defer {
                                exchange.response.statusCode = HttpStatus.UNAUTHORIZED
                                exchange.response.setComplete()
                            }
                        )
                } catch (ex: Exception) {
                    logger.error("JWT invalid or expired", ex)
                    exchange.response.statusCode = HttpStatus.UNAUTHORIZED
                    exchange.response.setComplete()
                }
            }
            .onErrorResume { ex ->
                logger.error("Error in JWT filter", ex)
                exchange.response.statusCode = HttpStatus.UNAUTHORIZED
                exchange.response.setComplete()
            }
    }
}
