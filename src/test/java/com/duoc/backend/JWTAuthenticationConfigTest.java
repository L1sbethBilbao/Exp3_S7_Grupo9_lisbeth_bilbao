package com.duoc.backend;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JWTAuthenticationConfigTest {

    private final JWTAuthenticationConfig jwtAuthenticationConfig = new JWTAuthenticationConfig();

    @Test
    void shouldCreateBearerTokenWithSubject() {
        String responseToken = jwtAuthenticationConfig.getJWTToken("prueba");

        assertTrue(responseToken.startsWith("Bearer "));
        String token = responseToken.substring("Bearer ".length());

        Claims claims = Jwts.parser()
                .verifyWith((javax.crypto.SecretKey) Constants.getSigningKey(Constants.SUPER_SECRET_KEY))
                .build()
                .parseSignedClaims(token)
                .getPayload();

        assertEquals("prueba", claims.getSubject());
        assertNotNull(claims.getIssuedAt());
        assertNotNull(claims.getExpiration());
    }

    @Test
    void shouldIncludeRoleUserAuthorityInToken() {
        String responseToken = jwtAuthenticationConfig.getJWTToken("usuario");
        String token = responseToken.substring("Bearer ".length());

        Claims claims = Jwts.parser()
                .verifyWith((javax.crypto.SecretKey) Constants.getSigningKey(Constants.SUPER_SECRET_KEY))
                .build()
                .parseSignedClaims(token)
                .getPayload();

        @SuppressWarnings("unchecked")
        List<String> authorities = (List<String>) claims.get("authorities");
        assertTrue(authorities.contains("ROLE_USER"));
    }
}
