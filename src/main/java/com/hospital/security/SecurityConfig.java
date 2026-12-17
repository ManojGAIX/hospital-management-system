package com.hospital.security;

import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.cors.CorsConfigurationSource;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.http.HttpMethod;

import java.util.List;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration =
                new CorsConfiguration();

        configuration.setAllowedOriginPatterns(
                List.of("*"));

        configuration.setAllowedMethods(
                List.of("*"));

        configuration.setAllowedHeaders(
                List.of("*"));

        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration(
                "/**",
                configuration);

        return source;
    }

    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http,
            JwtFilter jwtFilter) throws Exception {

        http
            .cors(cors -> {})
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth

            	    .requestMatchers(PathRequest.toStaticResources().atCommonLocations()).permitAll()

            	    .requestMatchers(HttpMethod.GET, "/api/pharmacy/barcode/lookup/**")
            	            .hasAnyRole("ADMIN", "STAFF")
            	    .requestMatchers(HttpMethod.POST, "/api/pharmacy/barcode/lookup")
            	            .hasAnyRole("ADMIN", "STAFF")
            	    .requestMatchers("/api/pharmacy/barcode/**")
            	            .hasRole("ADMIN")
            	    .requestMatchers(
            	            "/api/pharmacy-purchase",
            	            "/api/pharmacy-purchase/**")
            	            .hasAnyRole("ADMIN", "STAFF")

            	    .requestMatchers(
            	            "/",
            	            "/index.html",
            	            "/assets/**",
            	            "/api/**",
            	            "/ws/**",
            	            "/auth/**",
            	            "/uploads/**",
            	            "/swagger-ui/**",
            	            "/swagger-ui.html",
            	            "/v3/api-docs/**",
            	            "/logo.png",
            	            "/background.png",
            	            "/favicon.svg",
            	            "/icons.svg",
            	            "/*.png",
            	            "/*.jpg",
            	            "/*.jpeg",
            	            "/*.svg",
            	            "/*.ico"
            	    ).permitAll()

            	    .anyRequest().authenticated()
            	)	

            .addFilterBefore(
                    jwtFilter,
                    UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}