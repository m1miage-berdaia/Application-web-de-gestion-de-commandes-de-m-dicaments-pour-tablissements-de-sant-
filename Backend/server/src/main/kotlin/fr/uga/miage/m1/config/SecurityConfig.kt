package fr.uga.miage.m1.config

import fr.uga.miage.m1.domain.ports.out.EmployeRepositoryPort
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.method.configuration.EnableReactiveMethodSecurity
import org.springframework.security.config.web.server.SecurityWebFiltersOrder
import org.springframework.security.config.web.server.ServerHttpSecurity
import org.springframework.security.core.userdetails.ReactiveUserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.web.server.SecurityWebFilterChain
import reactor.core.publisher.Mono

@Configuration
@EnableReactiveMethodSecurity
class SecurityConfig {

    @Bean
    fun passwordEncoder(): PasswordEncoder = BCryptPasswordEncoder()

    @Bean
    fun securityWebFilterChain(
        jwtAuthFilter: JwtAuthFilter
    ): SecurityWebFilterChain {
        val http = ServerHttpSecurity.http()  // Create ServerHttpSecurity manually

        return http
            .csrf { csrf -> csrf.disable() }
            .cors { cors -> }
            .authorizeExchange { exchanges ->
                exchanges
                    .pathMatchers("/api/auth/register", "/api/auth/login").permitAll()
                    .pathMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
                    .anyExchange().authenticated()
            }
            .addFilterAt(jwtAuthFilter, SecurityWebFiltersOrder.AUTHENTICATION)
            .build()
    }

    @Bean
    fun reactiveUserDetailsService(employeRepository: EmployeRepositoryPort): ReactiveUserDetailsService {
        return ReactiveUserDetailsService { email: String ->
            employeRepository.findByEmail(email)
                .switchIfEmpty(Mono.error(UsernameNotFoundException("User not found: $email")))
                .map { employe ->
                    org.springframework.security.core.userdetails.User
                        .withUsername(employe.email)
                        .password(employe.encryptedPassword)
                        .authorities("ROLE_USER")
                        .build()
                }
        }
    }
}
