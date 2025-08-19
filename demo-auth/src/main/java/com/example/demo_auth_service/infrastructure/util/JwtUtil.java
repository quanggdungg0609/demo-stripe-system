package com.example.demo_auth_service.infrastructure.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.HexFormat;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    @Value("${jwt.secret:defaultSecretKeyWhichShouldBeAtLeast32CharactersLong}")
    private String jwtSecret;
    
    @Value("${jwt.access-token-expiration:3600}")
    private long accessTokenExpiration;
    
    @Value("${jwt.refresh-token-expiration:86400}")
    private long refreshTokenExpiration;
    
    /**
     * Generate an access token using username and email
     * 
     * @param username The username of the user
     * @param email The email of the user
     * @return The generated access token
     */
    public String generateAccessToken(String username, String email, String role) {
        Instant now = Instant.now();
        Instant expiryDate = now.plus(accessTokenExpiration, ChronoUnit.SECONDS);
        
        return Jwts.builder()
                .subject(username)
                .claim("email", email)
                .claim("role", role)
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiryDate))
                .signWith(Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret)))
                .compact();
    }
    
    /**
     * Generate a refresh token using username and email
     * 
     * @param username The username of the user
     * @param email The email of the user
     * @return The generated refresh token
     */
    public String generateRefreshToken(String username, String email, String role) {
        Instant now = Instant.now();
        Instant expiryDate = now.plus(refreshTokenExpiration, ChronoUnit.SECONDS);
        
        return Jwts.builder()
                .subject(username)
                .claim("email", email)
                .claim("role", role)
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiryDate))
                .signWith(Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret)))
                .compact();
    }
    
    /**
     * Hash a refresh token using SHA-256
     * 
     * @param refreshToken The refresh token to hash
     * @return The hashed refresh token
     */
    public String hashRefreshToken(String refreshToken) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(refreshToken.getBytes());
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error hashing refresh token", e);
        }
    }
}