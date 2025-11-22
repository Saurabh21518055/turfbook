//package com.turfbook.config;
//
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import io.jsonwebtoken.Claims;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//import java.util.Date;
//
//@Component
//public class JwtUtil {
//
//    @Value("${jwt.secret}")  // Inject the secret key from application.properties
//    private String secretKey;
//
//    // Generate JWT token based on the user's email
//    public String generateToken(String username) {
//        return Jwts.builder()
//                .setSubject(username)  // Set email as the subject (this will be the username)
//                .setIssuedAt(new Date())  // Set issue date
//                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))  // Set expiration time (1 hour)
//                .signWith(SignatureAlgorithm.HS256, secretKey)  // Sign the token using the secret key
//                .compact();  // Return the compacted token as a string
//    }
//
//    // Extract username from the JWT token
//    public String extractUsername(String token) {
//        Claims claims = Jwts.parserBuilder()
//                .setSigningKey(secretKey)  // Set the signing key
//                .build()
//                .parseClaimsJws(token)  // Parse the JWT token
//                .getBody();  // Get the body (claims)
//        return claims.getSubject();  // Return the subject (username/email)
//    }
//
//    // Check if the JWT token is expired
//    public boolean isTokenExpired(String token) {
//        Date expirationDate = Jwts.parserBuilder()
//                .setSigningKey(secretKey)  // Set the signing key
//                .build()
//                .parseClaimsJws(token)  // Parse the JWT token
//                .getBody()
//                .getExpiration();  // Get the expiration date of the token
//        return expirationDate.before(new Date());  // Return true if the token is expired
//    }
//}


//-------------
//package com.turfbook.config;
//
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//import java.security.Key;
//import java.util.Date;
//
//@Component
//public class JwtUtil {
//
//    private final Key key;
//
//    // Constructor for JwtUtil. Use Keys.secretKeyFor() to generate a secure key for HS256
//    public JwtUtil() {
//        // Generate a 256-bit key for HS256 using the Keys utility
//        this.key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
//    }
//
//    // Generate JWT token based on the user's email
//    public String generateToken(String username) {
//        return Jwts.builder()
//                .setSubject(username)  // Set email as the subject (this will be the username)
//                .setIssuedAt(new Date())  // Set issue date
//                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))  // Set expiration time (1 hour)
//                .signWith(key)  // Sign the token using the secure key
//                .compact();  // Return the compacted token as a string
//    }
//
//    // Extract username from the JWT token
//    public String extractUsername(String token) {
//        return Jwts.parserBuilder()
//                .setSigningKey(key)  // Set the signing key
//                .build()
//                .parseClaimsJws(token)  // Parse the JWT token
//                .getBody()  // Get the body (claims)
//                .getSubject();  // Return the subject (username/email)
//    }
//
//    // Check if the JWT token is expired
//    public boolean isTokenExpired(String token) {
//        Date expirationDate = Jwts.parserBuilder()
//                .setSigningKey(key)  // Set the signing key
//                .build()
//                .parseClaimsJws(token)  // Parse the JWT token
//                .getBody()
//                .getExpiration();  // Get the expiration date of the token
//        return expirationDate.before(new Date());  // Return true if the token is expired
//    }
//}

//----

package com.turfbook.config;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private final Key key;

    public JwtUtil() {
        this.key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    }

    // Generate token with ROLE
    public String generateToken(String username, String role) {
        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)         // Add role claim
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(key)
                .compact();
    }

    // Extract username
    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    // Extract Role
    public String extractRole(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .get("role", String.class);
    }

    // Check expiry
    public boolean isTokenExpired(String token) {
        Date expiration = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();

        return expiration.before(new Date());
    }
}

//--
//package com.turfbook.config;
//
//import io.jsonwebtoken.*;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//import java.security.Key;
//import java.util.Date;
//
//@Component
//public class JwtUtil {
//
//    private final Key key;
//
//    // Inject secret from application.properties
//    public JwtUtil(@Value("${jwt.secret}") String secret) {
//        this.key = Keys.hmacShaKeyFor(secret.getBytes());  // 🔥 FIXED KEY (IMPORTANT)
//    }
//
//    // Generate token with ROLE
//    public String generateToken(String username, String role) {
//        return Jwts.builder()
//                .setSubject(username)
//                .claim("role", role)
//                .setIssuedAt(new Date())
//                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour
//                .signWith(key)
//                .compact();
//    }
//
//    public String extractUsername(String token) {
//        return Jwts.parserBuilder()
//                .setSigningKey(key)
//                .build()
//                .parseClaimsJws(token)
//                .getBody()
//                .getSubject();
//    }
//
//    public String extractRole(String token) {
//        return Jwts.parserBuilder()
//                .setSigningKey(key)
//                .build()
//                .parseClaimsJws(token)
//                .getBody()
//                .get("role", String.class);
//    }
//
//    public boolean isTokenExpired(String token) {
//        Date expiry = Jwts.parserBuilder()
//                .setSigningKey(key)
//                .build()
//                .parseClaimsJws(token)
//                .getBody()
//                .getExpiration();
//        return expiry.before(new Date());
//    }
//}
//
