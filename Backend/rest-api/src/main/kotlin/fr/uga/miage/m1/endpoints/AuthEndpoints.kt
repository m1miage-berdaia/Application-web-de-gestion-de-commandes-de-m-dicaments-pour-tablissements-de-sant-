package fr.uga.miage.m1.endpoints

import fr.uga.miage.m1.request.LoginRequest
import fr.uga.miage.m1.request.RegisterRequest
import fr.uga.miage.m1.responses.AuthResponse
import fr.uga.miage.m1.responses.MessageResponse
import fr.uga.miage.m1.responses.RegisterResponse
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import reactor.core.publisher.Mono

@Tag(
    name = "Authentification",
    description = "Endpoints pour l'inscription, la connexion et la déconnexion des employés."
)
@RestController
@RequestMapping("/api/auth")
interface AuthEndpoints {

    @Operation(
        summary = "Enregistrer un employé",
        description = "Enregistre un nouvel employé (register)."
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "201", description = "Employé créé avec succès."),
            ApiResponse(responseCode = "409", description = "Email déjà utilisé.")
        ]
    )
    @PostMapping("/register")
    fun register(@Valid @RequestBody req: RegisterRequest): Mono<ResponseEntity<RegisterResponse>>

    @Operation(
        summary = "Connexion (login)",
        description = "Connexion d'un employé et récupération d'un token JWT."
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Connexion réussie, token retourné."),
            ApiResponse(responseCode = "401", description = "Identifiants invalides.")
        ]
    )
    @PostMapping("/login")
    fun login(@Valid @RequestBody req: LoginRequest): Mono<ResponseEntity<AuthResponse>>

    @Operation(summary = "Déconnexion (logout)")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Déconnexion réussie.")
        ]
    )
    @PostMapping("/logout")
    fun logout(): Mono<ResponseEntity<AuthResponse>>
}
