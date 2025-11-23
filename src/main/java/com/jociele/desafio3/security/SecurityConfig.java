package com.jociele.desafio3.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {
    
    @Autowired
    private UserDetailsService userDetailsService;
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }
    
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                // Endpoints públicos
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/api/health").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/destinos/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/pacotes/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/hoteis/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/atividades/**").permitAll()
                
                // Endpoints que requerem autenticação
                .requestMatchers(HttpMethod.POST, "/api/destinos/**").hasAnyRole("ADMIN", "FUNCIONARIO")
                .requestMatchers(HttpMethod.PUT, "/api/destinos/**").hasAnyRole("ADMIN", "FUNCIONARIO")
                .requestMatchers(HttpMethod.DELETE, "/api/destinos/**").hasRole("ADMIN")
                
                .requestMatchers(HttpMethod.POST, "/api/pacotes/**").hasAnyRole("ADMIN", "FUNCIONARIO")
                .requestMatchers(HttpMethod.PUT, "/api/pacotes/**").hasAnyRole("ADMIN", "FUNCIONARIO")
                .requestMatchers(HttpMethod.DELETE, "/api/pacotes/**").hasRole("ADMIN")
                
                .requestMatchers(HttpMethod.POST, "/api/hoteis/**").hasAnyRole("ADMIN", "FUNCIONARIO")
                .requestMatchers(HttpMethod.PUT, "/api/hoteis/**").hasAnyRole("ADMIN", "FUNCIONARIO")
                .requestMatchers(HttpMethod.DELETE, "/api/hoteis/**").hasRole("ADMIN")
                
                .requestMatchers(HttpMethod.POST, "/api/atividades/**").hasAnyRole("ADMIN", "FUNCIONARIO")
                .requestMatchers(HttpMethod.PUT, "/api/atividades/**").hasAnyRole("ADMIN", "FUNCIONARIO")
                .requestMatchers(HttpMethod.DELETE, "/api/atividades/**").hasRole("ADMIN")
                
                // Endpoints de usuários - apenas ADMIN
                .requestMatchers("/api/usuarios/**").hasRole("ADMIN")
                
                // Todos os outros endpoints requerem autenticação
                .anyRequest().authenticated()
            )
            .authenticationProvider(authenticationProvider())
            .httpBasic(httpBasic -> {});
        
        return http.build();
    }
    
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(Arrays.asList("*"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("*"));
        configuration.setAllowCredentials(false);
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}

