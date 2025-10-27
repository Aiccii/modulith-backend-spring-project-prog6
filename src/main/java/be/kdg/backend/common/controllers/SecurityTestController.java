package be.kdg.backend.common.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.*;

import java.util.Map;



@RestController
@RequestMapping("/api/test")
public class SecurityTestController {

    @GetMapping("/unsecured")
    public ResponseEntity<Map<String, String>> unsecured() {
        return ResponseEntity.ok(Map.of(
                "message", "This endpoint is accessible without authentication",
                "status", "success"
        ));
    }

    @GetMapping("/secured")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Map<String, Object>> secured(@AuthenticationPrincipal Jwt token) {
        return ResponseEntity.ok(Map.of(
                "message", "This endpoint requires authentication",
                "userId", token.getClaimAsString("sub"),
                "username", token.getClaimAsString("preferred_username"),
                "status", "success"
        ));
    }

    @GetMapping("/owner")
    @PreAuthorize("hasAuthority('owner')")
    public ResponseEntity<Map<String, Object>> ownerOnly(@AuthenticationPrincipal Jwt token) {
        return ResponseEntity.ok(Map.of(
                "message", "This endpoint is only accessible to owners",
                "ownerId", token.getClaimAsString("sub"),
                "username", token.getClaimAsString("preferred_username"),
                "role", "OWNER",
                "status", "success"
        ));
    }

    @GetMapping("/customer")
    @PreAuthorize("hasAuthority('customer')")
    public ResponseEntity<Map<String, Object>> customerOnly(@AuthenticationPrincipal Jwt token) {
        return ResponseEntity.ok(Map.of(
                "message", "This endpoint is only accessible to customers",
                "customerId", token.getClaimAsString("sub"),
                "username", token.getClaimAsString("preferred_username"),
                "role", "CUSTOMER",
                "status", "success"
        ));
    }

    @GetMapping("/admin")
    @PreAuthorize("hasAuthority('admin')")
    public ResponseEntity<Map<String, Object>> adminOnly(@AuthenticationPrincipal Jwt token) {
        return ResponseEntity.ok(Map.of(
                "message", "This endpoint is only accessible to admins",
                "userId", token.getClaimAsString("sub"),
                "username", token.getClaimAsString("preferred_username"),
                "role", "ADMIN",
                "status", "success"
        ));
    }
}

