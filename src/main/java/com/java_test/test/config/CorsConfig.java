package com.java_test.test.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class CorsConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration cfg = new CorsConfiguration();

        // FE origin(s) allowed to call the API
        cfg.setAllowedOrigins(List.of(
                "http://localhost:3000"  // Next.js/Vite dev server
                // add more origins here as needed
        ));

        // HTTP methods allowed
        cfg.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));

        // Allowed request headers
        cfg.setAllowedHeaders(List.of("*"));

        // If you need cookies/Authorization header from FE, keep this true
        cfg.setAllowCredentials(true);

        // (Optional) expose any custom response headers to the FE
        // cfg.setExposedHeaders(List.of("X-Total-Count"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", cfg);
        return source;
    }
}
