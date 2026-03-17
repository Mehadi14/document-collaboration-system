package com.doc.user_service.service;

import org.springframework.beans.factory.annotation.Value;

public class JWtService {

    @Value("${jwt.secret}")
    private String secret;

    public String extractEmail(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secret.getBytes())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
}
