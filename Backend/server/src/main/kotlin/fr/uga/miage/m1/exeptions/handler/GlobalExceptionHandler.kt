package fr.uga.miage.m1.exeptions.handler

import fr.uga.miage.m1.exeptions.rest.EmailAlreadyUsedException
import fr.uga.miage.m1.exeptions.rest.InvalidCredentialsException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.time.LocalDateTime

@RestControllerAdvice
class GlobalExceptionHandler {


    @ExceptionHandler(EmailAlreadyUsedException::class)
    fun handleEmailAlreadyUsed(ex: EmailAlreadyUsedException): ResponseEntity<ErrorResponse> {
        val body = ErrorResponse(
            timestamp = LocalDateTime.now(),
            status = HttpStatus.CONFLICT.value(),
            error = "Email déjà utilisé",
            message = ex.message ?: "Cet email est déjà enregistré",
            path = ""
        )
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body)
    }

    @ExceptionHandler(InvalidCredentialsException::class)
    fun handleInvalidCredentials(ex: InvalidCredentialsException): ResponseEntity<ErrorResponse> {
        val body = ErrorResponse(
            timestamp = LocalDateTime.now(),
            status = HttpStatus.UNAUTHORIZED.value(),
            error = "Identifiants invalides",
            message = ex.message ?: "Email ou mot de passe incorrect",
            path = ""
        )
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(body)
    }
}
data class ErrorResponse(
    val timestamp: LocalDateTime,
    val status: Int,
    val error: String,
    val message: String,
    val path: String
)