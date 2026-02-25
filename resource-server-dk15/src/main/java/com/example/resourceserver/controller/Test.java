package com.example.resourceserver.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.resource.OAuth2AccessDeniedException;
import org.springframework.security.oauth2.provider.OAuth2Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class Test {

    @GetMapping("/test")
    public ResponseEntity<?> test(Principal principal){


        if (principal == null) throw new OAuth2AccessDeniedException();
        OAuth2Authentication oAuth2Authentication = (OAuth2Authentication) principal;
        Authentication authentication = oAuth2Authentication
                .getUserAuthentication();
        Map<String, Object> details = new LinkedHashMap<>();
        if (authentication.getDetails() != null)
            details.putAll((Map<String, Object>) authentication.getDetails());

        details.forEach((k, v)-> System.out.println(v));
        System.out.println("password "+details.getOrDefault("password", ""));
//claims
//        OAuth2AuthenticationDetails details2 = (OAuth2AuthenticationDetails) oAuth2Authentication.getDetails();
//
//        // Esto te da todos los claims como Map
//        Map<String, Object> claims = (Map<String, Object>) details2.getDecodedDetails();
//
//        claims.forEach((k, v) -> System.out.println(k + " = " + v));
//        System.out.println("password: " + claims.get("password"));


        return ResponseEntity.ok("ok");
    }

}
