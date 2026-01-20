package fr.uga.miage.m1.exeptions.handler

import fr.uga.miage.m1.exeptions.rest.*
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.time.LocalDateTime

@RestControllerAdvice
class GlobalExceptionHandler {

    private val logger = LoggerFactory.getLogger(javaClass)

    @ExceptionHandler(EmailAlreadyUsedException::class)
    fun handleEmailAlreadyUsed(ex: EmailAlreadyUsedException): ResponseEntity<ErrorResponse> {
        logger.warn("Email already in use: ${ex.message}")
        return ResponseEntity
            .status(HttpStatus.CONFLICT)
            .body(ErrorResponse(
                timestamp = LocalDateTime.now(),
                status = HttpStatus.CONFLICT.value(),
                error = "EMAIL_ALREADY_USED",
                message = ex.message ?: "Cet email est déjà enregistré",
                path = ""
            ))
    }

    @ExceptionHandler(InvalidCredentialsException::class)
    fun handleInvalidCredentials(ex: InvalidCredentialsException): ResponseEntity<ErrorResponse> {
        logger.warn("Invalid credentials attempt")
        return ResponseEntity
            .status(HttpStatus.UNAUTHORIZED)
            .body(ErrorResponse(
                timestamp = LocalDateTime.now(),
                status = HttpStatus.UNAUTHORIZED.value(),
                error = "INVALID_CREDENTIALS",
                message = "Email ou mot de passe incorrect",
                path = ""
            ))
    }

    @ExceptionHandler(ReferenceNotFoundException::class)
    fun handleReferenceNotFound(ex: ReferenceNotFoundException): ResponseEntity<ErrorResponse> {
        logger.debug("Reference not found: ${ex.message}")
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(ErrorResponse(
                timestamp = LocalDateTime.now(),
                status = HttpStatus.NOT_FOUND.value(),
                error = "REFERENCE_NOT_FOUND",
                message = ex.message ?: "Référence introuvable",
                path = ""
            ))
    }

    @ExceptionHandler(EmployeNotFoundException::class)
    fun handleEmployeNotFound(ex: EmployeNotFoundException): ResponseEntity<ErrorResponse> {
        logger.debug("Employe not found: ${ex.message}")
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(ErrorResponse(
                timestamp = LocalDateTime.now(),
                status = HttpStatus.NOT_FOUND.value(),
                error = "EMPLOYE_NOT_FOUND",
                message = ex.message ?: "Employé introuvable",
                path = ""
            ))
    }

    @ExceptionHandler(CommandeNotFoundException::class)
    fun handleCommandeNotFound(ex: CommandeNotFoundException): ResponseEntity<ErrorResponse> {
        logger.debug("Commande not found: ${ex.message}")
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(ErrorResponse(
                timestamp = LocalDateTime.now(),
                status = HttpStatus.NOT_FOUND.value(),
                error = "COMMANDE_NOT_FOUND",
                message = ex.message ?: "Commande introuvable",
                path = ""
            ))
    }

    @ExceptionHandler(EtablissementNotFoundException::class)
    fun handleEtablissementNotFound(ex: EtablissementNotFoundException): ResponseEntity<ErrorResponse> {
        logger.debug("Etablissement not found: ${ex.message}")
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(ErrorResponse(
                timestamp = LocalDateTime.now(),
                status = HttpStatus.NOT_FOUND.value(),
                error = "ETABLISSEMENT_NOT_FOUND",
                message = ex.message ?: "Établissement introuvable",
                path = ""
            ))
    }

    @ExceptionHandler(AccessDeniedException::class)
    fun handleAccessDenied(ex: AccessDeniedException): ResponseEntity<ErrorResponse> {
        logger.warn("Access denied: ${ex.message}")
        return ResponseEntity
            .status(HttpStatus.FORBIDDEN)
            .body(ErrorResponse(
                timestamp = LocalDateTime.now(),
                status = HttpStatus.FORBIDDEN.value(),
                error = "ACCESS_DENIED",
                message = ex.message ?: "Accès refusé",
                path = ""
            ))
    }

    @ExceptionHandler(IllegalArgumentException::class)
    fun handleIllegalArgument(ex: IllegalArgumentException): ResponseEntity<ErrorResponse> {
        logger.warn("Illegal argument: ${ex.message}")
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(ErrorResponse(
                timestamp = LocalDateTime.now(),
                status = HttpStatus.BAD_REQUEST.value(),
                error = "INVALID_ARGUMENT",
                message = ex.message ?: "Argument invalide",
                path = ""
            ))
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationErrors(ex: MethodArgumentNotValidException): ResponseEntity<ValidationErrorResponse> {
        val errors = ex.bindingResult.fieldErrors.associate {
            it.field to (it.defaultMessage ?: "Valeur invalide")
        }
        logger.warn("Validation errors: $errors")
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(ValidationErrorResponse(
                timestamp = LocalDateTime.now(),
                status = HttpStatus.BAD_REQUEST.value(),
                error = "VALIDATION_ERROR",
                message = "Erreurs de validation",
                errors = errors,
                path = ""
            ))
    }

    @ExceptionHandler(Exception::class)
    fun handleGeneral(ex: Exception): ResponseEntity<ErrorResponse> {
        logger.error("Unexpected error", ex)
        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(ErrorResponse(
                timestamp = LocalDateTime.now(),
                status = HttpStatus.INTERNAL_SERVER_ERROR.value(),
                error = "INTERNAL_ERROR",
                message = "Une erreur inattendue s'est produite",
                path = ""
            ))
    }
}

data class ErrorResponse(
    val timestamp: LocalDateTime,
    val status: Int,
    val error: String,
    val message: String,
    val path: String
)

data class ValidationErrorResponse(
    val timestamp: LocalDateTime,
    val status: Int,
    val error: String,
    val message: String,
    val errors: Map<String, String>,
    val path: String
)
