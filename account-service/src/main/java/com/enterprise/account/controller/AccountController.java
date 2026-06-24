package com.enterprise.account.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @GetMapping
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    public ResponseEntity<Map<String, Object>> getAccounts(Authentication auth) {
        Jwt jwt = (Jwt) auth.getPrincipal();
        return ResponseEntity.ok(Map.of(
                "user", jwt.getClaimAsString("preferred_username"),
                "accounts", new String[]{"SAV-001: $5,000", "CHK-002: $2,000"}
        ));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('CUSTOMER') or hasRole('ADMIN')")
    public ResponseEntity<String> getAccount(@PathVariable Long id) {
        return ResponseEntity.ok("Account " + id + " details");
    }
}