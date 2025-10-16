package com.example.excel_mongodb_project.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;

    public SecurityConfig(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(authorize -> authorize
                // Allow login endpoint without authentication [cite: 7]
                .requestMatchers(HttpMethod.POST, "/api/auth/login").permitAll() 
                // All other requests require authentication [cite: 26]
                .anyRequest().authenticated() 
            )
            .sessionManagement(session -> session
                // Stateless session management (typical for JWT)
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS) 
            )
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
            // Configure 401 response for unauthenticated access [cite: 26]
            .exceptionHandling(exceptions -> exceptions
                .authenticationEntryPoint((request, response, authException) -> {
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.getWriter().write("Unauthorized: Full authentication is required to access this resource [cite: 26]");
                })
            );

        return http.build();
    }

    // Since the task uses hardcoded credentials, we don't need a formal UserDetailsService or PasswordEncoder for Auth.
    // However, for the security filter chain to work, we configure a basic one.
    // For this task, we skip the standard InMemoryUserDetailsManager bean since AuthService handles the login check.
}