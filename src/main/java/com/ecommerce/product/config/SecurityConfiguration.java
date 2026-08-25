package com.ecommerce.product.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfiguration {

   private final JwtAuthenticationFilter jwtAuthenticationFilter;

   public SecurityConfiguration(JwtAuthenticationFilter jwtAuthenticationFilter) {
       this.jwtAuthenticationFilter = jwtAuthenticationFilter;
   }

   @Bean
   public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
       httpSecurity
               .cors(cors -> cors.configurationSource(request -> {
                   var corsConfig = new org.springframework.web.cors.CorsConfiguration();
                   corsConfig.setAllowedOrigins(java.util.List.of("http://localhost:4101", "http://localhost:4200"));
                   corsConfig.setAllowedMethods(java.util.List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
                   corsConfig.setAllowedHeaders(java.util.List.of("Authorization", "Content-Type"));
                   corsConfig.setAllowCredentials(true);
                   return corsConfig;
               }))
               .csrf(csrf -> csrf.disable())
               .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
               .authorizeHttpRequests(authorize -> authorize
                       .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                       .requestMatchers("/search/**").permitAll()
                       .requestMatchers(HttpMethod.GET, "/products/**", "/category", "/brand").permitAll()
                       .anyRequest().permitAll())
               .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

       return httpSecurity.build();
   }
}
