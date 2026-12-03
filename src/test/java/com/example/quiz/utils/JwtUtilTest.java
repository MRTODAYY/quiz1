package com.example.quiz.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class JwtUtilTest {

    @Test
    void testGenerateAndParseToken() {
        String token = JwtUtil.generateToken("toms");
        assertNotNull(token);
        assertEquals("toms", JwtUtil.parseToken(token));
    }

    @Test
    void testGenerateAndParseTokenWithClaims() {
        Claims claims = Jwts.claims();
        claims.put("id", 1L);
        claims.put("username", "toms");

        String token = JwtUtil.generateTokenWithClaims(claims);
        assertNotNull(token);

        Claims parsed = JwtUtil.parseTokenReturnClaims(token);
        assertEquals(1, parsed.get("id", Integer.class));
        assertEquals("toms", parsed.get("username", String.class));
    }
}
