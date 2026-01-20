package fr.uga.miage.m1.exeptions.rest

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus


sealed class ApplicationException(message: String) : RuntimeException(message)

@ResponseStatus(HttpStatus.CONFLICT)
class EmailAlreadyUsedException(email: String) :
    ApplicationException("Email déjà utilisé: $email")

@ResponseStatus(HttpStatus.UNAUTHORIZED)
class InvalidCredentialsException :
    ApplicationException("Identifiants invalides")

@ResponseStatus(HttpStatus.UNAUTHORIZED)
class InvalidTokenException :
    ApplicationException("Token JWT invalide ou expiré")

@ResponseStatus(HttpStatus.NOT_FOUND)
class ReferenceNotFoundException(cip: Long) :
    ApplicationException("Référence avec CIP $cip introuvable")

@ResponseStatus(HttpStatus.NOT_FOUND)
class EmployeNotFoundException(email: String) :
    ApplicationException("Employé introuvable avec email: $email")

@ResponseStatus(HttpStatus.NOT_FOUND)
class CommandeNotFoundException(id: Long) :
    ApplicationException("Commande avec ID $id introuvable")

@ResponseStatus(HttpStatus.NOT_FOUND)
class EtablissementNotFoundException(siret: Long) :
    ApplicationException("Établissement avec SIRET $siret introuvable")

@ResponseStatus(HttpStatus.FORBIDDEN)
class AccessDeniedException(message: String = "Accès refusé à cette ressource") :
    ApplicationException(message)

@ResponseStatus(HttpStatus.BAD_REQUEST)
class InvalidOperationException(message: String) :
    ApplicationException(message)
