package fr.uga.miage.m1.exeptions.rest

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(HttpStatus.CONFLICT)
class EmailAlreadyUsedException(message: String) : RuntimeException(message)

@ResponseStatus(HttpStatus.UNAUTHORIZED)
class InvalidCredentialsException(message: String) : RuntimeException(message)

@ResponseStatus(HttpStatus.CONFLICT)
class ReferenceNotFoundException(message: String) : RuntimeException(message)
