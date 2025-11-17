package org.axlab.inventory.controllers;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.axlab.inventory.dtos.requests.BasicAuthRequest;
import org.axlab.inventory.dtos.responses.BasicAuthResponse;
import org.axlab.inventory.services.AuthenticationSerivce;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@AllArgsConstructor
public class AuthenticationController {

    private AuthenticationSerivce authenticationSerivce;

    @PostMapping("/basic")
    ResponseEntity authenticate(@Valid @RequestBody BasicAuthRequest request) {

        final BasicAuthResponse basicSingInResponse = authenticationSerivce.basicAuth(request);
        return ResponseEntity.ok(basicSingInResponse);
    }
}
