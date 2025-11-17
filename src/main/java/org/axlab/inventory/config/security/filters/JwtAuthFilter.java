package org.axlab.inventory.config.security.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axlab.inventory.dtos.BasicUserDto;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@NoArgsConstructor
@AllArgsConstructor
@Slf4j
public class JwtAuthFilter extends OncePerRequestFilter {

    private String authorizationHeader;
    private String oAuth2TokenPrefix;
    private String authoritiesPrefix;
    private JwtDecoder jwtDecoder;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        UsernamePasswordAuthenticationToken authentication = getAuthentication(request);
        if (authentication == null) {
            filterChain.doFilter(request, response);
            return;
        }
        SecurityContextHolder.getContext().setAuthentication(authentication);
        filterChain.doFilter(request, response);
    }

    private UsernamePasswordAuthenticationToken getAuthentication(HttpServletRequest request) {
        String token = request.getHeader(authorizationHeader);
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = null;
        if (token != null) {
            if (token.startsWith(oAuth2TokenPrefix)) {
                token = token.substring(oAuth2TokenPrefix.length()).trim();
                usernamePasswordAuthenticationToken = getAuthenticationFromToken(token);
            }
        }
        return usernamePasswordAuthenticationToken;
    }

    private UsernamePasswordAuthenticationToken getAuthenticationFromToken(String token) {
        try {
            final Jwt jwt = jwtDecoder.decode(token);
            BasicUserDto connectedUser = new BasicUserDto();
            connectedUser.setUsername(jwt.getSubject());
            final Map<String, Object> claims = jwt.getClaims();
            List<String> authorities = new ArrayList<>();
            if (claims.containsKey(authoritiesPrefix)) {
                Object rolesClaim = claims.get(authoritiesPrefix);
                if (rolesClaim instanceof String)
                    authorities.add((String) rolesClaim);

                else if (rolesClaim instanceof Collection<?> rolesList) {
                    for (Object r : rolesList) {
                        authorities.add(r.toString());
                    }
                }
            }
            connectedUser.setRoles(authorities.stream().map(r -> {
                var role = new org.axlab.inventory.dtos.RoleDto();
                role.setName(r);
                return role;
            }).collect(Collectors.toList()));
            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(
                            connectedUser,
                            null,
                            authorities.stream()
                                    .map(SimpleGrantedAuthority::new)
                                    .collect(Collectors.toList())
                    );
            return authenticationToken;
        } catch (JwtValidationException e) {
            log.error("JWT validation failed: {}", e.getMessage());

        } catch (BadJwtException e) {
            log.error("JWT format not valid: {}", e.getMessage());

        } catch (JwtException e) {
            log.error("General JWT error: {}", e.getMessage());
        }
        return null;
    }
}
