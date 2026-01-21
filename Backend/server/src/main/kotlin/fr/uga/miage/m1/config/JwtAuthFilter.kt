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

        if (path.startsWith("/api/auth/register")
            || path.startsWith("/api/auth/login")
            || path.startsWith("/api/auth/logout")
        ) {
            return chain.filter(exchange)
        }

        val cookieToken = exchange.request.cookies.getFirst("AUTH_TOKEN")?.value

        val bearerToken = exchange.request.headers.getFirst("Authorization")
            ?.takeIf { it.startsWith("Bearer ") }
            ?.substring(7)

        val token = cookieToken ?: bearerToken

        if (token.isNullOrBlank()) {
            exchange.response.statusCode = HttpStatus.UNAUTHORIZED
            return exchange.response.setComplete()
        }

        return try {
            if (!jwtUtil.validateToken(token)) {
                exchange.response.statusCode = HttpStatus.UNAUTHORIZED
                exchange.response.setComplete()
            } else {
                val username = jwtUtil.extractUsername(token)

                userDetailsService.findByUsername(username)
                    .flatMap { userDetails ->
                        val auth = UsernamePasswordAuthenticationToken(
                            userDetails,
                            null,
                            userDetails.authorities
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
            }
        } catch (ex: Exception) {
            logger.error("JWT invalid/expired", ex)
            exchange.response.statusCode = HttpStatus.UNAUTHORIZED
            exchange.response.setComplete()
        }
    }
}