package fr.uga.miage.m1.config

import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.stereotype.Component
import java.util.*

@Component
class JwtUtil {
    private val secret = System.getenv("JWT_SECRET")?.toByteArray() ?: "changeThisSecretToSomethingVeryLongAndSafe".toByteArray()
    private val key = Keys.hmacShaKeyFor(secret)
    private val validityMs = 30 * 24 * 60 * 60 * 1000L // 30 jours

    fun generateToken(username: String): String {
        val now = Date()
        val exp = Date(now.time + validityMs)
        return Jwts.builder()
            .setSubject(username)
            .setIssuedAt(now)
            .setExpiration(exp)
            .signWith(key)
            .compact()
    }

    fun extractUsername(token: String): String =
        Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).body.subject

    fun validateToken(token: String): Boolean {
        return try {
            val claims = Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token)
            !claims.body.expiration.before(Date())
        } catch (e: Exception) {
            false
        }
    }
}
