package fr.uga.miage.m1.config

import fr.uga.miage.m1.domain.ports.out.EmployeRepositoryPort
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter

@Configuration
@EnableMethodSecurity
class SecurityConfig {

    @Bean
    fun passwordEncoder(): PasswordEncoder = BCryptPasswordEncoder()

    @Bean
    fun filterChain(http: HttpSecurity, jwtAuthFilter: JwtAuthFilter): SecurityFilterChain {
        http
            .csrf { it.disable() }
            .cors { } // enable CORS support if you add a CorsConfigurationSource bean elsewhere
            .authorizeHttpRequests { auth ->
                // public auth endpoints
                auth.requestMatchers("/api/auth/register", "/api/auth/login").permitAll()
                // swagger / docs (optional)
                auth.requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
                // everything else needs authentication
                auth.anyRequest().authenticated()
            }
            .sessionManagement { sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS) }

        // register your JWT filter before UsernamePasswordAuthenticationFilter
        http.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter::class.java)

        return http.build()
    }
    @Bean
    fun userDetailsService(employeRepository: EmployeRepositoryPort): UserDetailsService {
        return UserDetailsService { email ->
            val employe = employeRepository.findByEmail(email)
                ?: throw UsernameNotFoundException("User not found: $email")

            org.springframework.security.core.userdetails.User
                .withUsername(employe.email)
                .password(employe.encryptedPassword)
                .authorities("ROLE_USER")
                .build()
        }
    }

}
