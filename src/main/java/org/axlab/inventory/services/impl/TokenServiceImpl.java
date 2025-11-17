package org.axlab.inventory.services.impl;

import org.axlab.inventory.services.TokenService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class TokenServiceImpl implements TokenService {

    @Value("${si.security.token.expirationSecTime:3600}")
    private long expirationTime;
    @Value("${si.security.token.authoritiesClaims:authorities}")
    private String authoritiesClaims;
    @Value("${si.security.token.createdAtClaims:createdAt}")
    private String createdAtClaim;

    private JwtEncoder jwtEncoder;

    public TokenServiceImpl(JwtEncoder jwtEncoder) {
        this.jwtEncoder = jwtEncoder;
    }

    @Override
    public String generateToken(String subject, List<String> authorities) {
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject(subject)
                .claim(authoritiesClaims, authorities)
                .claim(createdAtClaim, LocalDateTime.now().toString())
                .issuedAt(Instant.now())
                .expiresAt(Instant.now().plus(expirationTime, ChronoUnit.SECONDS))
                .build();
        String token = jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
        return token;
    }
}
