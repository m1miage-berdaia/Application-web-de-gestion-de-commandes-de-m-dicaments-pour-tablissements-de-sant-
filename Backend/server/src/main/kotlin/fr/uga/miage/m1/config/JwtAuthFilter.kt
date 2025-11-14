package fr.uga.miage.m1.config

import org.slf4j.LoggerFactory
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse

@Component
class JwtAuthFilter(
    private val jwtUtil: JwtUtil,
    private val userDetailsService: UserDetailsService
) : OncePerRequestFilter() {

    private val logger = LoggerFactory.getLogger(JwtAuthFilter::class.java)


    override fun shouldNotFilter(request: HttpServletRequest): Boolean {
        val path = request.servletPath ?: ""
        return path.startsWith("/api/auth/register") || path.startsWith("/api/auth/login")
    }

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        try {
            val header = request.getHeader("Authorization")
            if (header != null && header.startsWith("Bearer ")) {
                val token = header.substring(7)
                if (jwtUtil.validateToken(token)) {
                    val username = jwtUtil.extractUsername(token)
                    val userDetails = userDetailsService.loadUserByUsername(username)
                    val auth = UsernamePasswordAuthenticationToken(userDetails, null, userDetails.authorities)
                    SecurityContextHolder.getContext().authentication = auth
                    logger.debug("Authenticated user '{}' from JWT", username)
                } else {
                    logger.debug("JWT token invalid or expired for header starting with 'Bearer '")
                }
            } else {
                logger.debug("No Authorization header present or not a Bearer token")
            }
        } catch (ex: Exception) {
            logger.error("Error in JwtAuthFilter while processing token: ${ex.message}", ex)
        } finally {
            filterChain.doFilter(request, response)
        }
    }
}
