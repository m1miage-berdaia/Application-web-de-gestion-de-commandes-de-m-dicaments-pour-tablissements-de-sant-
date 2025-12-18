package fr.uga.miage.m1.config

import org.slf4j.LoggerFactory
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

        if (path.startsWith("/api/auth/register") || path.startsWith("/api/auth/login")) {
            return chain.filter(exchange)
        }

        val authHeader = exchange.request.headers.getFirst("Authorization")

        return when {
            authHeader == null || !authHeader.startsWith("Bearer ") -> {
                logger.debug("No Authorization header or not Bearer token")
                chain.filter(exchange)
            }
            else -> {
                val token = authHeader.substring(7)

                try {
                    if (jwtUtil.validateToken(token)) {
                        val username = jwtUtil.extractUsername(token)

                        userDetailsService.findByUsername(username)
                            .flatMap { userDetails ->
                                val auth = UsernamePasswordAuthenticationToken(
                                    userDetails, null, userDetails.authorities
                                )
                                logger.debug("Authenticated user '$username' from JWT")

                                chain.filter(exchange)
                                    .contextWrite(ReactiveSecurityContextHolder.withAuthentication(auth))
                            }
                            .switchIfEmpty(chain.filter(exchange))
                    } else {
                        logger.debug("JWT token invalid or expired")
                        chain.filter(exchange)
                    }
                } catch (ex: Exception) {
                    logger.error("Error processing JWT token: ${ex.message}", ex)
                    chain.filter(exchange)
                }
            }
        }
    }
}
