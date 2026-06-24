package com.enterprise.transaction.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @GetMapping
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    public ResponseEntity<Map<String, Object>> getTransactions(Authentication auth) {
        Jwt jwt = (Jwt) auth.getPrincipal();
        return ResponseEntity.ok(Map.of(
                "user", jwt.getClaimAsString("preferred_username"),
                "transactions", new String[]{
                        "TXN-001: Deposit $500",
                        "TXN-002: Transfer $200"
                }
        ));
    }
}