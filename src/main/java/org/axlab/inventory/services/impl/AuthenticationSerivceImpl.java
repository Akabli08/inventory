package org.axlab.inventory.services.impl;

import lombok.extern.slf4j.Slf4j;
import org.axlab.inventory.constans.ExceptionConstans;
import org.axlab.inventory.dtos.BasicUserDto;
import org.axlab.inventory.dtos.requests.BasicAuthRequest;
import org.axlab.inventory.dtos.responses.BasicAuthResponse;
import org.axlab.inventory.exceptions.CustomerException;
import org.axlab.inventory.services.AuthenticationSerivce;
import org.axlab.inventory.services.BasicUserService;
import org.axlab.inventory.services.TokenService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
@Slf4j
public class AuthenticationSerivceImpl implements AuthenticationSerivce {

    @Value("${si.security.basicAuth.enabled:false}")
    private boolean basicAuthEnabled;
    @Value("${si.security.basicAuth.username}")
    private String basicAuthUsername;
    @Value("${si.security.basicAuth.password}")
    private String basicAuthPassword;
    @Value("${si.security.basicAuth.authorities}")
    private String basicAuthAuthorities;

    private TokenService jwtAuthService;
    private BasicUserService basicUserSerice;
    private PasswordEncoder passwordEncoder;

    public AuthenticationSerivceImpl(TokenService jwtAuthService, BasicUserService basicUserSerice, PasswordEncoder passwordEncoder) {
        this.jwtAuthService = jwtAuthService;
        this.basicUserSerice = basicUserSerice;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public BasicAuthResponse basicAuth(BasicAuthRequest request) {
        String username = request.getUsername();
        String password = request.getPassword();
        List<String> authorities = null;
        boolean matche = false;
        if (basicAuthEnabled) {
            matche = basicAuthUsername.equals(username) && basicAuthPassword.equals(password);
            final String[] authoritiesArray = basicAuthAuthorities.split(",");
            authorities = Arrays.stream(authoritiesArray).toList();
        }
        if (!matche) {
            BasicUserDto basicUser = basicUserSerice.findByUsername(username);
            authorities = basicUser.getRoles().stream().map(r -> r.getName()).toList();
            matche = passwordEncoder.matches(password, basicUser.getPassword());
        }

        if (!matche)
            throw new CustomerException(ExceptionConstans.PASSWORD_NOT_MATCH);

        String token = jwtAuthService.generateToken(username, authorities);
        final BasicAuthResponse response = BasicAuthResponse.builder()
                .token(token)
                .build();
        return response;
    }
}
