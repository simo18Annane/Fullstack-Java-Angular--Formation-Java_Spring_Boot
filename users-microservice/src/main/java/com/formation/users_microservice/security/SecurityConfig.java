package com.formation.users_microservice.security;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import jakarta.servlet.http.HttpServletRequest;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    AuthenticationManager authMgr;

    @Bean
    public SecurityFilterChain filterChain (HttpSecurity http) throws Exception {
        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) //pour dire à spring security que je vais pas utiliser les sessions
        .csrf(csrf -> csrf.disable()) 
        .cors(cors -> cors.configurationSource(new CorsConfigurationSource() {
            @Override
            public CorsConfiguration getCorsConfiguration(HttpServletRequest request) {
                CorsConfiguration cors = new CorsConfiguration();
                cors.setAllowedOrigins(Collections.singletonList("http://localhost:4200")); //pour autoriser plusieurs url à la fois : (Arrays.asList("http://localhost:4200","....", "...."))
                cors.setAllowedMethods(Collections.singletonList("*")); //attention à la production (à verifier dans chatgpt)
                cors.setAllowedHeaders(Collections.singletonList("*"));
                cors.setExposedHeaders(Collections.singletonList("Authorization"));
                return cors;
            }
        }))

        .authorizeHttpRequests(requests -> requests
        .requestMatchers("/login", "/register/**", "/verifyEmail/**").permitAll()
        .requestMatchers("/all").hasAuthority("ADMIN") //j'ai protégé l'API "/all"
        .anyRequest().authenticated())
        .addFilterBefore(new JWTAuthenticationFilter(authMgr), UsernamePasswordAuthenticationFilter.class) //pour générer le token
        .addFilterBefore(new JWTAuthorizationFilter(), UsernamePasswordAuthenticationFilter.class); //pour récupérer le token, le décoder, et lire de ce token le user et ces roles
        return http.build();
    }

}
