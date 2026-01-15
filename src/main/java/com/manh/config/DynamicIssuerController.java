package com.manh.config;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.manh.controller.IssuerRegistrationRequest;
@RestController
@RequestMapping("/api/issuers")
public class DynamicIssuerController {

    private final DynamicIssuerRegistrationService registrationService;

    public DynamicIssuerController(DynamicIssuerRegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerNewIssuer(@RequestBody IssuerRegistrationRequest request) {
        try {
            registrationService.registerNewRealm(
                    request.getRealmName(),
                    request.getRealmBaseUrl(),
                    request.getClientId(),
                    request.getClientSecret()
            );
            return ResponseEntity.ok("✅ Issuer '" + request.getRealmName() + "' registered successfully.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("❌ Failed to register issuer: " + e.getMessage());
        }
    }
}
