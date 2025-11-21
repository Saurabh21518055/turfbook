//package com.turfbook.util;
//
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import io.jsonwebtoken.security.Keys;
//import io.jsonwebtoken.Claims;
//
//import java.security.Key;
//import java.util.Date;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//@Component
//public class JwtUtil {
//
//    @Value("${jwt.secret}")
//    private String secretKey;
//
//    private final Key key;
//
//    public JwtUtil() {
//        if (secretKey == null || secretKey.isEmpty()) {
//            throw new IllegalArgumentException("JWT secret key must be provided in application.properties");
//        }
//        this.key = Keys.hmacShaKeyFor(secretKey.getBytes());
//    }
//
//    // Generate JWT Token
//    public String generateToken(String username) {
//        return Jwts.builder()
//                .setSubject(username)
//                .setIssuedAt(new Date())
//                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour expiry
//                .signWith(key, SignatureAlgorithm.HS256)
//                .compact();
//    }
//
//    // Parse the JWT Token
//    public String extractUsername(String token) {
//        Claims claims = Jwts.parserBuilder()
//                .setSigningKey(key)
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//        return claims.getSubject();
//    }
//
//    // Validate the token
//    public boolean isTokenExpired(String token) {
//        Date expirationDate = Jwts.parserBuilder()
//                .setSigningKey(key)
//                .build()
//                .parseClaimsJws(token)
//                .getBody()
//                .getExpiration();
//        return expirationDate.before(new Date());
//    }
//
//    // Validate the token with username
//    public boolean validateToken(String token, String username) {
//        return (username.equals(extractUsername(token)) && !isTokenExpired(token));
//    }
//}
