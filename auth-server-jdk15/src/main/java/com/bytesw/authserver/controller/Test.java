package com.bytesw.authserver.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.provider.OAuth2Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.HashMap;
import java.util.Map;

@RestController
public class Test {


    @GetMapping("/user")
    public Principal user(Principal principal) {

        return principal;
    }

    @GetMapping("/user/me")
    public ResponseEntity<Map<String, String>> user(OAuth2Authentication authentication) {

        Map<String, String> response = new HashMap<>();

        // Datos de prueba
        response.put("mensaje", "hola");
        response.put("status", "success");
        response.put("custom", "valor de prueba");

        // Datos reales del authentication
        response.put("username", authentication.getName());
        response.put("principal", authentication.getPrincipal().toString());
        response.put("details", authentication.getDetails() != null
                ? authentication.getDetails().toString()
                : "sin detalles");

        return ResponseEntity.ok(response);
    }

}
