package com.hotel.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;

@Configuration
//@EnableWebSecurity
public class SecurityConfigg {

//     @Bean
//     public JwtAuthenticationConverter jwtAuthenticationConverter() {
//         JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
//
//         converter.setPrincipalClaimName("user_name");
//
//         return converter;
//     }


    @Bean
    public SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())) // <-- aquí lo inyectas
                );
        return http.build();
    }

    @Bean
    public Converter<Jwt, AbstractAuthenticationToken> jwtAuthenticationConverter() {

        JwtAuthenticationConverter base = new JwtAuthenticationConverter();
        base.setPrincipalClaimName("user_name");

        return jwt -> {
            AbstractAuthenticationToken baseToken = base.convert(jwt);

            try {
                RestTemplate rest = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                headers.setBearerAuth(jwt.getTokenValue());
                HttpEntity<?> entity = new HttpEntity<>(headers);

                ResponseEntity<HashMap> response = rest.exchange(
                        "http://localhost:9000/user/me",
                        HttpMethod.GET,
                        entity,
                        HashMap.class
                );

                return new JwtAuthenticationToken(jwt, baseToken.getAuthorities(), baseToken.getName()) {
                    @Override
                    public Object getDetails() {
                        return response.getBody();
                    }
                };
            } catch (Exception e) {
                return baseToken;
            }
        };
    }



}
