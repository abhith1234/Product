package com.ecommerce.product.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfiguration {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
                .cors(
                        cors -> cors.configurationSource(request -> {
                            var corsConfig = new org.springframework.web.cors.CorsConfiguration();
                            corsConfig.setAllowedOrigins(java.util.List.of("http://localhost:4101", "http://localhost:4200"));
                            corsConfig.setAllowedMethods(java.util.List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
                            corsConfig.setAllowedHeaders(java.util.List.of("Authorization", "Content-Type"));
                            return corsConfig;
                        })
                )
                .csrf(csrf -> csrf.disable()) //In case you deploy service on cloud, you might not need this line
                .authorizeHttpRequests(authorize -> authorize.anyRequest().permitAll())
        ;
        return httpSecurity.build();
    }
    
}
