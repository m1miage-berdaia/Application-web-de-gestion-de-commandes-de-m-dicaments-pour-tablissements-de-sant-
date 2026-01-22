package fr.uga.miage.m1.endpoints

import fr.uga.miage.m1.request.UpdateEmployeRequest
import fr.uga.miage.m1.responses.EmployeInfoResponse
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.RequestBody
import jakarta.validation.Valid

@Tag(
    name = "Employés",
    description = "Endpoints pour la gestion des informations de l'employé connecté."
)
@RestController
@RequestMapping("/api/employes")
interface EmployeEndpoints {

    @Operation(
        summary = "Récupérer mes informations",
        description = "Récupère les informations complètes de l'employé connecté (avec établissement).",
        security = [SecurityRequirement(name = "bearerAuth")]
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Informations récupérées avec succès."),
            ApiResponse(responseCode = "401", description = "Non authentifié.")
        ]
    )
    @GetMapping("/me")
    fun getMyInfo(
        @AuthenticationPrincipal userDetails: UserDetails
    ): Mono<ResponseEntity<EmployeInfoResponse>>

    @PatchMapping("/me")
    fun updateMyInfo(
        @AuthenticationPrincipal userDetails: UserDetails,
        @Valid @RequestBody request: UpdateEmployeRequest
    ): Mono<ResponseEntity<EmployeInfoResponse>>

}
